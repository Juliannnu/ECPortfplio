/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffSubcategoryDetailService>>
 * 概要　　　　　　：分類一覧画面で選択されたサブカテゴリの有効／無効フラグや名称の変更を検知し、
 * 　　　　　　　　変更内容に応じて適切にデータベースの更新処理を行う。また、重複したサブカテゴリ名の登録防止も担う。
 * 　　　　　　　　StaffSubcategoryServiceおよびStaffSubcategoryRepositoryを利用し業務ロジックとDB操作の橋渡し役を果たす。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.repository.StaffSubcategoryRepository;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;


/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Service
public class StaffSubcategoryDetailService {
	

	private final StaffSubcategoryService staffSubcategoryService;
	private final StaffSubcategoryRepository staffSubcategoryRepository;
	
	/**
	 * StaffSubcategoryDetailServiceのコンストラクタ。<br>
	 * StaffSubcategoryServiceおよびStaffSubcategoryRepositoryのインスタンスを注入し、
	 * サブカテゴリの詳細情報更新処理を実行できるように初期化する。
	 * 
	 * @param staffSubcategoryService サブカテゴリに関する業務ロジックを提供するサービス
	 * @param staffSubcategoryRepository サブカテゴリのデータ操作を行うリポジトリ
	 */
	public StaffSubcategoryDetailService(StaffSubcategoryService staffSubcategoryService,
									     StaffSubcategoryRepository staffSubcategoryRepository) {

		this.staffSubcategoryService = staffSubcategoryService;
		this.staffSubcategoryRepository = staffSubcategoryRepository;
	}

	
	/**
	 * サブカテゴリの詳細情報を更新するメソッド。<br>
	 * 入力されたサブカテゴリ情報と既存の情報を比較し、有効／無効フラグや名称に変更があった場合、
	 * それぞれに応じた更新処理を実施する。<br>
	 * また、サブカテゴリ名の重複チェックも行い、重複があれば更新を行わずエラーメッセージを返す。<br>
	 * 
	 * @param categoryForm 更新対象のサブカテゴリ情報を含むフォームデータ
	 * @return 更新結果を示すメッセージ（成功、重複エラー、更新不可など）
	 * @throws Exception 更新処理中に例外が発生した場合
	 */
	public String update(CategoryForm categoryForm) throws Exception {
		
		CategoryForm beforeSubcategory = staffSubcategoryService.getSubcategoryBySubcategoryId(categoryForm.getCategoryId(), categoryForm.getSubcategoryId());
		System.out.println(beforeSubcategory.getCategoryId()+beforeSubcategory.getSubcategoryId()+beforeSubcategory.getSubcategoryName()+beforeSubcategory.getValidFlag());
		
		if(categoryForm.getValidFlag().equals(beforeSubcategory.getValidFlag()) && categoryForm.getSubcategoryName().equals(beforeSubcategory.getSubcategoryName())) {
			//登録されている内容と変化がない場合、処理せず空白を返す
			System.out.println("変化ありませんでした");
			return " ";
		} else {
			if(!categoryForm.getValidFlag().equals(beforeSubcategory.getValidFlag())) {
				//有効/無効の変更があった場合
				if(categoryForm.getValidFlag().equals("0")) {
					
					//有効化
					int successRowNum = staffSubcategoryRepository.updateValidFlag(0, categoryForm.getCategoryId(), categoryForm.getSubcategoryId());
					
					
					//更新成功の判定はアップデートメソッド実行したときの戻り値が0以上であること。
					if(successRowNum > 0) {
						
						return "カテゴリー情報を更新しました。";
					}else {
						return "更新できませんでした。";
					}
					
					
				} else {

						
						//無効化
						int successRowNum = staffSubcategoryRepository.updateValidFlag(9, categoryForm.getCategoryId(), categoryForm.getSubcategoryId());
						
						
						//更新成功の判定はアップデートメソッド実行したときの戻り値が0以上であること。
						if(successRowNum > 0) {
							
							return "カテゴリー情報を更新しました。";
						}else {
							return "更新できませんでした。";
						}
					
				}
			} else if(!categoryForm.getSubcategoryName().equals(beforeSubcategory.getSubcategoryName())) {
				List<CategoryForm> searchedByNameSubcategoryList = staffSubcategoryService.getSubcategoryListSearchBySubcategoryName(categoryForm.getSubcategoryName());
				if(searchedByNameSubcategoryList.size() > 0) {
					//入力した大分類名をつかって、大分類テーブルで検索をした結果が0件以上の場合以下メッセージを返す。
					return "同じ名称が既に登録されています。";
				} else {
					//入力した大分類名をつかって、大分類テーブルで検索をした結果がなかった場合、大分類名を更新して以下メッセージを返す。
					int successRowNum = staffSubcategoryRepository.updateSubcategoryName(categoryForm.getSubcategoryName(), categoryForm.getCategoryId(), categoryForm.getSubcategoryId());
					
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
