/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：ProductDetailController
 * 概要　　　　　　：商品詳細画面の処理を行うコントローラー。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/16 作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.presentation.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.application.service.ProductDetailCategoryService;
import jp.co.kenfurni.application.service.ProductDetailService;
import jp.co.kenfurni.application.service.ProductDetailSubcategoryService;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.CategoryForm;
import jp.co.kenfurni.presentation.form.ProductForm;
import jp.co.kenfurni.presentation.form.SubcategoryForm;

/**
 * 商品詳細画面に関する処理を行うコントローラークラス。
 * 
 * <p>商品詳細の表示や、カートへの追加処理を担当します。</p>
 * 
 * @author <<作成者(PCアカウント名)>>
 * @version 1.0.0
 */
@Controller
@SessionAttributes({ "loginSession", "cartFormList"})
public class ProductDetailController {
	
	private ProductDetailService productDetailService;
	private ProductDetailCategoryService productDetailCategoryService;
	private ProductDetailSubcategoryService productDetailSubcategoryService;
	
	/**
	 * コンストラクタ。DIによってサービスを注入。
	 * 
	 * @param productDetailService 商品詳細サービス
	 * @param productDetailCategoryService カテゴリー情報取得サービス
	 * @param productDetailSubcategoryService サブカテゴリー情報取得サービス
	 */
	public ProductDetailController(ProductDetailService productDetailService,
			ProductDetailCategoryService productDetailCategoryService,
			ProductDetailSubcategoryService productDetailSubcategoryService) {
		super();
		this.productDetailService = productDetailService;
		this.productDetailCategoryService = productDetailCategoryService;
		this.productDetailSubcategoryService = productDetailSubcategoryService;
	}

	/**
	 * 商品詳細画面に遷移する処理。
	 * 
	 * @param productId 商品ID
	 * @param formattedSaleDate 商品販売開始日（整形後）
	 * @param model SpringのModel
	 * @param session HTTPセッション
	 * @return 商品詳細画面のパス
	 * @throws Exception 各種サービスからの例外
	 */
	@GetMapping(value = "/productDetail")
	public String toProductDetail(
			@RequestParam String productId,
			@RequestParam(required = false)String formattedSaleDate,
			Model model, 
			HttpSession session) throws Exception {
		//ログイン情報を持ったセッションオブジェクトの取得
		LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
		//カート情報を持ったセッションオブジェクトの取得
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
		
		//ログインセッションの確認
		if (loginSession != null && loginSession.getMemberId() != 0) {
			model.addAttribute("LoginSession", loginSession); //ログイン情報をセッションにセット
		}

		//カートセッションの確認
		if (cartFormList != null && !cartFormList.isEmpty()) {
			model.addAttribute("cartFormList", cartFormList); //カート情報をセッションにセット
		}
		
		ProductForm productForm = new ProductForm();
		productForm.setProductId(productId);
		System.out.println(productId);
		
		productForm = productDetailService.getProductDetail(productForm);
		
		//表示用変数
		String categoryName = null;
		String subcategoryName = null;
		
		List<CategoryForm> categoryList = productDetailCategoryService.getCategoryList();
		for(CategoryForm category : categoryList) {
			if(category.getCategoryId().equals(productForm.getCategoryId())) {
				categoryName = category.getCategoryName();
			}
		}
		
		List<SubcategoryForm> subcategoryList = productDetailSubcategoryService.getSubcategoryList();
		for(SubcategoryForm subcategory : subcategoryList) {
			if(subcategory.getSubcategoryId().equals(productForm.getSubcategoryId())) {
				subcategoryName = subcategory.getSubcategoryName();
			}
		}
		
		// 文字列から LocalDate に変換（"yyyy-MM-dd" の形式が前提）
		String dateString = productForm.getProductSaleStartday();
		LocalDate localDate = LocalDate.parse(dateString);

		// フォーマット
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日");
		formattedSaleDate = localDate.format(formatter);
		model.addAttribute("formattedSaleDate", formattedSaleDate);
		
		
		model.addAttribute("productForm", productForm);
		
		List<String> cartProductIdList = new ArrayList<>();
		if (cartFormList != null) {
		    for (CartForm cartProduct : cartFormList) {
		        cartProductIdList.add(cartProduct.getProductId());
		    }
		}
		model.addAttribute("cartProductIdList", cartProductIdList);
		
		// モデルに渡す
		model.addAttribute("categoryName", categoryName);
		model.addAttribute("subcategoryName", subcategoryName);

		return "/user/productDetail";
		
	}
	
	/**
	 * 商品詳細画面からカートに商品を追加する処理。
	 * 
	 * @param productForm 入力された商品情報
	 * @param categoryName カテゴリー名（表示用）
	 * @param subcategoryName サブカテゴリー名（表示用）
	 * @param formattedSaleDate 販売開始日（表示用）
	 * @param model SpringのModel
	 * @param session HTTPセッション
	 * @return 商品詳細画面のパス
	 * @throws Exception 各種サービスからの例外
	 */	
	@PostMapping(value = "/productDetail")	
	public String addCart(
			@ModelAttribute ProductForm productForm,
			@RequestParam String categoryName,
			@RequestParam String subcategoryName,
			@RequestParam String formattedSaleDate,
			Model model,
			HttpSession session) throws Exception {
		
		//ログイン情報を持ったセッションオブジェクトの取得
		LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
		//カート情報を持ったセッションオブジェクトの取得
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
		
		//ログインセッションの確認
		if (loginSession != null && loginSession.getMemberId() != 0) {
			model.addAttribute("LoginSession", loginSession); //ログイン情報をセッションにセット
		}

		//カートセッションの確認
		if (cartFormList != null && !cartFormList.isEmpty()) {
			model.addAttribute("cartFormList", cartFormList); //カート情報をセッションにセット
		}
		
		
	    if (cartFormList == null) {
	    	cartFormList = new ArrayList<CartForm>(); // CartForm はカート情報を保持するクラス 
	    }
	   
		
		List<CategoryForm> categoryList = productDetailCategoryService.getCategoryList();
		for(CategoryForm category : categoryList) {
			if(category.getCategoryId().equals(productForm.getCategoryId())) {
				categoryName = category.getCategoryName();
			}
		}
		
		List<SubcategoryForm> subcategoryList = productDetailSubcategoryService.getSubcategoryList();
		for(SubcategoryForm subcategory : subcategoryList) {
			if(subcategory.getSubcategoryId().equals(productForm.getSubcategoryId())) {
				subcategoryName = subcategory.getSubcategoryName();
			}
		}
		
		// 文字列から LocalDate に変換（"yyyy-MM-dd" の形式が前提）
		String dateString = productForm.getProductSaleStartday();
		LocalDate localDate = LocalDate.parse(dateString); 

		// フォーマット
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日");
		formattedSaleDate = localDate.format(formatter);
	    
	    CartForm cartForm = new CartForm();
	    
	    
	    int quantity = 1; //初期数量
	    boolean isExist = false; //カートに同じ商品が既に存在するか
	    String productId = productForm.getProductId(); //送信された商品ID
	    String productName = productForm.getProductName(); //送信された商品名
	    String productImage = productForm.getProductImage(); //送信された商品画像
	    String productPrice = productForm.getProductPrice(); //送信された商品価格
	    String productDiscountPrice = productForm.getProductDiscountPrice(); //送信された商品割引価格
	    
	    for(CartForm form : cartFormList) {
	    	if(productId.equals(form.getProductId())) {
	    		//既にカート内に追加しようとしている商品がある場合、数量のみ再設定する
	    		isExist = true;
	    		quantity = Integer.parseInt(form.getProductQuantity()) + 1;
	    		form.setProductQuantity(String.valueOf(quantity));
	    		break;
	    	}
	    }
	    //カートに追加しようとしている商品がない場合、カートフォームのフィールドすべてにデータをセット（数量は必ず1になる）
	    if(!isExist) {
	    	cartForm.setProductId(productId);
	        cartForm.setProductName(productName);
	        cartForm.setProductImage(productImage);
	        cartForm.setProductPrice(productPrice); 
	        cartForm.setProductDiscountPrice(productDiscountPrice); 
	        cartForm.setProductQuantity(String.valueOf(quantity));
	        cartFormList.add(cartForm);
	    }
	    
	    // cartProductIdList を初期化して、productIdだけ抽出
	    List<String> cartProductIdList = new ArrayList<>();
	    for(CartForm cartProduct : cartFormList) {
	    	String cartProductId = cartProduct.getProductId();
	    	cartProductIdList.add(cartProductId);
	    }
	    
	    //セッションとモデルにセット
	    session.setAttribute("cartFormList", cartFormList);
	    productForm = productDetailService.getProductDetail(productForm);
		model.addAttribute("categoryName", categoryName);
		model.addAttribute("subcategoryName", subcategoryName);
		model.addAttribute("formattedSaleDate", formattedSaleDate);
	    model.addAttribute("productForm", productForm);
	    model.addAttribute("cartProductIdList", cartProductIdList);
	
		return "user/productDetail";
	}
	
}
