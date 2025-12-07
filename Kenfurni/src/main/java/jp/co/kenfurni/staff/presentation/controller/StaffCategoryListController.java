/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：StaffCategoryListController
 * 概要　　　　　　：大分類とサブカテゴリの一覧表示を行うコントローラークラス。
 * 　　　　　　　　：初期表示でカテゴリ情報を取得し、選択されたカテゴリに応じて
 * 　　　　　　　　：該当するサブカテゴリ情報を表示する。
 * 　　　　　　　　：また、セッション情報に基づきスタッフの権限チェックを実施。
 *
 * <変更履歴>
 * 変更日　　　　：2025/06/16
 * 変更者　　　　：瀬浪ゆりあ 
 * 変更内容　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.staff.presentation.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.staff.application.service.StaffCategoryListService;
import jp.co.kenfurni.staff.application.service.StaffCategoryService;
import jp.co.kenfurni.staff.application.service.StaffSubcategoryService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;


/**
 * @author <<作成者　瀬浪ゆりあ >>
 * @version 1.0.0
 *
 */
@Controller
public class StaffCategoryListController {
	
	private final StaffCategoryService staffCategoryService;
	private final StaffSubcategoryService staffSubcategoryService;
	private final StaffCategoryListService staffCategoryListService;


	

	 /**
     * StaffCategoryListController のコンストラクタ。
     * 各種サービスクラスを依存性注入により受け取り、メンバに保持する。
     *
     * @param staffCategoryService        カテゴリ一覧取得に関するサービス
     * @param staffSubcategoryService     サブカテゴリ取得に関するサービス
     * @param staffCategoryListService    カテゴリ・サブカテゴリの表示整形用サービス
     */
    public StaffCategoryListController(StaffCategoryService staffCategoryService, StaffSubcategoryService staffSubcategoryService,
    		                           StaffCategoryListService staffCategoryListService) {
        this.staffCategoryService = staffCategoryService;
        this.staffSubcategoryService = staffSubcategoryService;
        this.staffCategoryListService = staffCategoryListService;
    }

	
    /**
     * 分類一覧画面（初期表示）を表示する。
     * セッション情報の権限チェックを行い、スタッフ情報とカテゴリ情報を画面に設定する。
     *
     * @param model    画面に渡す属性を格納するモデルオブジェクト
     * @param session  スタッフのセッション情報（ログイン中のスタッフ）
     * @return         分類一覧画面（staff/staffCategoryList）テンプレートのパス
     * @throws Exception カテゴリ情報取得に失敗した場合や予期せぬ例外発生時
     */
	@GetMapping("/staffCategoryList")
	public String toStaffCategoryList(Model model, HttpSession session) throws Exception  {
		//▼▼▼-----セッション関連-----▼▼▼
		//
		
		// セッションからスタッフ情報を取得
	    StaffLoginSession staffLoginSession = (StaffLoginSession) session.getAttribute("staffLoginSession");
	    
	    //スタッフ情報の有無
	    if (staffLoginSession != null) {
	    	model.addAttribute("staffLoginSession", staffLoginSession); //セッションをモデルにセット
	    	int staffAuthorityFlag = staffLoginSession.getStaffAuthorityFlag(); //権限フラグ
	    	
	    	//0:社員 1:契約社員 以外のスタッフはメニュー画面に戻す
	    	if(staffAuthorityFlag != 0 && staffAuthorityFlag != 1) {
	    		System.out.println("社員または契約社員以外" + staffLoginSession.getStaffId() + " " + staffLoginSession.getStaffName() + " " + staffLoginSession.getStaffAuthorityFlag());
		    	
	    		return "redirect:/staffMenu";
	    	}
	    	
	    	System.out.println("社員または契約社員" + staffLoginSession.getStaffId() + " " + staffLoginSession.getStaffName() + " " + staffLoginSession.getStaffAuthorityFlag());
	    	
	    }else {
	    	//スタッフ情報がセッションから取得できなかった場合ログイン画面に戻す
	    	return "redirect:/staffLogin";
	    }
	    

	    //
	    //▲▲▲-----セッション関連-----▲▲▲
	    
	    
		
		String selectedCategoryId = null;
		model.addAttribute("selectedCategoryId", selectedCategoryId);
		
		CategoryForm categoryForm = new CategoryForm();
		model.addAttribute("categoryList", staffCategoryService.getCategoryList());
		model.addAttribute("categoryForm", categoryForm);
		return "staff/staffCategoryList";
	}
	

	/**
     * サブカテゴリ検索処理を行う。
     * 選択されたカテゴリに基づいてサブカテゴリを検索し、結果を画面に表示する。
     * セッション情報の権限チェックと、未選択・全件選択時の処理も含む。
     *
     * @param categoryForm  ユーザーが選択したカテゴリ情報を保持するフォームオブジェクト
     * @param model         画面に渡す属性を格納するモデルオブジェクト
     * @param session       スタッフのセッション情報（ログイン中のスタッフ）
     * @return              分類一覧画面（staff/staffCategoryList）テンプレートのパス
     * @throws Exception    サブカテゴリ取得やサービス処理に失敗した場合
     */
	@PostMapping("/staffCategoryList/searchSubcategory")
	public String searchSubCateory(@ModelAttribute CategoryForm categoryForm, Model model, HttpSession session) throws Exception  {
		
		//▼▼▼-----セッション関連-----▼▼▼
		//
				
		// セッションからスタッフ情報を取得
		StaffLoginSession staffLoginSession = (StaffLoginSession) session.getAttribute("staffLoginSession");
			    
		//スタッフ情報の有無
		if (staffLoginSession != null) {
			model.addAttribute("staffLoginSession", staffLoginSession); //セッションをモデルにセット
			int staffAuthorityFlag = staffLoginSession.getStaffAuthorityFlag(); //権限フラグ
			    	
			//0:社員 1:契約社員 以外のスタッフはメニュー画面に戻す
			if(staffAuthorityFlag != 0 && staffAuthorityFlag != 1) {
			    System.out.println("社員または契約社員以外" + staffLoginSession.getStaffId() + " " + staffLoginSession.getStaffName() + " " + staffLoginSession.getStaffAuthorityFlag());
				    	
			    return "redirect:/staffMenu";
			}
			    	
			System.out.println("社員または契約社員" + staffLoginSession.getStaffId() + " " + staffLoginSession.getStaffName() + " " + staffLoginSession.getStaffAuthorityFlag());
			    	
			}else {
			    //スタッフ情報がセッションから取得できなかった場合ログイン画面に戻す
			    return "redirect:/staffLogin";
			}

		//
		//▲▲▲-----セッション関連-----▲▲▲
		
		String selectedCategoryId = categoryForm.getCategoryId(); //プルダウン選択値　（カテゴリID)
		List<CategoryForm> categoryList = staffCategoryService.getCategoryList(); //カテゴリ情報
		
		
		model.addAttribute("selectedCategoryId", selectedCategoryId);
		model.addAttribute("categoryList", categoryList);
		model.addAttribute("categoryForm", categoryForm);
		
		//カテゴリ未選択で検索ボタン押下した場合、処理せずトップ画面表示
		if(selectedCategoryId.equals("選択してください")) {
			return "staff/staffCategoryList";
		}
		
		List<CategoryForm> subcategoryList = null;
		
		if(selectedCategoryId.equals("全件")) {
			subcategoryList = staffCategoryListService.setAllCategoryAndSubcategoryList(categoryList);
		} else {
			//カテゴリ選択した場合
			subcategoryList = staffSubcategoryService.getSubcategory(selectedCategoryId); //カテゴリIDに紐づくサブカテゴリ情報
			
			if(subcategoryList.size() == 0) {
				model.addAttribute("message", "該当データがありません。");
			}
			if(subcategoryList.size() > 0) {
				subcategoryList = staffCategoryListService.setCategoryList(categoryList, subcategoryList, selectedCategoryId);
			}
		}
		
		model.addAttribute("subcategoryList", subcategoryList);
		return "staff/staffCategoryList";
	}

}
