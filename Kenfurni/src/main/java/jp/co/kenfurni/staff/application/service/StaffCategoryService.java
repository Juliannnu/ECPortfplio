/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffCategoryService>>
 * 概要　　　　　　：カテゴリ情報の取得・検索・登録を行うサービスクラス。
 * 　　　　　　　　StaffCategoryRepositoryを介してDBアクセスを行い、ModelMapperを利用して
 * 　　　　　　　　EntityとDTO間の変換を行う。
 *　　　　　　　　 主にカテゴリ一覧取得、カテゴリ名による検索、カテゴリ詳細取得および登録処理を担当する。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.application.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.entity.CategoryEntity;
import jp.co.kenfurni.staff.domain.repository.StaffCategoryRepository;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;

/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Service
public class StaffCategoryService {
	
    private StaffCategoryRepository staffCategoryRepository;
	private ModelMapper modelMapper;

	/**
	 * コンストラクタ。<br>
	 * StaffCategoryRepositoryとModelMapperを注入し、サービスクラスを初期化する。
	 * 
	 * @param staffCategoryRepository カテゴリ情報取得用リポジトリ
	 * @param modelMapper             Entity⇔DTO変換用ModelMapper
	 */
	public StaffCategoryService(StaffCategoryRepository staffCategoryRepository, ModelMapper modelMapper) {
        this.staffCategoryRepository = staffCategoryRepository;
        this.modelMapper = modelMapper;
    }
	
	/**
	 * 全カテゴリ情報の一覧を取得し、DTOリストに変換して返す。<br>
	 * DBから全カテゴリ情報を取得し、内部のconvertメソッドを使ってCategoryFormのリストへ変換する。
	 * 
	 * @return 変換済みカテゴリDTOリスト (List<CategoryForm>)
	 * @throws Exception データベースアクセスや変換処理で例外が発生した場合
	 */
	public List<CategoryForm> getCategoryList() throws Exception {

		List<CategoryEntity> entityList = null;
		List<CategoryForm> formList = null;

		entityList = staffCategoryRepository.getCategoryAllList();
		formList = convert(entityList);

		return formList;
	}
	
	/**
	 * 大分類名を指定してカテゴリ情報を検索し、該当するカテゴリリストをDTOに変換して返す。<br>
	 * 
	 * @param categoryName 検索対象のカテゴリ名
	 * @return 変換済みカテゴリDTOリスト (List<CategoryForm>)
	 * @throws Exception データベースアクセスや変換処理で例外が発生した場合
	 */
	public List<CategoryForm> getCategoryListSearchByCategoryName(String categoryName) throws Exception {

		List<CategoryEntity> entityList = null;
		List<CategoryForm> formList = null;

		entityList = staffCategoryRepository.searchByCategoryName(categoryName);
		formList = convert(entityList);

		return formList;
	}
	
	/**
	 * 指定したカテゴリIDに該当するカテゴリ詳細を取得し、DTOに変換して返す。<br>
	 * 
	 * @param categoryId 取得対象のカテゴリID
	 * @return 変換済みカテゴリDTO (CategoryForm)
	 * @throws Exception データベースアクセスや変換処理で例外が発生した場合
	 */
	public CategoryForm getCategoryDetail(String categoryId) throws Exception {
		CategoryEntity entityList = null;
		CategoryForm formList = null;

		entityList = staffCategoryRepository.getCategory(categoryId);
		formList = convert(entityList);

		return formList;
	}
	
	
	/**
	 * 指定されたカテゴリ名でカテゴリを登録し、登録結果メッセージを返す。<br>
	 * 
	 * @param categoryName 登録したいカテゴリ名
	 * @return 登録成功時は「カテゴリー情報を登録しました。」、失敗時は「登録に失敗しました。」
	 * @throws Exception DB登録処理で例外が発生した場合
	 */
	public String registCategory(String categoryName) throws Exception {

		int successRowNum = staffCategoryRepository.insertCategory(categoryName);
		
		//登録成功したかどうか
		if(successRowNum > 0) {
			//成功
			return "カテゴリー情報を登録しました。";
		} else {
			//失敗
			return "登録に失敗しました。";
		}

	}
	

	/**
	 * 複数のCategoryEntityをCategoryFormのリストに変換する。<br>
	 * ModelMapperを利用してEntityからDTOへマッピングし、カテゴリIDは2桁の部分を抽出してセットする。
	 * 
	 * @param entityList 変換対象のCategoryEntityリスト
	 * @return 変換後のCategoryFormリスト
	 */
	private List<CategoryForm> convert(List<CategoryEntity> entityList) {

		List<CategoryForm> formList = new ArrayList<CategoryForm>();

		for (CategoryEntity entity : entityList) {
			CategoryForm form = modelMapper.map(entity, CategoryForm.class);
			form.setCategoryId(convertToTwoDigitId(form.getCategoryId()));
			formList.add(form);
		}

		return formList;
	}
	
	
	/**
	 * 単一のCategoryEntityをCategoryFormに変換する。<br>
	 * ModelMapperを利用してEntityからDTOへマッピングし、カテゴリIDは2桁の部分を抽出してセットする。
	 * 
	 * @param entity 変換対象のCategoryEntity
	 * @return 変換後のCategoryForm
	 */
	private CategoryForm convert(CategoryEntity entityList) {

		CategoryForm formList = new CategoryForm();
		formList = modelMapper.map(entityList, CategoryForm.class);
		
		formList.setCategoryId(convertToTwoDigitId(formList.getCategoryId()));

		return formList;
	}
	
	/**
	 * カテゴリIDの文字列から8～9文字目の2桁の部分のみを抽出して返す。<br>
	 * 
	 * @param id 元のカテゴリID文字列
	 * @return 2桁に変換されたカテゴリID文字列
	 */
	public String convertToTwoDigitId(String id) {
		id = id.substring(8,10);
		return id;
	}
}
