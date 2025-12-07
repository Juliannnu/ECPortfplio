/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductSubcategoryService																			
 * 概要　　　　　　：管理者向けの商品サブカテゴリーの取得・変換サービス																	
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

import jp.co.kenfurni.staff.domain.entity.SubcategoryEntity;
import jp.co.kenfurni.staff.domain.repository.StaffProductSubcategoryRepository;
import jp.co.kenfurni.staff.presentation.form.SubcategoryForm;

/**
 * サブカテゴリ情報を扱うサービスクラス。
 * 
 * <p>スタッフ用の商品管理機能において、カテゴリIDに紐づくサブカテゴリ情報の取得や、<br>
 * サブカテゴリエンティティのDTO（SubcategoryForm）への変換処理を担当します。</p>
 */
@Service
public class StaffProductSubcategoryService {
	
	/** サブカテゴリデータ取得用のリポジトリ */
	private StaffProductSubcategoryRepository staffSubcategoryRepository;
	
	/** エンティティ ↔ DTO 間のマッピング用ライブラリ */
	private ModelMapper modelMapper;

	/**
	 * コンストラクタ。
	 * 
	 * @param staffSubcategoryRepository サブカテゴリ情報を取得するリポジトリ
	 * @param modelMapper DTOとエンティティ間のマッピングを行うModelMapper
	 */
	public StaffProductSubcategoryService(StaffProductSubcategoryRepository staffSubcategoryRepository, ModelMapper modelMapper) {
        this.staffSubcategoryRepository = staffSubcategoryRepository;
        this.modelMapper = modelMapper;
    }
	
	/**
	 * 指定されたカテゴリIDに対応するサブカテゴリ一覧を取得する。
	 *
	 * @param categoryId 対象となるカテゴリID
	 * @return 該当するサブカテゴリ情報のリスト（SubcategoryForm）
	 * @throws Exception データベース操作や変換処理でエラーが発生した場合
	 */
	public List<SubcategoryForm> getSubcategory(String categoryId) throws Exception {

		List<SubcategoryEntity> entityList = null;
		List<SubcategoryForm> formList = null;

		entityList = staffSubcategoryRepository.getSubcategoryList(categoryId);
		formList = convert(entityList);

		return formList;
	}

	/**
	 * サブカテゴリエンティティのリストを、画面表示用のDTO（SubcategoryForm）のリストに変換する。
	 * 
	 * @param entityList エンティティのリスト
	 * @return DTO（SubcategoryForm）のリスト
	 */
	private List<SubcategoryForm> convert(List<SubcategoryEntity> entityList) {

		List<SubcategoryForm> formList = new ArrayList<SubcategoryForm>();

		for (SubcategoryEntity entity : entityList) {
			SubcategoryForm form = modelMapper.map(entity, SubcategoryForm.class);
			formList.add(form);
		}

		return formList;
	}
}
