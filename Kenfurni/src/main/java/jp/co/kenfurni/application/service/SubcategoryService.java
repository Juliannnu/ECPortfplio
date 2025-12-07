/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<SubcategoryService>>
 * 概要　　　　　　：カテゴリ情報を取得・変換する専用のサービス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.application.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.domain.entity.SubcategoryEntity;
import jp.co.kenfurni.domain.repository.SubcategoryRepository;
import jp.co.kenfurni.presentation.form.TopForm;

/**
 * @author <<作成者　瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Service
public class SubcategoryService {
	
    private SubcategoryRepository subcategoryRepository;
	private ModelMapper modelMapper;

	/**
	 * SubcategoryServiceのコンストラクタ。<br>
	 * 
	 * サブカテゴリ情報の取得を行うリポジトリと、エンティティ⇔DTOの変換を担当するModelMapperを注入する。<br>
	 * これにより、サービスクラス内でデータ取得と変換処理を簡潔かつ分離して記述できる。
	 *
	 * @param subcategoryRepository サブカテゴリ情報を取得するリポジトリ
	 * @param modelMapper DTOとエンティティ間のマッピングを行うModelMapper
	 */
	public SubcategoryService(SubcategoryRepository subcategoryRepository, ModelMapper modelMapper) {
        this.subcategoryRepository = subcategoryRepository;
        this.modelMapper = modelMapper;
    }
	
	/**
	 * 指定されたカテゴリIDに対応するサブカテゴリ情報の一覧を取得するメソッド。<br>
	 *
	 * データベースから categoryId にひもづくサブカテゴリ情報を取得し、<br>
	 * DTO（TopForm）のリストに変換して返却する。<br>
	 * `subcategoryRepository.getSubcategoryList()` を使用してデータ取得を行い、<br>
	 * `convert()` メソッドで表示用DTOに変換する。
	 *
	 * @param categoryId 大分類カテゴリID（取得対象のサブカテゴリに紐づくID）
	 * @return 変換されたサブカテゴリリスト（List<TopForm>）
	 * @throws Exception データ取得または変換処理中にエラーが発生した場合
	 */
	public List<TopForm> getSubcategory(String categoryId) throws Exception {

		List<SubcategoryEntity> entityList = null;
		List<TopForm> formList = null;

		entityList = subcategoryRepository.getSubcategoryList(categoryId);
		formList = convert(entityList);

		return formList;
	}

	/**
	 * サブカテゴリ情報（SubcategoryEntity）のリストを、表示用DTO（TopForm）のリストへ変換するメソッド。<br>
	 *
	 * ModelMapper を使用して SubcategoryEntity オブジェクトを TopForm にマッピングし、<br>
	 * DTOリストとして返すことで、ビュー層で扱いやすい形に整形する。
	 *
	 * @param entityList 変換対象の SubcategoryEntity のリスト
	 * @return TopForm に変換された DTO リスト
	 */
	private List<TopForm> convert(List<SubcategoryEntity> entityList) {

		List<TopForm> formList = new ArrayList<TopForm>();

		for (SubcategoryEntity entity : entityList) {
			TopForm form = modelMapper.map(entity, TopForm.class);
			formList.add(form);
		}

		return formList;
	}
}
