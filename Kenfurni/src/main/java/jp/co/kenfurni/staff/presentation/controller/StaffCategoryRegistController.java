/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：StaffCategoryRegistController
 * 概要　　　　　　：分類（大分類）登録画面の処理を行うコントローラークラス。
 * 　　　　　　　　：初期表示では既存の大分類一覧を取得し、登録処理では
 * 　　　　　　　　：入力バリデーションと重複チェック後に大分類を登録する。
 * 　　　　　　　　：また、セッション情報に基づきスタッフの権限チェックを行う。
 *
 * <変更履歴>
 * 変更日　　　　：2025/06/17
 * 変更者　　　　：瀬浪ゆりあ 
 * 変更内容　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.staff.presentation.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.staff.application.service.StaffCategoryService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup1;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;


/**
 * @author <<作成者　瀬浪ゆりあ >>
 * @version 1.0.0
 *
 */
@Controller
public class StaffCategoryRegistController {
	private final StaffCategoryService staffCategoryService;
	

	/**
     * StaffCategoryRegistControllerのコンストラクタ。
     * 
     * @param staffCategoryService 
     *        カテゴリ情報を操作するサービスクラス。大分類情報の取得・登録に使用される。
     */
    public StaffCategoryRegistController(StaffCategoryService staffCategoryService) {
        this.staffCategoryService = staffCategoryService;
    }

	
    /**
     * 分類（大分類）登録画面の初期表示処理。
     * <p>
     * セッションに格納されたスタッフ情報を基に、権限チェックを行い、  
     * カテゴリリストの取得とフォームの初期化を行って画面を表示する。
     * </p>
     *
     * @param model 
     *        Viewへ渡すモデル情報を格納するオブジェクト
     * @param session 
     *        HTTPセッションオブジェクト（ログインスタッフ情報を取得）
     * @return 
     *        分類登録画面のテンプレートパス（staff/staffCategoryRegist）<br>
     *        権限なしまたはセッション切れの場合、リダイレクトでメニューまたはログイン画面へ遷移
     * @throws Exception 
     *         サービス呼び出し中に例外が発生した場合
     */
	@GetMapping("/staffCategoryRegist")
	public String toStaffCategoryRegist(Model model, HttpSession session) throws Exception  {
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
	    

		List<CategoryForm> categoryList = staffCategoryService.getCategoryList();
		model.addAttribute("categoryList", categoryList);
		CategoryForm categoryForm = new CategoryForm();
		model.addAttribute("categoryForm", categoryForm);
		return "staff/staffCategoryRegist";
	}
	
	/**
     * 大分類の登録処理を行う。
     * <p>
     * 入力された大分類名に対してバリデーションと重複チェックを行い、  
     * 問題がなければカテゴリ情報として登録する。処理結果のメッセージを画面に表示する。
     * </p>
     *
     * @param categoryForm 
     *        ユーザーが入力した大分類情報を保持するフォームオブジェクト
     * @param result 
     *        入力バリデーション結果（エラー有無確認用）
     * @param model 
     *        Viewへ渡すモデル情報を格納するオブジェクト
     * @param session 
     *        HTTPセッションオブジェクト（ログインスタッフ情報を取得）
     * @return 
     *        処理後の分類登録画面テンプレートパス（staff/staffCategoryRegist）<br>
     *        権限なしまたはセッション切れの場合、リダイレクトでメニューまたはログイン画面へ遷移
     * @throws Exception 
     *         サービス呼び出し中に例外が発生した場合
     */
	@PostMapping("/staffCategoryRegist")
	public String regist(@Validated(ValidGroup1.class) @ModelAttribute CategoryForm categoryForm, BindingResult result, Model model, HttpSession session) throws Exception  {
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
		
		model.addAttribute("categoryForm", categoryForm);
		List<CategoryForm> categoryList = staffCategoryService.getCategoryList();
		model.addAttribute("categoryList", categoryList);
		
		//バリデーション失敗した場合
		if(result.hasErrors()) {
			return "staff/staffCategoryRegist";
		}
		
		//入力した大分類名を使って大分類テーブルのデータを取得
		List<CategoryForm> categoryListByName = staffCategoryService.getCategoryListSearchByCategoryName(categoryForm.getCategoryName());

		//登録しようとしている大分類名が既に大分類テーブルに存在していないかどうか
		if(categoryListByName.size() > 0) {
			//存在した場合
			model.addAttribute("message", "同じ名称が既に登録されています。");
		}else {
			//存在しなかった場合
			String message = staffCategoryService.registCategory(categoryForm.getCategoryName());
			model.addAttribute("message", message);
			categoryList = staffCategoryService.getCategoryList();
			model.addAttribute("categoryList", categoryList);
		}
		
		return "staff/staffCategoryRegist";
	}	
}
