/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　：kenfurni
 * プログラム和名：KEN Interior Shop
 * プログラム名　：StaffSubcategoryRegistController
 * 概要　　　　：中分類登録画面の処理を行うコントローラークラス。
 * 　　　　　　：大分類情報の取得、登録画面の初期表示、バリデーションに基づく
 * 　　　　　　：中分類情報の登録処理、および中分類の重複チェックなどを行う。
 * 　　　　　　：また、スタッフセッションの認証および権限チェックも実施する。
 *
 * <変更履歴>
 * 変更日　　　　：2025/06/17
 * 変更者　　　　：瀬浪ゆりあ 
 * 変更内容　　　：初版作成
 * ----------------------------------------------------------------------------
 */

package jp.co.kenfurni.staff.presentation.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import jp.co.kenfurni.staff.application.service.StaffSubcategoryService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup3;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;


/**
 * @author <<作成者　瀬浪ゆりあ >>
 * @version 1.0.0
 *
 */
@Controller
public class StaffSubcategoryRegistController {
	private final StaffCategoryService staffCategoryService;
	private final StaffSubcategoryService staffSubcategoryService;
	

	 /**
     * StaffSubcategoryRegistControllerのコンストラクタ。
     * 
     * @param staffCategoryService 大分類カテゴリ関連のサービスクラス
     * @param staffSubcategoryService 中分類カテゴリ関連のサービスクラス
     */
    public StaffSubcategoryRegistController(StaffCategoryService staffCategoryService, StaffSubcategoryService staffSubcategoryService) {
        this.staffCategoryService = staffCategoryService;
    	this.staffSubcategoryService = staffSubcategoryService;
    }

	
    /**
     * 中分類登録画面の初期表示処理（GETリクエスト）。
     * 
     * <p>セッション情報からログイン中のスタッフを取得し、権限チェックを行う。</p>
     * <p>問題なければ大分類リストと空のフォームデータをmodelに格納し、登録画面を表示。</p>
     *
     * @param model Modelオブジェクト（画面に渡すデータを格納）
     * @param session 現在のHTTPセッション情報（ログイン情報取得用）
     * @return staffSubcategoryRegist.html（中分類登録画面）へのパス
     * @throws Exception サービス層からの例外が発生した場合
     */
	@GetMapping("/staffSubcategoryRegist")
	public String toStaffSubcategoryRegist(Model model, HttpSession session) throws Exception  {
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
		model.addAttribute("categoryList", categoryList); //大分類プルダウンのデータセット
		
		CategoryForm categoryForm = new CategoryForm();
		model.addAttribute("categoryForm", categoryForm);
		
		return "staff/staffSubcategoryRegist";
	}
	
	 /**
     * Ajax通信で指定された大分類IDに基づく中分類リストを返却する。
     * 
     * <p>クライアント側の大分類選択に応じて、中分類のリスト（JSON形式）を返す。</p>
     *
     * @param categoryId クライアントが選択した大分類ID
     * @return 中分類リストを含むResponseEntity（HTTPステータス：正常時200、失敗時500）
     */
	@PostMapping("/getSubcategoryList")
	public ResponseEntity<List<CategoryForm>> getSubcategoryList(@RequestParam String categoryId) {
	    try {
	        // サブカテゴリの取得
	        List<CategoryForm> subcategoryList = staffSubcategoryService.getSubcategory(categoryId);

	        // null の場合は空のリストを返す
	        if (subcategoryList == null) {
	            subcategoryList = new ArrayList<>();
	        }

	        return ResponseEntity.ok(subcategoryList); // 200 OK
	    } catch (Exception e) {
	        e.printStackTrace(); // ログ出力
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList()); // 500エラー時は空リストを返す
	    }
	}
	
	
	/**
     * 中分類情報の登録処理（POSTリクエスト）。
     * 
     * <p>画面から送信されたフォームデータをバリデーションし、同名の中分類が既に存在しない場合は登録処理を行う。</p>
     * <p>登録後は成功・失敗に応じてメッセージをModelにセットし、同一画面を再表示する。</p>
     *
     * @param categoryForm 入力された中分類情報（バリデーション対象）
     * @param result バリデーション結果を格納するBindingResultオブジェクト
     * @param model Viewへデータを渡すためのModelオブジェクト
     * @param session HTTPセッション情報（ログインスタッフの取得用）
     * @return staffSubcategoryRegist.html（再表示）のパス
     * @throws Exception サービス層での例外発生時
     */
	@PostMapping("/staffSubcategoryRegist")
	public String regist(@Validated(ValidGroup3.class) @ModelAttribute CategoryForm categoryForm, BindingResult result, Model model, HttpSession session) throws Exception  {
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
		String selectedCategoryId = categoryForm.getCategoryId();
		model.addAttribute("selectedCategoryId", selectedCategoryId);
		
		//バリデーション失敗した場合
		if(result.hasErrors()) {
			return "staff/staffSubcategoryRegist";
		}
		
		//入力した大分類名を使って大分類テーブルのデータを取得
		List<CategoryForm> subcategoryListByName = staffSubcategoryService.getSubcategoryListSearchBySubcategoryName(categoryForm.getSubcategoryName());

		//登録しようとしている大分類名が既に大分類テーブルに存在していないかどうか
		if(subcategoryListByName.size() > 0) {
			//存在した場合
			model.addAttribute("message", "同じ名称が既に登録されています。");
		}else {
			//存在しなかった場合
			String message = staffSubcategoryService.registSubcategory(categoryForm);
			model.addAttribute("message", message);
			
			categoryList = staffCategoryService.getCategoryList();
			model.addAttribute("categoryList", categoryList);
		}
		
		return "staff/staffSubcategoryRegist";
	}	
}
