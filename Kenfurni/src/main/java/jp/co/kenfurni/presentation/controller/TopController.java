/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<TopController>>
 * 概要　　　　　　：トップ画面の処理を行うコントローラー。ユーザーのリクエストに応じてカテゴリ情報を取得し、画面表示を行う。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.presentation.controller;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.application.service.CalcCartNumService;
import jp.co.kenfurni.application.service.CategoryService;
import jp.co.kenfurni.application.service.ProductService;
import jp.co.kenfurni.application.service.SubcategoryService;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.common.util.FileNameLists;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.TopForm;


/**
 * @author <<作成者PG>>
 * @version 1.0.0
 *
 */
@Controller
@SessionAttributes({"loginSession","cartFormList"})
public class TopController {
	
	private final CategoryService categoryService;
	private final SubcategoryService subcategoryService;
	private final ProductService productService;
	private final CalcCartNumService calcCartNumService;
	
	TopForm topForm;

	

	/**
	 * トップ画面のコントローラークラス。
	 * <p>
	 * トップ画面の表示に関するリクエストを処理し、
	 * カテゴリ情報などの初期データの設定を行います。
	 * </p>
	 *
	 * @param categoryService
	 *            カテゴリ情報を取得するサービスクラス。依存性注入により提供されます。
	 * @param subcategoryService
	 *            サブカテゴリ情報を取得するサービスクラス。依存性注入により提供されます。
	 * @param productService
	 *            商品情報を取得するサービスクラス。依存性注入により提供されます。
	 * @param calcCartNumService
	 *            カート内商品数を計算するサービスクラス。依存性注入により提供されます。
	 */
    public TopController(CategoryService categoryService, SubcategoryService subcategoryService,
    		ProductService productService, CalcCartNumService calcCartNumService) {
        this.categoryService = categoryService;
        this.subcategoryService = subcategoryService;
        this.productService = productService;
        this.calcCartNumService = calcCartNumService;
    }

	
    /**
     * トップ画面を表示するGETリクエストのハンドラメソッド。
     *
     * <p>モデルに以下のデータを設定し、トップ画面 (top.html) を表示します。</p>
     * <ul>
     *   <li>カテゴリリスト（categoryList） - コンボボックス用</li>
     *   <li>トップ画面用フォームオブジェクト（topForm）</li>
     *   <li>ログインユーザー情報（loginSession） - セッションから取得</li>
     *   <li>カート内の商品数（cartNum） - セッションから取得し計算</li>
     *   <li>指定期間の上位5件商品（nextMonthProducts）</li>
     *   <li>選択されたカテゴリ・サブカテゴリID（selectedCategoryId, selectedSubcategoryId） - 初期値はnull</li>
     * </ul>
     *
     * @param model 画面に渡すデータを保持するモデルオブジェクト
     * @param session HTTPセッション情報
     * @return トップ画面のテンプレート名（"top"）
     * @throws Exception カテゴリ情報の取得失敗やその他予期しないエラーが発生した場合
     */
	@GetMapping("/top")
	public String toTop(Model model, HttpSession session) throws Exception  {
		//▼▼▼-----セッション関連-----▼▼▼
		//
		
		// セッションからユーザー情報を取得
	    LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
	    // もしカートが null ではないなら、ログインセッションをmodelにセット
	    if (loginSession != null) {
	    	model.addAttribute("loginSession", loginSession);
	    }else {
	    	model.addAttribute("loginSession", null);
	    }
	    
	    // セッションからカート情報を取得
	    @SuppressWarnings("unchecked")
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
	    //カートセッションの有無
	    if (cartFormList == null) {
	    	//セッションがなかった場合、modelのキーcartNumに0をセット
	    	model.addAttribute("cartNum", 0);
	    } else {
	    	//セッションがあった場合、calcCartNumメソッドでカートの数量を計算し、modelのキーcartNumに値をセット
	    	int cartNum = calcCartNumService.calcCartNum(cartFormList);
	    	model.addAttribute("cartNum", cartNum);
	    }
	    //
	    //▲▲▲-----セッション関連-----▲▲▲
	    
	    
	    
	    //▼▼▼-----翌月じゃないけど指定した期間の上位5件の商品表示関連-----▼▼▼
	    //
	    Date month1 = Date.valueOf("2022-01-01");
	    Date month2 = Date.valueOf("2022-12-01");
	    
	    model.addAttribute("nextMonthProducts", productService.getNextMonthProductList(month1, month2));
	    //
	    //▲▲▲-----翌月じゃないけど指定した期間の上位5件の商品表示関連-----▲▲▲
	    
	    
		
		String selectedCategoryId = null;
		String selectedSubcategoryId = null;
		model.addAttribute("selectedCategoryId", selectedCategoryId);
		model.addAttribute("selectedSubcategoryId", selectedSubcategoryId);
		
		TopForm topForm = new TopForm();
		model.addAttribute("categoryList", categoryService.getCategoryList());
		model.addAttribute("topForm", topForm);
		return FileNameLists.TOTOP;
	}
	
	/**
	 * 指定されたカテゴリIDに紐づくサブカテゴリ一覧を取得し、JSON形式でレスポンスするメソッド。
	 *
	 * <p>POSTリクエストでカテゴリIDを受け取り、対応するサブカテゴリのリストを返却します。</p>
	 *
	 * @param categoryId 選択された大分類カテゴリのID
	 * @return サブカテゴリ情報のリスト。該当なしまたはエラー時は空リストを返す。
	 * @throws Exception サブカテゴリ情報の取得処理中に例外が発生する可能性あり（内部でキャッチされている）
	 */
	@PostMapping("/getSubcategories")
	public ResponseEntity<List<TopForm>> getSubcategories(@RequestParam String categoryId) {
	    try {
	        // サブカテゴリの取得
	        List<TopForm> subcategoryList = subcategoryService.getSubcategory(categoryId);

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
	 * 指定されたカテゴリおよびサブカテゴリに基づいて商品を検索し、トップ画面を表示するメソッド。
	 * 
	 * <p>ユーザーのセッション情報およびカート情報を取得し、モデルにセットします。また、
	 * 翌月ではないが指定期間の上位5件の商品情報も取得してモデルにセットします。</p>
	 * 
	 * <p>カテゴリが未選択（"選択してください"）の場合は、検索処理を行わずトップ画面を表示します。</p>
	 * 
	 * @param topForm ユーザーからの入力情報を保持するフォームオブジェクト（カテゴリID、サブカテゴリIDなど）
	 * @param model ビューに渡すデータを格納するモデルオブジェクト
	 * @param session ユーザーのセッション情報
	 * @return トップ画面のテンプレート名（通常はtop.htmlを表示）
	 * @throws Exception 商品情報やカテゴリ情報の取得時に予期しないエラーが発生した場合
	 */
	@PostMapping("/top/searchByCategory")
	public String searchByCateory(@ModelAttribute TopForm topForm, Model model, HttpSession session) throws Exception  {
		
		//▼▼▼-----翌月じゃないけど指定した期間の上位5件の商品表示関連-----▼▼▼
	    //
	    Date month1 = Date.valueOf("2022-01-01");
	    Date month2 = Date.valueOf("2022-12-01");
	    
	    model.addAttribute("nextMonthProducts", productService.getNextMonthProductList(month1, month2));
	    //
	    //▲▲▲-----翌月じゃないけど指定した期間の上位5件の商品表示関連-----▲▲▲
	    
	    
	    
		// セッションからユーザー情報を取得
	    LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
	    // もしカートが null ではないなら、ログインセッションをmodelにセット
	    if (loginSession != null) {
	    	model.addAttribute("loginSession", loginSession);
	    }else {
	    	model.addAttribute("loginSession", null);
	    }
	    
	    // セッションからカート情報を取得
	    @SuppressWarnings("unchecked")
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
	    //カートセッションの有無
	    if (cartFormList == null) {
	    	//セッションがなかった場合、modelのキーcartNumに0をセット
	    	model.addAttribute("cartNum", 0);
	    } else {
	    	//セッションがあった場合、calcCartNumメソッドでカートの数量を計算し、modelのキーcartNumに値をセット
	    	int cartNum = calcCartNumService.calcCartNum(cartFormList);
	    	model.addAttribute("cartNum", cartNum);
	    }
		
		model.addAttribute("categoryList", categoryService.getCategoryList());
		model.addAttribute("topForm", topForm);
		
		//カテゴリ未選択で検索ボタン押下した場合、処理せずトップ画面表示
		if(topForm.getCategoryId().equals("選択してください")) {
			return FileNameLists.TOTOP;
		}
		String inputProductName = "";
		model.addAttribute("selectedCategoryId", topForm.getCategoryId());
		model.addAttribute("selectedSubcategoryId", topForm.getSubcategoryId());
		model.addAttribute("inputProductName", inputProductName);
		
		List<TopForm> productList = productService.getProductListByCategory(topForm);
		if(productList.size() == 0) {
			model.addAttribute("message", "該当する商品がありません。");
			model.addAttribute("productList", null);
		}
		model.addAttribute("productList", productList);
		return FileNameLists.TOTOP;
	}
	
	/**
	 * 入力された商品名に基づいて商品を検索し、トップ画面を表示するメソッド。
	 * 
	 * <p>ユーザーのセッション情報およびカート情報を取得し、モデルにセットします。また、
	 * 翌月ではないが指定期間の上位5件の商品情報も取得してモデルにセットします。</p>
	 * 
	 * <p>カテゴリプルダウンは未選択状態で表示されます。</p>
	 * 
	 * @param topForm ユーザーからの入力情報を保持するフォームオブジェクト
	 * @param inputProductName 検索対象の商品名（部分一致などに利用）
	 * @param model ビューに渡すデータを格納するモデルオブジェクト
	 * @param session ユーザーのセッション情報
	 * @return トップ画面のテンプレート名（通常はtop.htmlを表示）
	 * @throws Exception 商品情報の取得やセッション処理で予期しないエラーが発生した場合
	 */
	@PostMapping("/top/searchByProductName")
	public String searchByProductName(@ModelAttribute TopForm topForm,
									  @RequestParam(name = "inputProductName", required = false) String inputProductName,
									  Model model, HttpSession session) throws Exception  {
		
		//▼▼▼-----翌月じゃないけど指定した期間の上位5件の商品表示関連-----▼▼▼
	    //
	    Date month1 = Date.valueOf("2022-01-01");
	    Date month2 = Date.valueOf("2022-12-01");
	    
	    model.addAttribute("nextMonthProducts", productService.getNextMonthProductList(month1, month2));
	    //
	    //▲▲▲-----翌月じゃないけど指定した期間の上位5件の商品表示関連-----▲▲▲
	    
	    
	    
		
		// セッションからユーザー情報を取得
	    LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
	    // もしカートが null ではないなら、ログインセッションをmodelにセット
	    if (loginSession != null) {
	    	model.addAttribute("loginSession", loginSession);
	    }else {
	    	model.addAttribute("loginSession", null);
	    }
	    
	    // セッションからカート情報を取得
	    @SuppressWarnings("unchecked")
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
	    //カートセッションの有無
	    if (cartFormList == null) {
	    	//セッションがなかった場合、modelのキーcartNumに0をセット
	    	model.addAttribute("cartNum", 0);
	    } else {
	    	//セッションがあった場合、calcCartNumメソッドでカートの数量を計算し、modelのキーcartNumに値をセット
	    	int cartNum = calcCartNumService.calcCartNum(cartFormList);
	    	model.addAttribute("cartNum", cartNum);
	    }
	    
		
		//カテゴリプルダウンは未選択状態でセット
		String selectedCategoryId = null;
		String selectedSubcategoryId = null;
		model.addAttribute("selectedCategoryId", selectedCategoryId);
		model.addAttribute("selectedSubcategoryId", selectedSubcategoryId);
		model.addAttribute("inputProductName", inputProductName);
		
		model.addAttribute("categoryList", categoryService.getCategoryList());
		model.addAttribute("topForm", topForm);
		
		
		List<TopForm> productList = productService.getProductListByPuroductName(inputProductName);
		if(productList == null || productList.size() == 0) {
			model.addAttribute("message", "該当する商品がありません。");
			model.addAttribute("productList", productList);
		}
		model.addAttribute("productList", productList);
		return FileNameLists.TOTOP;
	}
	
	
	/**
	 * トップ画面から指定された商品をカートに追加し、再度トップ画面を表示するメソッド。
	 * 
	 * <p>既にカートに同じ商品がある場合は数量を増やし、なければ新規にカートに追加する。
	 * また、翌月ではないが指定した期間の上位5件の商品をモデルにセットし、
	 * ユーザーのセッション情報やカートの合計数量もモデルに設定する。</p>
	 * 
	 * <p>検索条件やカテゴリ選択状態もモデルに保持し、追加操作後も画面の状態を維持する。</p>
	 * 
	 * @param topForm 商品情報や選択されたカテゴリ情報を保持するフォームオブジェクト
	 * @param inputProductName 検索で入力された商品名（空文字の場合はカテゴリ検索を利用）
	 * @param selectedCategoryId 選択された大分類ID（カテゴリプルダウンの状態維持に使用）
	 * @param selectedSubcategoryId 選択された中分類ID（サブカテゴリプルダウンの状態維持に使用）
	 * @param model ビューに渡すデータを格納するモデルオブジェクト
	 * @param session ユーザーのセッション情報
	 * @return トップ画面のテンプレート名（通常はtop.htmlを表示）
	 * @throws Exception カート処理や商品情報取得時にエラーが発生した場合
	 */
	@PostMapping("/top/addItemToCart")
	public String addItemToCart(@ModelAttribute TopForm topForm,
								@RequestParam(name = "inputProductName", required = false) String inputProductName,
								@RequestParam(name = "selectedCategoryId", required = false) String selectedCategoryId,
								@RequestParam(name = "selectedSubcategoryId", required = false) String selectedSubcategoryId,
								Model model, HttpSession session) throws Exception {
		
		
		//▼▼▼-----翌月じゃないけど指定した期間の上位5件の商品表示関連-----▼▼▼
	    //
	    Date month1 = Date.valueOf("2022-01-01");
	    Date month2 = Date.valueOf("2022-12-01");
	    
	    model.addAttribute("nextMonthProducts", productService.getNextMonthProductList(month1, month2));
	    //
	    //▲▲▲-----翌月じゃないけど指定した期間の上位5件の商品表示関連-----▲▲▲
		
		
		
		
		// セッションからカート情報を取得
	    @SuppressWarnings("unchecked")
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
	    // もしカートが null なら、新規作成してセッションにセット
	    if (cartFormList == null) {
	    	cartFormList = new ArrayList<CartForm>(); // CartForm はカート情報を保持するクラス 
	    }
	    
	    CartForm cartForm = new CartForm();
	    
	    
	    int quantity = 1; //初期数量
	    boolean isExist = false; //カートに同じ商品が既に存在するか
	    String productId = topForm.getProductId(); //送信された商品ID
	    String productName = topForm.getProductName(); //送信された商品名
	    String productImage = topForm.getProductImage(); //送信された商品画像
	    String productPrice = topForm.getProductPrice(); //送信された商品価格
	    String productDiscountPrice = topForm.getProductDiscountPrice(); //送信された商品割引価格
	    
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
	    
	    //セッションにカート情報をセット
	    session.setAttribute("cartFormList", cartFormList);
	    
	    //セッションがあった場合、calcCartNumメソッドでカートの数量を計算し、modelのキーcartNumに値をセット
    	int cartNum = calcCartNumService.calcCartNum(cartFormList);
    	model.addAttribute("cartNum", cartNum);
	    
	    
	    if(!inputProductName.isBlank()) {
	    	model.addAttribute("productList", productService.getProductListByPuroductName(inputProductName)); //カートに追加するボタン押下時の画面の状態になるようデータセット 
	    }else {
	    	topForm.setCategoryId(selectedCategoryId); //カートに追加するボタン押下時のカテゴリの値をtopFormのcategoryIdにセット
			topForm.setSubcategoryId(selectedSubcategoryId); //カートに追加するボタン押下時のサブカテゴリの値をtopFormのsabcategoryIdにセット	    
			model.addAttribute("productList", productService.getProductListByCategory(topForm)); //カートに追加するボタン押下時の画面の状態になるようデータセット 
	    }
	    model.addAttribute("categoryList", categoryService.getCategoryList()); //大分類プルダウンにデータセット  
		model.addAttribute("topForm", topForm); //topFormクラス型オブジェクトセット	
		
		
		//再表示のとき、元の状態にセットする
		model.addAttribute("selectedCategoryId", selectedCategoryId);
		model.addAttribute("selectedSubcategoryId", selectedSubcategoryId);
		model.addAttribute("inputProductName", inputProductName);
		return FileNameLists.TOTOP;
	}
}
