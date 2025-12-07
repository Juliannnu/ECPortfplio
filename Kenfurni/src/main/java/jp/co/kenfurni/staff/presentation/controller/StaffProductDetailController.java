/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductDetailController																			
 * 概要　　　　　　：管理者の商品一覧検索画面の処理を行うコントローラー。														
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/25 作成者　									
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.presentation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.common.util.MessageList;
import jp.co.kenfurni.staff.application.service.StaffProductDetailService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroupOrder;
import jp.co.kenfurni.staff.presentation.form.CategorySession;
import jp.co.kenfurni.staff.presentation.form.ProductForm;

/**
 * 商品詳細画面に関する表示・更新処理を制御するコントローラクラス。
 * <p>
 * 商品情報の取得・更新、ログインセッション・権限チェックなどを行う。
 * </p>
 */
@Controller
@SessionAttributes({ "staffLoginSession", "categorySession" })
public class StaffProductDetailController {
	
	/** 商品詳細に関するビジネスロジックを担当するサービス */
	private StaffProductDetailService staffProductDetailService;

	 /**
     * コンストラクタ：商品詳細サービスを注入
     * 
     * @param staffProductDetailService 商品詳細サービスのインスタンス
     */
	public StaffProductDetailController(StaffProductDetailService staffProductDetailService) {
		this.staffProductDetailService = staffProductDetailService;
	}

    /**
     * 商品詳細画面への遷移処理。
     * <p>
     * 商品IDに紐づく商品情報を取得し、セッション確認・権限チェック後に詳細画面を表示する。
     * </p>
     *
     * @param productId 表示対象の商品ID
     * @param model     SpringのModelオブジェクト
     * @param session   HTTPセッション
     * @return 商品詳細画面のテンプレート名
     * @throws Exception データ取得時の例外
     */
	@GetMapping(value = "/staffProductDetail")
	public String toStaffProductDetail(
			@RequestParam String productId,
			Model model,
			HttpSession session) throws Exception {

		//ログイン情報を持ったセッションオブジェクトの取得
		StaffLoginSession staffLoginSession = (StaffLoginSession) session.getAttribute("staffLoginSession");

		//セッション確認
		if (staffLoginSession == null) {
			System.out.println("ログインセッションを確認できません"); //ログインセッションなし
			return "staff/staffLogin"; //ログイン画面へ
		}

		//権限確認	
		if (staffLoginSession.getStaffAuthorityFlag() != 0) {
			System.out.println("このアカウントには権限がありません"); //権限なし
			return "staff/staffMenu"; //メニュー画面へ
		}
		model.addAttribute("staffLoginSession", staffLoginSession);

		//カテゴリー情報を持ったセッションオブジェクトの取得
		CategorySession categorySession = (CategorySession) session.getAttribute("categorySession");
		if (categorySession == null) {
			categorySession = new CategorySession();
			session.setAttribute("categorySession", categorySession);
		}

		ProductForm productForm = new ProductForm();
		productForm = staffProductDetailService.getProductDetail(productId);
		
		// モデルに渡す
		model.addAttribute("productForm", productForm);
		model.addAttribute("categorySession", categorySession);

		return "staff/staffProductDetail";
	}

    /**
     * 商品情報の更新処理。
     * <p>
     * 入力値のバリデーションを行い、エラーがなければ更新処理を実行する。
     * 更新成功・失敗に応じてメッセージを表示する。
     * </p>
     *
     * @param productForm 商品フォーム情報（入力値）
     * @param result      バリデーション結果
     * @param model       SpringのModelオブジェクト
     * @param session     HTTPセッション
     * @return 商品詳細画面のテンプレート名（バリデーションやエラー時含む）
     * @throws Exception 更新処理中に発生する可能性のある例外
     */
	@PostMapping(value = "/staffProductDetail/update")
	public String staffProductDetailUpdate(
			@Validated(ValidGroupOrder.class) @ModelAttribute ProductForm productForm,
			BindingResult result,
			Model model,
			HttpSession session) throws Exception {
		
		//ログイン情報を持ったセッションオブジェクトの取得
		StaffLoginSession staffLoginSession = (StaffLoginSession) session.getAttribute("staffLoginSession");

		//セッション確認
		if (staffLoginSession == null) {
			System.out.println("ログインセッションを確認できません"); //ログインセッションなし
			return "staff/staffLogin"; //ログイン画面へ
		}

		//権限確認	
		if (staffLoginSession.getStaffAuthorityFlag() != 0) {
			System.out.println("このアカウントには権限がありません"); //権限なし
			return "staff/staffMenu"; //メニュー画面へ
		}
		model.addAttribute("staffLoginSession", staffLoginSession);
		
		if (result.hasErrors()) {
			//バリデーション表示後のデータ保持のためモデルにセット
			return "staff/staffProductDetail";
		}
		
		//割引価格が未入力の場合、0円を設定
		if(productForm.getProductDiscountPrice().isEmpty()) {
			productForm.setProductDiscountPrice("0");
		}
				
		//通常価格と割引価格を比較するメソッド　戻り値（ 0：通常価格＞割引価格、8：通常価格＜割引価格 ）
		String resultComparePrice = staffProductDetailService.comparePrices(productForm);
		if(resultComparePrice.equals("8")) {
			model.addAttribute("message", "割引価格が通常価格を超えています");
			return "staff/staffProductDetail";
		}
	
		//無効化時に販売停止年月日が未設定の場合、エラーメッセージを出力
		if (productForm.getValidFlag().equals("9") && productForm.getProductSaleStopday().isEmpty()) {
			model.addAttribute("message", MessageList.MSG_ERR_537);
			return "staff/staffProductDetail";
		}
		
		//有効化時に販売停止年月日が設定済みの場合、エラーメッセージを出力
		if (productForm.getValidFlag().equals("0") && !productForm.getProductSaleStopday().isEmpty()) {
			model.addAttribute("message", MessageList.MSG_ERR_544);
			return "staff/staffProductDetail";
		}
				
		// 商品情報の更新処理
		int numberOfRow = staffProductDetailService.productUpdate(productForm);
		if (numberOfRow == 0) {
			model.addAttribute("message","更新処理が失敗しました。");
			model.addAttribute("staffLoginSession", staffLoginSession);
			model.addAttribute("productForm", productForm);
			return "staff/staffProductDetail";
		}
		
		// 成功メッセージをモデルに追加
		if(productForm.getValidFlag().equals("0") ) {
			model.addAttribute("message",MessageList.MSG_510 + "商品ID：" + productForm.getProductId());
	    } else if(productForm.getValidFlag().equals("9")){
	    	model.addAttribute("message",MessageList.MSG_511 + "商品ID：" + productForm.getProductId());	    	
	    }	
		return "staff/staffProductDetail";
	}

}
