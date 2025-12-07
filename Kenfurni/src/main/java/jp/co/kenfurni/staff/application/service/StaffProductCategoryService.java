/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductCategoryService																			
 * 概要　　　　　　：管理者向けの商品カテゴリーの取得・変換サービス																			
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/25 作成者　									
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.application.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.entity.CategoryEntity;
import jp.co.kenfurni.staff.domain.repository.StaffProductCategoryRepository;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;

/**
 * 管理者向けの商品カテゴリーに関するサービスクラス。
 * 
 * <p>カテゴリ情報（大分類）の取得・変換など、プレゼンテーション層とドメイン層の橋渡しを担当します。</p>
 * 
 * @author 
 */
@Service
public class StaffProductCategoryService {

	private StaffProductCategoryRepository staffProductCategoryRepository;
	private ModelMapper modelMapper;

	/**
	 * コンストラクタ
	 * 
	 * @param staffProductCategoryRepository カテゴリ情報取得用リポジトリ
	 * @param modelMapper ModelMapper インスタンス（Entity → Form 変換用）
	 */
	public StaffProductCategoryService(StaffProductCategoryRepository staffProductCategoryRepository,
			ModelMapper modelMapper) {
		super();
		this.staffProductCategoryRepository = staffProductCategoryRepository;
		this.modelMapper = modelMapper;
	}

	/**
	 * カテゴリー（大分類）一覧を取得するメソッド。
	 * 
	 * <p>DB から全カテゴリ情報を取得し、画面表示用の Form オブジェクトに変換して返却します。</p>
	 * 
	 * @return カテゴリー情報を保持した {@code CategoryForm} のリスト
	 * @throws Exception リポジトリ層からの例外を上位へスロー
	 */
	public List<CategoryForm> getCategoryList() throws Exception {

		List<CategoryEntity> entityList = null;
		List<CategoryForm> formList = null;

		entityList = staffProductCategoryRepository.getCategoryAllList();
		formList = convert(entityList);

		return formList;
	}

	/**
	 * カテゴリエンティティのリストを {@code CategoryForm} のリストへ変換するメソッド。
	 *
	 * <p>{@code ModelMapper} を用いて、{@code CategoryEntity} の各プロパティを
	 * {@code CategoryForm} にマッピングします。<br>
	 * これにより、ドメイン層のデータをプレゼンテーション層で扱いやすい形式に変換します。</p>
	 *
	 * @param entityList 変換対象の {@code CategoryEntity} リスト
	 * @return {@code CategoryForm} に変換されたDTOリスト
	 */

	private List<CategoryForm> convert(List<CategoryEntity> entityList) {

		List<CategoryForm> formList = new ArrayList<CategoryForm>();

		for (CategoryEntity entity : entityList) {
			CategoryForm form = modelMapper.map(entity, CategoryForm.class);
			formList.add(form);
		}

		return formList;
	}

}
