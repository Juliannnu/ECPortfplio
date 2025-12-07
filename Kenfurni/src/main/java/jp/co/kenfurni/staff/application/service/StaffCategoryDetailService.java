/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffCategoryDetailService>>
 * 概要　　　　　　：Staff用カテゴリ詳細管理サービス。カテゴリの有効/無効切替、
 * 　　　　　　　　名称変更および関連バリデーションを行う。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.repository.StaffCategoryRepository;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;


/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Service
public class StaffCategoryDetailService {
	
	private final StaffCategoryService staffCategoryService;
	private final StaffSubcategoryService staffSubcategoryService;
	private final StaffCategoryRepository staffCategoryRepository;
	
	/**
	 * コンストラクタ。
	 * StaffCategoryService、StaffSubcategoryService、StaffCategoryRepositoryを注入する。
	 * 
	 * @param staffCategoryService Staff用カテゴリサービス
	 * @param staffSubcategoryService Staff用サブカテゴリサービス
	 * @param staffCategoryRepository Staff用カテゴリリポジトリ
	 */
	public StaffCategoryDetailService(StaffCategoryService staffCategoryService, StaffSubcategoryService staffSubcategoryService,
									  StaffCategoryRepository staffCategoryRepository) {
		this.staffCategoryService = staffCategoryService;
		this.staffSubcategoryService = staffSubcategoryService;
		this.staffCategoryRepository = staffCategoryRepository;
	}

	
	/**
	 * 指定されたカテゴリ情報に基づき、カテゴリの有効/無効切替や名称変更を行う。<br>
	 * - 有効/無効フラグが変更された場合は更新処理を行う。<br>
	 * - 無効化時にサブカテゴリが存在する場合は更新不可とする。<br>
	 * - カテゴリ名が変更された場合は重複チェック後に更新を行う。<br>
	 * - 変更がない場合は空文字を返す。<br>
	 * 
	 * @param categoryForm 更新対象のカテゴリ情報を含むフォーム
	 * @return 処理結果のメッセージ（成功・失敗・エラー等）
	 * @throws Exception データベースアクセスや処理中に例外が発生した場合
	 */
	public String update(CategoryForm categoryForm) throws Exception {
		CategoryForm beforeCategory = staffCategoryService.getCategoryDetail(categoryForm.getCategoryId());
		
		if(categoryForm.getValidFlag().equals(beforeCategory.getValidFlag()) && categoryForm.getCategoryName().equals(beforeCategory.getCategoryName())) {
			//登録されている内容と変化がない場合、処理せず空白を返す
			return " ";
		} else {
			if(!categoryForm.getValidFlag().equals(beforeCategory.getValidFlag())) {
				//有効/無効の変更があった場合
				if(categoryForm.getValidFlag().equals("0")) {				
					//有効化
					int successRowNum = staffCategoryRepository.updateValidFlag(0, categoryForm.getCategoryId());
					System.out.println("successRowNum"+successRowNum);
					
					//更新成功の判定はアップデートメソッド実行したときの戻り値が0以上であること。
					if(successRowNum > 0) {
						
						return "カテゴリー情報を更新しました。";
					}else {
						return "更新できませんでした。";
					}
					
					
				} else if(categoryForm.getValidFlag().equals("9")) {
					
					List<CategoryForm> subcategoryList = staffSubcategoryService.getSubcategory(categoryForm.getCategoryId());
					if(subcategoryList.size() > 0) {
						//中分類テーブルから、無効化しようとしている大分類IDを含むレコードを検索し、データがあった場合は以下メッセージを返す
						return "中分類が登録されているために削除できません。";
					} else {
						//中分類テーブルに、無効化しようとしている大分類IDを含むレコードがなかった場合、validFlagを無効化子メッセージを以下返す
						
						//無効化
						int successRowNum = staffCategoryRepository.updateValidFlag(9, categoryForm.getCategoryId());
						
						
						//更新成功の判定はアップデートメソッド実行したときの戻り値が0以上であること。
						if(successRowNum > 0) {
							
							return "カテゴリー情報を更新しました。";
						}else {
							return "更新できませんでした。";
						}
					}
				}
			} else if(!categoryForm.getCategoryName().equals(beforeCategory.getCategoryName())) {
				List<CategoryForm> searchedByNameCategoryList = staffCategoryService.getCategoryListSearchByCategoryName(categoryForm.getCategoryName());
				if(searchedByNameCategoryList.size() > 0) {
					//入力した大分類名をつかって、大分類テーブルで検索をした結果が0件以上の場合以下メッセージを返す。
					return "同じ名称が既に登録されています。";
				} else {
					//入力した大分類名をつかって、大分類テーブルで検索をした結果がなかった場合、大分類名を更新して以下メッセージを返す。
					int successRowNum = staffCategoryRepository.updateCategoryName(categoryForm.getCategoryName(), categoryForm.getCategoryId());
					
					//更新成功の判定はアップデートメソッド実行したときの戻り値が0以上であること。
					if(successRowNum > 0) {
						
						return "カテゴリー情報を更新しました。";
					}else {
						return "更新できませんでした。";
					}
				}
			}
		}
		return "エラーが発生しました。";
	}
}
