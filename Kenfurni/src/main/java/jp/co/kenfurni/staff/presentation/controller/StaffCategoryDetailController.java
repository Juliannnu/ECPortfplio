/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：StaffCategoryDetailController
 * 概要　　　　　　：大分類カテゴリの詳細表示および更新処理を行うコントローラークラス。
 *                    GETリクエストで対象のカテゴリ情報を取得し画面表示を行い、
 *                    POSTリクエストでは入力内容のバリデーション・更新・リセット処理を行う。
 *                    また、セッション情報に基づいたスタッフの認可チェックも実施。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/17　作成者 瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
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
import jp.co.kenfurni.staff.application.service.StaffCategoryDetailService;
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
public class StaffCategoryDetailController {
	
	private final StaffCategoryService staffCategoryService;
	private final StaffCategoryDetailService staffCategoryDetailService;


	

	/**
     * StaffCategoryDetailControllerのコンストラクタ。
     * 
     * 大分類カテゴリの詳細情報表示・更新処理に必要なサービスを依存性注入により初期化する。
     *
     * @param staffCategoryService カテゴリ情報取得用のサービス
     * @param staffCategoryDetailService カテゴリ更新処理用のサービス
     */
    public StaffCategoryDetailController(StaffCategoryService staffCategoryService, StaffCategoryDetailService staffCategoryDetailService) {
        this.staffCategoryService = staffCategoryService;
        this.staffCategoryDetailService = staffCategoryDetailService;
    }

	
    /**
     * カテゴリ詳細画面の初期表示処理（GETリクエスト）。
     * 
     * セッションに保持されたスタッフ情報を確認し、認可チェックを行ったうえで、
     * 指定されたカテゴリIDに紐づくカテゴリ情報を取得して画面へ渡す。
     * 
     * @param categoryId 画面に表示するカテゴリのID
     * @param categoryForm フォームデータのバインド先オブジェクト（空でも問題なし）
     * @param model Viewへデータを渡すためのモデル
     * @param session セッション情報（ログイン中のスタッフ情報を含む）
     * @return カテゴリ詳細画面（staff/staffCategoryDetail）へのパス
     * @throws Exception カテゴリ情報取得時の例外
     */
	@GetMapping("/staffCategoryDetail")
	public String toStaffCategoryDetail(@RequestParam String categoryId, @ModelAttribute CategoryForm categoryForm, Model model, HttpSession session) throws Exception  {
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
	    
		model.addAttribute("categoryForm", staffCategoryService.getCategoryDetail(categoryId));
		return "staff/staffCategoryDetail";
	}
	
	/**
     * カテゴリ詳細画面からのフォーム送信処理（POSTリクエスト）。
     * 
     * 「リセット」ボタンが押された場合は初期状態に戻し、
     * 「更新」ボタンが押された場合はバリデーションチェックを行ったうえで、
     * 正常ならカテゴリ情報の更新処理を行う。
     * 
     * さらに、セッション内のスタッフ権限によりアクセス制御を実施。
     * 
     * @param action 実行アクション（"リセット" or "更新"）
     * @param categoryForm ユーザーが入力したカテゴリ情報のフォーム
     * @param result バリデーション結果
     * @param model Viewへデータを渡すためのモデル
     * @param session セッション情報（ログイン中のスタッフ情報を含む）
     * @return 処理結果に応じた画面（staff/staffCategoryDetailまたはリダイレクト）
     * @throws Exception 更新処理中のエラーやセッションエラー時
     */
	@PostMapping("/staffCategoryDetail")
	public String clear(@RequestParam(name = "action", required = false) String action,
						@Validated(ValidGroup1.class) @ModelAttribute CategoryForm categoryForm, BindingResult result, Model model, HttpSession session) throws Exception  {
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
	    
		if(action.equals("リセット")) {
			categoryForm = staffCategoryService.getCategoryDetail(categoryForm.getCategoryId());
			model.addAttribute("categoryForm", categoryForm);
			model.addAttribute("message", "リセットしました。");
			return "staff/staffCategoryDetail";
			
		} else {
			
			//バリデーション失敗したかどうか
			if (result.hasErrors()) {
				return "staff/staffCategoryDetail";
			}else {		
				System.out.println("更新ボタン押下");
				model.addAttribute("message", staffCategoryDetailService.update(categoryForm));
				model.addAttribute("categoryForm", categoryForm);
				return "staff/staffCategoryDetail";
			}
		}
	}	
}
