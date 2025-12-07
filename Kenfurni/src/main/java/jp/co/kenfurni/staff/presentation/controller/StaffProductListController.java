/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductListController																			
 * 概要　　　　　　：管理者の商品一覧検索画面の処理を行うコントローラー。														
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.staff.application.service.StaffProductCategoryService;
import jp.co.kenfurni.staff.application.service.StaffProductListService;
import jp.co.kenfurni.staff.application.service.StaffProductSubcategoryService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;
import jp.co.kenfurni.staff.presentation.form.CategorySession;
import jp.co.kenfurni.staff.presentation.form.ProductForm;
import jp.co.kenfurni.staff.presentation.form.SubcategoryForm;
/**
 * 商品一覧画面の制御を行うコントローラクラス。
 * <p>
 * カテゴリ・サブカテゴリ選択や商品一覧検索など、画面の表示・遷移ロジックを提供する。
 * </p>
 */
@Controller
@SessionAttributes({ "staffLoginSession", "categorySession" })
public class StaffProductListController {

	private StaffProductCategoryService staffProductCategoryService;
	private StaffProductSubcategoryService staffProductSubcategoryService;
	private StaffProductListService staffProductListService;

	/**
	 * コンストラクタ：必要なサービスを注入
	 * 
	 * @param staffProductCategoryService カテゴリ情報取得用サービス
	 * @param staffProductSubcategoryService サブカテゴリ情報取得用サービス
	 * @param staffProductListService 商品検索用サービス
	 */
	public StaffProductListController(StaffProductCategoryService staffProductCategoryService,
			StaffProductSubcategoryService staffProductSubcategoryService,
			StaffProductListService staffProductListService) {
		super();
		this.staffProductCategoryService = staffProductCategoryService;
		this.staffProductSubcategoryService = staffProductSubcategoryService;
		this.staffProductListService = staffProductListService;
	}
	/**
	 * `@SessionAttributes` に使用する categorySession を初期化。
	 * 
	 * @return 新しい CategorySession オブジェクト
	 */
	@ModelAttribute("categorySession")
	public CategorySession categorySession() {
		return new CategorySession();
	}
	
	/**
	 * 商品一覧画面の初期表示処理。
	 * <p>
	 * セッションと権限をチェックし、カテゴリ・サブカテゴリの一覧を取得して画面を構成。
	 * </p>
	 *
	 * @param categoryId     選択された大分類ID（任意）
	 * @param subcategoryId  選択された中分類ID（任意）
	 * @param model          Modelオブジェクト
	 * @param session        HTTPセッション
	 * @return 商品一覧画面のテンプレート名
	 * @throws Exception 例外が発生した場合
	 */
	@GetMapping(value = "/staffProductList")
	public String tostaffProductList(
			@RequestParam(required = false)String categoryId,
			@RequestParam(required = false)String subcategoryId,
			Model model,
			HttpSession session) throws Exception {

		//ログイン情報を持ったセッションオブジェクトの取得
		StaffLoginSession staffLoginSession = (StaffLoginSession) session.getAttribute("staffLoginSession");
		
		//セッション確認
		if (staffLoginSession == null) {
			return "staff/staffLogin";
		}

		//権限確認	
		if (staffLoginSession.getStaffAuthorityFlag() != 0) {
			//権限なし
			return "staff/staffMenu";
		}
		
		//カテゴリー情報を持ったセッションオブジェクトの取得
		CategorySession categorySession = (CategorySession) session.getAttribute("categorySession");
		if (categorySession == null) {
		    categorySession = new CategorySession();
		    session.setAttribute("categorySession", categorySession);
		} 

		//カテゴリー一覧取得
		List<CategoryForm> categoryList = new ArrayList<>();
		categoryList = staffProductCategoryService.getCategoryList();
		
		//プルダウン表示設定
		String selectedCategoryId = null;
		if(categoryId != null && !"未選択".equals(categoryId)) {
			selectedCategoryId = categoryId;
		}
		
		String selectedSubcategoryId = null;
		//サブカテゴリー一覧取得
		List<SubcategoryForm> subcategoryList = new ArrayList<>();
	    if (categoryId != null && !"未選択".equals(categoryId)) {
	    	subcategoryList = staffProductSubcategoryService.getSubcategory(categoryId);
	    }
				
		//モデルにセット
		model.addAttribute("categoryList", categoryList);
		model.addAttribute("subcategoryList", subcategoryList);
		model.addAttribute("selectedCategoryId", selectedCategoryId);
		model.addAttribute("selectedSubcategoryId", selectedSubcategoryId);
		model.addAttribute("staffLoginSession", staffLoginSession);
		model.addAttribute("categorySession", categorySession);

		return "staff/staffProductList";

	}
	
	
	/**
	 * カテゴリ選択後にサブカテゴリを表示する処理。
	 *
	 * @param categoryId 選択されたカテゴリID
	 * @param model      Modelオブジェクト
	 * @param session    HTTPセッション
	 * @return 商品一覧画面テンプレート名
	 * @throws Exception 処理中に発生した例外
	 */
	@PostMapping(value = "/staffProductList/category")
	public String choiceCategory(
			@RequestParam(required = false) String categoryId,
			Model model,
			HttpSession session) throws Exception {
	
		//ログイン情報を持ったセッションオブジェクトの取得
		StaffLoginSession staffLoginSession = (StaffLoginSession) session.getAttribute("staffLoginSession");

		//セッション確認
		if (staffLoginSession == null) {
			return "/staff/staffLogin";
		}
	
		//権限確認	
		if (staffLoginSession.getStaffAuthorityFlag() != 0) {
			//権限なし
			return "/staff/staffMenu";
		}
		
		//カテゴリー情報を持ったセッションオブジェクトの取得
		CategorySession categorySession = (CategorySession) session.getAttribute("categorySession");
		if (categorySession == null) {
		    categorySession = new CategorySession();
		    session.setAttribute("categorySession", categorySession);
		} 
		
		//カテゴリー一覧取得
		List<CategoryForm> categoryList = new ArrayList<>();
		categoryList = staffProductCategoryService.getCategoryList();
		
		//サブカテゴリー一覧取得
		List<SubcategoryForm> subcategoryList = new ArrayList<>();
	    if (categoryId != null && !"未選択".equals(categoryId)) {
	    	subcategoryList = staffProductSubcategoryService.getSubcategory(categoryId);
	    } else {
	    	model.addAttribute("message", "カテゴリが選択されていません");
	    }
	    
	    
		//セッションにカテゴリーIDとカテゴリー名を格納
		categorySession.setCategoryId(categoryId);
		
		String categoryName = null;
		for (CategoryForm category : categoryList) {
		    if (category.getCategoryId().equals(categoryId)) {
		        categoryName = category.getCategoryName();
		        break;
		    }
		}
		categorySession.setCategoryName(categoryName);
		
		//モデルにセット
		model.addAttribute("selectedCategoryId", categoryId);
		model.addAttribute("selectedSubcategoryId", null);
		model.addAttribute("categoryList", categoryList);
	    model.addAttribute("subcategoryList", subcategoryList); 
		model.addAttribute("staffLoginSession", staffLoginSession);
		model.addAttribute("categorySession", categorySession);
		
		return "staff/staffProductList";

	}
	
	/**
	 * カテゴリ・サブカテゴリに基づく商品検索処理。
	 * <p>
	 * 商品が存在しない場合はメッセージを表示する。
	 * </p>
	 *
	 * @param categoryId     選択されたカテゴリID
	 * @param subcategoryId  選択されたサブカテゴリID
	 * @param model          Modelオブジェクト
	 * @param session        HTTPセッション
	 * @return 商品一覧画面テンプレート名
	 * @throws Exception 処理中に発生した例外
	 */
	@PostMapping(value = "/staffProductList/search")
	public String searchProduct(
	        @RequestParam String categoryId,
	        @RequestParam String subcategoryId,
	        Model model,
	        HttpSession session) throws Exception {

	    // セッションチェック
	    StaffLoginSession staffLoginSession = (StaffLoginSession) session.getAttribute("staffLoginSession");
		//カテゴリー情報を持ったセッションオブジェクトの取得
		CategorySession categorySession = (CategorySession) session.getAttribute("categorySession");
		if (categorySession == null) {
		    categorySession = new CategorySession();
		    session.setAttribute("categorySession", categorySession);
		}
		
	    if (staffLoginSession == null) {
	        return "staff/staffLogin";
	    }

	    if (staffLoginSession.getStaffAuthorityFlag() != 0) {
	        return "staff/staffMenu";
	    }
	    
	  //カテゴリー一覧取得
  		List<CategoryForm> categoryList = new ArrayList<>();
  		categoryList = staffProductCategoryService.getCategoryList();
  		
  		//サブカテゴリー一覧取得
  		List<SubcategoryForm> subcategoryList = new ArrayList<>();
  	    if (categoryId != null && !"未選択".equals(categoryId)) {
  	    	subcategoryList = staffProductSubcategoryService.getSubcategory(categoryId);
  	    } else {
  	    	model.addAttribute("message", "カテゴリが選択されていません");
  	    }
	    
  	    //セッションにカテゴリーIDとカテゴリー名を格納
		categorySession.setCategoryId(categoryId);
		String categoryName = null;
		for (CategoryForm category : categoryList) {
		    if (category.getCategoryId().equals(categoryId)) {
		        categoryName = category.getCategoryName();
		        categorySession.setCategoryName(categoryName);
		        break;
		    }
		}
		
		categorySession.setSubcategoryId(subcategoryId);
		String subcategoryName = null;
		for (SubcategoryForm subcategory : subcategoryList) {
		    if (subcategory.getSubcategoryId().equals(subcategoryId)) {
		        subcategoryName = subcategory.getSubcategoryName();
		        categorySession.setSubcategoryName(subcategoryName);
		        break;
		    }
		}		
		
		
		//条件検索
		ProductForm productForm = new ProductForm();

		List<ProductForm> searchProductList = new ArrayList<>();
		if(categoryId != null && subcategoryId != null && !subcategoryId.equals("未選択")) {
			productForm.setCategoryId(categoryId);
			productForm.setSubcategoryId(subcategoryId);
			searchProductList = staffProductListService.getProductSearchByCategory(productForm);
			if(searchProductList.size() == 0) {
				model.addAttribute("message", "該当する商品はありません");
			}
		} else if(categoryId != null && subcategoryId.equals("未選択")) {
			model.addAttribute("message", "サブカテゴリが選択されていません");
		} else {
			model.addAttribute("message", "想定外のエラーです。システム管理者にお問い合わせください。");
		}
		
	    // モデルに再設定
		model.addAttribute("selectedCategoryId", categoryId);
		model.addAttribute("selectedSubcategoryId", subcategoryId); 
		model.addAttribute("categoryList", categoryList);
	    model.addAttribute("subcategoryList", subcategoryList);
	    model.addAttribute("searchProductList",searchProductList);
	    model.addAttribute("staffLoginSession", staffLoginSession);
		model.addAttribute("categorySession", categorySession);
		
		return "staff/staffProductList";
	}

}
