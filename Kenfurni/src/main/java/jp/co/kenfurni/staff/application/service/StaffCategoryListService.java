/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffCategoryListService>>
 * 概要　　　　　　：Staff用カテゴリ一覧表示サービス。カテゴリおよびサブカテゴリの
 * 　　　　　　　　リストを成形し、画面表示に適した形式で提供する。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.application.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.presentation.form.CategoryForm;


/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Service
public class StaffCategoryListService {
	
	private final StaffSubcategoryService staffSubcategoryService;
	
	/**
	 * コンストラクタ。StaffSubcategoryServiceのインスタンスを受け取り初期化する。
	 * 
	 * @param staffSubcategoryService サブカテゴリサービスのインスタンス
	 */
	public StaffCategoryListService(StaffSubcategoryService staffSubcategoryService) {
		this.staffSubcategoryService = staffSubcategoryService;
	}

	
	/**
	 * 指定されたカテゴリリストおよびサブカテゴリリストから、選択されたカテゴリIDに対応する
	 * サブカテゴリ情報を成形して返す。<br>
	 * - サブカテゴリの有効/無効フラグを整形し、
	 * - 最初のサブカテゴリのカテゴリ名に大分類名をセットし、
	 * - その他のサブカテゴリはカテゴリIDをnullに設定する。
	 * 
	 * @param categoryList 大分類カテゴリのリスト
	 * @param subcategoryList サブカテゴリのリスト
	 * @param selectedCategoryId 選択されたカテゴリID（文字列）
	 * @return 成形済みのサブカテゴリリスト
	 * @throws Exception データ取得または変換処理中にエラーが発生した場合
	 */
	public List<CategoryForm> setCategoryList(List<CategoryForm> categoryList, List<CategoryForm> subcategoryList, String selectedCategoryId) throws Exception {
		
		int numSelectedCategoryId = Integer.parseInt(selectedCategoryId);
		
		for(int i = 0; i < subcategoryList.size(); i++) {
			
			//無効の時だけsValidFlagにデータセット
			if(subcategoryList.get(i).getValidFlag().equals("9")) {
				subcategoryList.get(i).setSValidFlag("無効");
			}
			
			subcategoryList.get(i).setValidFlag(null); //全てnullにしておく（なくてもいいけど一応）
			
			if(i == 0) {
				subcategoryList.get(i).setCategoryName(categoryList.get(numSelectedCategoryId-1).getCategoryName()); //サブカテゴリ情報の1つ目のデータのcategoryNameにカテゴリ名を格納
				if(categoryList.get(numSelectedCategoryId-1).getValidFlag() == "9") {
					subcategoryList.get(i).setCValidFlag("無効"); //サブカテゴリ情報の1つ目のデータのcValidFlagに無効の場合だけデータセット
				}	
			}else {
				subcategoryList.get(i).setCategoryId(null); //サブカテゴリ情報の1つ目のデータ以外のカテゴリIDを全てnullにしておく
			}
		}
		return subcategoryList;
	}
	
	
	
	/**
	 * 全カテゴリリストを受け取り、それぞれのカテゴリに紐づくサブカテゴリリストを成形し、
	 * すべてのサブカテゴリ情報を結合したリストを返す。<br>
	 * 画面表示用にカテゴリ・サブカテゴリ情報を一括で取得・整形するためのメソッド。
	 * 
	 * @param categoryList 大分類カテゴリのリスト
	 * @return 成形済みのすべてのサブカテゴリを含むリスト
	 * @throws Exception データ取得または変換処理中にエラーが発生した場合
	 */
	public List<CategoryForm> setAllCategoryAndSubcategoryList(List<CategoryForm> categoryList) throws Exception {
		List<CategoryForm> allList = new ArrayList<CategoryForm>();
		
		for(CategoryForm category : categoryList) {
			for(CategoryForm subcategory : setCategoryList(categoryList, staffSubcategoryService.getSubcategory(category.getCategoryId()), category.getCategoryId())) {
				allList.add(subcategory);
			}
		}

		return allList;
	}
	
}
