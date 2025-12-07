/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　：kenfurni
 * プログラム和名：KEN Interior Shop
 * プログラム名　：StaffSubcategoryDetailController
 * 概要　　　　：分類一覧更新（中分類）画面の処理を行うコントローラークラス。
 * 　　　　　　：指定された中分類名に対応するデータを取得し、画面に表示する。
 * 　　　　　　：また、更新処理やリセット処理の分岐を行い、セッションに基づく
 * 　　　　　　：スタッフの権限チェックも実施する。
 *
 * <変更履歴>
 * 変更日　　　　：2025/06/17
 * 変更者　　　　：瀬浪ゆりあ 
 * 変更内容　　　：初版作成
 * ----------------------------------------------------------------------------
 */

package jp.co.kenfurni.staff.presentation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.staff.application.service.StaffCategoryService;
import jp.co.kenfurni.staff.application.service.StaffSubcategoryDetailService;
import jp.co.kenfurni.staff.application.service.StaffSubcategoryService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup2;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;


/**
 * @author <<作成者　瀬浪ゆりあ >>
 * @version 1.0.0
 *
 */
@Controller
public class StaffSubcategoryDetailController {
	private final StaffCategoryService staffCategoryService;
	private final StaffSubcategoryService staffSubcategoryService;
	private final StaffSubcategoryDetailService staffSubcategoryDetailService;


	

	/**
	 * StaffSubcategoryDetailController のコンストラクタ。
	 * <p>
	 * 中分類詳細画面における表示・更新処理を行うために必要なサービスを依存性注入で受け取る。
	 * </p>
	 *
	 * @param staffCategoryService カテゴリ（大分類）に関するサービス
	 * @param staffSubcategoryService 中分類取得に関するサービス
	 * @param staffSubcategoryDetailService 中分類の更新処理に関するサービス
	 */
    public StaffSubcategoryDetailController(StaffCategoryService staffCategoryService, StaffSubcategoryService staffSubcategoryService, StaffSubcategoryDetailService staffSubcategoryDetailService) {
        this.staffCategoryService = staffCategoryService;
    	this.staffSubcategoryService = staffSubcategoryService;
        this.staffSubcategoryDetailService = staffSubcategoryDetailService;
    }

	
    /**
     * 中分類詳細画面の初期表示処理（GET）。
     * <p>
     * リクエストパラメータから中分類名を受け取り、その情報を取得して画面に表示する。
     * セッション内のスタッフ情報により、社員または契約社員であるかのチェックを行う。
     * </p>
     *
     * @param subcategoryName 表示対象の中分類名
     * @param categoryForm    バインド対象のフォームオブジェクト（空の状態で渡される）
     * @param model           Viewにデータを渡すためのModelオブジェクト
     * @param session         セッション情報（スタッフログイン情報含む）
     * @return 中分類詳細画面のテンプレート名（staff/staffSubcategoryDetail）
     * @throws Exception サービス層での処理中にエラーが発生した場合
     */
	@GetMapping("/staffSubcategoryDetail")
	public String toStaffSubcategoryDetail(@RequestParam String subcategoryName, @ModelAttribute CategoryForm categoryForm, Model model, HttpSession session) throws Exception  {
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
	    		return "redirect:/staffMenu";
	    	}
	    	
	    }else {
	    	//スタッフ情報がセッションから取得できなかった場合ログイン画面に戻す
	    	return "redirect:/staffLogin";
	    }
	    

	    //
	    //▲▲▲-----セッション関連-----▲▲▲
	    
		categoryForm = staffSubcategoryService.getSubcategoryBySubcategoryName(subcategoryName);
		categoryForm.setCategoryName(staffCategoryService.getCategoryDetail(categoryForm.getCategoryId()).getCategoryName());
		model.addAttribute("categoryForm", categoryForm);
		return "staff/staffSubcategoryDetail";
	}
	
	/**
	 * 中分類詳細画面のフォーム送信処理（POST）。
	 * <p>
	 * リセットボタンが押された場合はフォーム内容を初期値に戻し、更新ボタンが押された場合はバリデーションを実行し、
	 * 問題がなければ中分類情報を更新する。
	 * スタッフの権限チェックを行い、権限が不足している場合はメニュー画面へリダイレクト。
	 * </p>
	 *
	 * @param action         押下されたボタンの種類（例：「リセット」）
	 * @param categoryForm   入力されたフォーム内容（バリデーション対象）
	 * @param result         バリデーション結果
	 * @param model          Viewにデータを渡すためのModelオブジェクト
	 * @param session        セッション情報（スタッフログイン情報含む）
	 * @return 処理後のテンプレート名（staff/staffSubcategoryDetail）
	 * @throws Exception サービス層での処理中にエラーが発生した場合
	 */
	@PostMapping("/staffSubcategoryDetail")
	public String action(@RequestParam(name = "action", required = false) String action,
						@Validated(ValidGroup2.class) @ModelAttribute CategoryForm categoryForm, BindingResult result, Model model, HttpSession session) throws Exception  {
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
	    		return "redirect:/staffMenu";
	    	}
	    	
	    }else {
	    	//スタッフ情報がセッションから取得できなかった場合ログイン画面に戻す
	    	return "redirect:/staffLogin";
	    }
	    

	    //
	    //▲▲▲-----セッション関連-----▲▲▲
	    
		if(action.equals("リセット")) {
			categoryForm = staffSubcategoryService.getSubcategoryBySubcategoryId(categoryForm.getCategoryId(), categoryForm.getSubcategoryId());
			model.addAttribute("categoryForm", categoryForm);
			model.addAttribute("message", "リセットしました。");
			return "staff/staffSubcategoryDetail";
			
		} else {
			
			//バリデーション失敗したかどうか
			if (result.hasErrors()) {
				return "staff/staffSubcategoryDetail";
			}else {				
				model.addAttribute("message", staffSubcategoryDetailService.update(categoryForm));
				model.addAttribute("categoryForm", categoryForm);
				return "staff/staffSubcategoryDetail";
			}
		}
	}	
}
