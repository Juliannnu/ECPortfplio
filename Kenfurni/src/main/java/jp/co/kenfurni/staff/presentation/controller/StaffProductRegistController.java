/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductRegistController																			
 * 概要　　　　　　：商品登録画面の操作を担当するコントローラー。														
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/25 作成者　									
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.presentation.controller;

import java.util.ArrayList;
import java.util.List;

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
import jp.co.kenfurni.staff.application.service.StaffCreateProductIdService;
import jp.co.kenfurni.staff.application.service.StaffProductCategoryService;
import jp.co.kenfurni.staff.application.service.StaffProductDetailService;
import jp.co.kenfurni.staff.application.service.StaffProductListService;
import jp.co.kenfurni.staff.application.service.StaffProductRegistService;
import jp.co.kenfurni.staff.application.service.StaffProductSubcategoryService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroupOrder;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;
import jp.co.kenfurni.staff.presentation.form.CategorySession;
import jp.co.kenfurni.staff.presentation.form.ProductForm;
import jp.co.kenfurni.staff.presentation.form.SubcategoryForm;

/**
 * 商品登録画面の操作を担当するコントローラークラス。
 * 商品カテゴリ、サブカテゴリの選択、商品登録処理を行う。
 */
@Controller
@SessionAttributes({ "staffLoginSession", "categorySession" })
public class StaffProductRegistController {

	private StaffProductCategoryService staffProductCategoryService;
	private StaffProductSubcategoryService staffProductSubcategoryService;
	private StaffProductRegistService staffProductRegistService;
	private StaffCreateProductIdService staffCreateProductIdService;
	private StaffProductListService staffProductListService;

	/**
	 * コントローラのコンストラクタ。
	 *
	 * @param staffProductCategoryService 商品カテゴリサービス
	 * @param staffProductSubcategoryService サブカテゴリサービス
	 * @param staffProductRegistService 商品登録サービス
	 * @param staffCreateProductIdService 商品ID生成サービス
	 * @param staffProductDetailService 商品詳細サービス（未使用）
	 * @param staffProductListService 商品一覧サービス
	 */
	public StaffProductRegistController(StaffProductCategoryService staffProductCategoryService,
			StaffProductSubcategoryService staffProductSubcategoryService,
			StaffProductRegistService staffProductRegistService,
			StaffCreateProductIdService staffCreateProductIdService,
			StaffProductDetailService staffProductDetailService, StaffProductListService staffProductListService) {
		this.staffProductCategoryService = staffProductCategoryService;
		this.staffProductSubcategoryService = staffProductSubcategoryService;
		this.staffProductRegistService = staffProductRegistService;
		this.staffCreateProductIdService = staffCreateProductIdService;
		this.staffProductListService = staffProductListService;
	}
	
	/**
	 * 商品フォームの初期化。
	 *
	 * @return 新しいProductFormインスタンス
	 */
	@ModelAttribute("productForm")
	public ProductForm setupProductForm() {
		return new ProductForm();
	}

	/**
	 * 商品登録画面の初期表示処理。
	 *
	 * @param categoryId 選択されたカテゴリID（任意）
	 * @param subcategoryId 選択されたサブカテゴリID（任意）
	 * @param model モデル
	 * @param session HTTPセッション
	 * @return 商品登録画面のビュー名
	 * @throws Exception 処理中に例外が発生した場合
	 */
	@GetMapping(value = "/staffProductRegist")
	public String toStaffProductRegist(
			@RequestParam(required = false) String categoryId,
			@RequestParam(required = false) String subcategoryId,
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

		//セッション確認
		if (categorySession == null) {
			categorySession = new CategorySession(); //セッションオブジェクト生成
		}

		//カテゴリー一覧取得
		List<CategoryForm> categoryList = staffProductCategoryService.getCategoryList();
		List<SubcategoryForm> subcategoryList = new ArrayList<>();

		//選択状態の保持用変数
		String selectedCategoryId = null;
		String selectedSubcategoryId = null;

		//カテゴリーIDが指定されていた場合の処理
		if (categoryId != null && !categoryId.isEmpty()) {
			selectedCategoryId = categoryId;

			//サブカテゴリーの取得
			subcategoryList = staffProductSubcategoryService.getSubcategory(categoryId);

			//	サブカテゴリーIDが指定されていた場合の処理
			if (subcategoryId != null && !subcategoryId.isEmpty()) {
				selectedSubcategoryId = subcategoryId;
			}

			//セッションにカテゴリーIDとカテゴリー名を格納
			for (CategoryForm category : categoryList) {
				if (category.getCategoryId().equals(categoryId)) {
					categorySession.setCategoryId(categoryId);
					categorySession.setCategoryName(category.getCategoryName());
					break;
				}
			}
		}

		//モデルにセット
		model.addAttribute("categoryList", categoryList);
		model.addAttribute("subcategoryList", subcategoryList); // null防止のため必ず空リストでもセット
		model.addAttribute("selectedCategoryId", selectedCategoryId);
		model.addAttribute("selectedSubcategoryId", selectedSubcategoryId);
		model.addAttribute("categorySession", categorySession);

		return "staff/staffProductRegist";

	}

	/**
	 * カテゴリ・サブカテゴリ選択処理。
	 *
	 * @param categoryId 選択されたカテゴリID
	 * @param subcategoryId 選択されたサブカテゴリID
	 * @param model モデル
	 * @param session HTTPセッション
	 * @return 商品登録画面のビュー名
	 * @throws Exception 処理中に例外が発生した場合
	 */
	@PostMapping(value = "/staffProductRegist/category")
	public String staffProductCategorySelect(
			@RequestParam(required = false) String categoryId,
			@RequestParam(required = false) String subcategoryId,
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

		List<CategoryForm> categoryList = staffProductCategoryService.getCategoryList();
		List<SubcategoryForm> subcategoryList = new ArrayList<>();
		String selectedCategoryId = null;
		String selectedSubcategoryId = null;

		//カテゴリーIDが指定されていた場合の処理
		if (categoryId != null && !categoryId.isEmpty()) {
			selectedCategoryId = categoryId;
			subcategoryList = staffProductSubcategoryService.getSubcategory(categoryId);

			if (subcategoryId != null && !subcategoryId.isEmpty()) {
				selectedSubcategoryId = subcategoryId;
			}
		} else {
			model.addAttribute("categoryList", categoryList);
			model.addAttribute("categorySession", categorySession);
			model.addAttribute("categoryError", "カテゴリーを選択してください");
		}

		//セッションに反映
		if (categorySession == null) {
			categorySession = new CategorySession();
		}

		categorySession.setCategoryId(selectedCategoryId);
		categorySession.setSubcategoryId(selectedSubcategoryId);

		for (CategoryForm category : categoryList) {
			if (category.getCategoryId().equals(selectedCategoryId)) {
				categorySession.setCategoryName(category.getCategoryName());
				break;
			}
		}

		for (SubcategoryForm sub : subcategoryList) {
			if (sub.getSubcategoryId().equals(selectedSubcategoryId)) {
				categorySession.setSubcategoryName(sub.getSubcategoryName());
				break;
			}
		}

		//モデルにセット
		model.addAttribute("categoryList", categoryList);
		model.addAttribute("subcategoryList", subcategoryList);
		model.addAttribute("selectedCategoryId", selectedCategoryId);
		model.addAttribute("selectedSubcategoryId", selectedSubcategoryId);
		model.addAttribute("categorySession", categorySession);

		return "staff/staffProductRegist";
	}

	/**
	 * 商品登録処理。
	 *
	 * @param productForm 登録する商品フォーム
	 * @param result バリデーション結果
	 * @param categoryId 選択されたカテゴリID
	 * @param subcategoryId 選択されたサブカテゴリID
	 * @param model モデル
	 * @param session HTTPセッション
	 * @return 商品登録画面のビュー名
	 * @throws Exception 処理中に例外が発生した場合
	 */
	@PostMapping(value = "/staffProductRegist/commit")
	public String staffProductRegist(
			@Validated(ValidGroupOrder.class) @ModelAttribute ProductForm productForm,
			BindingResult result,
			@RequestParam(required = false) String categoryId,
			@RequestParam(required = false) String subcategoryId,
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

		List<CategoryForm> categoryList = staffProductCategoryService.getCategoryList();
		List<SubcategoryForm> subcategoryList = new ArrayList<>();
		String selectedCategoryId = null;
		String selectedSubcategoryId = null;

		//カテゴリーIDが指定されていた場合の処理
		if (categoryId != null && !categoryId.isEmpty()) {
			selectedCategoryId = categoryId;
			subcategoryList = staffProductSubcategoryService.getSubcategory(categoryId);

			//サブカテゴリーIDが指定されていた場合の処理
			if (subcategoryId != null && !subcategoryId.isEmpty()) {
				selectedSubcategoryId = subcategoryId;
			} else {
				model.addAttribute("categoryList", categoryList);
				model.addAttribute("selectedCategoryId", selectedCategoryId);
				model.addAttribute("subcategoryList", subcategoryList);
				model.addAttribute("categorySession", categorySession);
				model.addAttribute("subcategoryError", "サブカテゴリーを選択してください");
				return "staff/staffProductRegist";
			}

		} else {
			model.addAttribute("categoryList", categoryList);
			model.addAttribute("categorySession", categorySession);
			model.addAttribute("categoryError", "カテゴリーを選択してください");
			return "staff/staffProductRegist";
		}

		//セッションに反映
		if (categorySession == null) {
			categorySession = new CategorySession();
		}

		categorySession.setCategoryId(selectedCategoryId);
		categorySession.setSubcategoryId(selectedSubcategoryId);

		//カテゴリー名検索とセッション追加
		for (CategoryForm category : categoryList) {
			if (category.getCategoryId().equals(selectedCategoryId)) {
				categorySession.setCategoryName(category.getCategoryName());
				break;
			}
		}

		//サブカテゴリー名検索とセッション追加
		for (SubcategoryForm sub : subcategoryList) {
			if (sub.getSubcategoryId().equals(selectedSubcategoryId)) {
				categorySession.setSubcategoryName(sub.getSubcategoryName());
				break;
			}
		}
		
		if (result.hasErrors()) {
			//バリデーション表示後のデータ保持のためモデルにセット
			model.addAttribute("categoryList", categoryList);
			model.addAttribute("subcategoryList", subcategoryList);
			model.addAttribute("selectedCategoryId", selectedCategoryId);
			model.addAttribute("selectedSubcategoryId", selectedSubcategoryId);
			model.addAttribute("productForm", productForm);
			model.addAttribute("staffLoginSession", staffLoginSession);
			model.addAttribute("categorySession", categorySession);
			return "staff/staffProductRegist";
		}
		
		//商品ID生成
		String createProductId = staffCreateProductIdService.createProductId(categoryId, subcategoryId);

		if (createProductId == null || createProductId.isEmpty() || createProductId.length() != 11) {
			//System.out.println("商品ID生成失敗：" + createProductId);
			return "redirect:staffProductRegist";
		}
		//System.out.println("商品ID：" + createProductId);

		//商品IDの重複確認
		List<ProductForm> checkProductList = new ArrayList<>();
		checkProductList = staffProductListService.getProductSearchByCategory(productForm);
		for (ProductForm checkproduct : checkProductList) {
			if (checkproduct.getProductId().equals(createProductId)) {
				System.out.println("この商品IDは既に使用されています");
				return "redirect:staffProductRegist";
			}
		}
		//商品IDを設定
		productForm.setProductId(createProductId);

		//割引金額確認
		if (productForm.getProductDiscountPrice() != null && !productForm.getProductDiscountPrice().isEmpty()) {
			//金額比較用の変数
			String priceStr = productForm.getProductPrice();
			String discountStr = productForm.getProductDiscountPrice();
			Integer checkPrice = Integer.parseInt(priceStr);
			Integer checkDiscountPrice = Integer.parseInt(discountStr);

			//割引金額と通常価格の比較
			if (checkDiscountPrice > checkPrice) {
				model.addAttribute("productDiscountPriceError", "割引価格が通常価格を超えています");
				model.addAttribute("categoryList", categoryList);
				model.addAttribute("selectedCategoryId", selectedCategoryId);
				model.addAttribute("subcategoryList", subcategoryList);
				model.addAttribute("selectedSubcategoryId", selectedSubcategoryId);
				model.addAttribute("categorySession", categorySession);
				return "staff/staffProductRegist";
			}

		} else {
			//割引金額に0円を設定
			productForm.setProductDiscountPrice("0");
		}

		//ValidFlag設定
		productForm.setValidFlag("0");

		int numberOfRow = staffProductRegistService.productRegist(productForm);

		if (numberOfRow == 0) {
			model.addAttribute("error", "登録に失敗しました");
			model.addAttribute("categoryList", categoryList);
			model.addAttribute("subcategoryList", subcategoryList);
			model.addAttribute("selectedCategoryId", selectedCategoryId);
			model.addAttribute("productForm", productForm);
			model.addAttribute("staffLoginSession", staffLoginSession);
			model.addAttribute("categorySession", categorySession);
			return "staff/staffProductRegist";
		}
		model.addAttribute("message", MessageList.MSG_504 + "商品ID：" + createProductId);
		session.removeAttribute("categorySession");
		model.addAttribute("categoryList", categoryList);
		model.addAttribute("productForm", new ProductForm());

		return "staff/staffProductRegist";
	}

}
