/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffSubcategoryService>>
 * 概要　　　　　　：サブカテゴリ情報の取得および登録を担当するサービスクラス。
 * 　　　　　　　　taffSubcategoryRepositoryを介してデータベースからサブカテゴリのエンティティを取得し、
 * 　　　　　　　　ModelMapperを利用してエンティティとプレゼンテーション層のDTO（CategoryForm）間の変換を行う。
 * 
 * 　　　　　　　　主な機能は以下の通り。
 * 　　　　　　　　- サブカテゴリ一覧の取得
 * 　　　　　　　　- サブカテゴリIDや名称によるサブカテゴリ情報の検索
 * 　　　　　　　　- サブカテゴリの新規登録
 * 　　　　　　　　- エンティティとDTO間の変換処理
 * 
 * 　　　　　　　　これにより、コントローラーや他のサービス層から呼び出しやすく、業務ロジックの分離と保守性の向上を実現している。
 *  　　　　　　　　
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

import jp.co.kenfurni.staff.domain.entity.SubcategoryEntity;
import jp.co.kenfurni.staff.domain.repository.StaffSubcategoryRepository;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;


/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Service
public class StaffSubcategoryService {
	
    private StaffSubcategoryRepository staffSubcategoryRepository;
	private ModelMapper modelMapper;

	/**
	 * StaffSubcategoryServiceのコンストラクタ。<br>
	 * StaffSubcategoryRepositoryおよびModelMapperを注入し、サービスの初期化を行う。<br>
	 * 
	 * @param staffSubcategoryRepository サブカテゴリ情報の取得・操作を行うリポジトリ
	 * @param modelMapper DTOとエンティティ間の変換を行うModelMapper
	 */
	public StaffSubcategoryService(StaffSubcategoryRepository staffSubcategoryRepository, ModelMapper modelMapper) {
        this.staffSubcategoryRepository = staffSubcategoryRepository;
        this.modelMapper = modelMapper;
    }
	
	/**
	 * 指定されたカテゴリIDに紐づくサブカテゴリの一覧を取得する。<br>
	 * 取得したエンティティリストをDTOリストに変換して返す。<br>
	 * 
	 * @param categoryId 大分類カテゴリID
	 * @return サブカテゴリ情報のDTOリスト
	 * @throws Exception データ取得または変換時に例外が発生した場合
	 */
	public List<CategoryForm> getSubcategory(String categoryId) throws Exception {

		List<SubcategoryEntity> entityList = null;
		List<CategoryForm> formList = null;

		entityList = staffSubcategoryRepository.getSubcategoryList(categoryId);
		formList = convert(entityList);

		return formList;
	}
	
	/**
	 * 指定されたサブカテゴリ名をキーにサブカテゴリ情報を検索し、DTOに変換して返す。<br>
	 * 
	 * @param subcategoryName 検索するサブカテゴリ名
	 * @return 該当するサブカテゴリ情報のDTO
	 * @throws Exception データ取得または変換時に例外が発生した場合
	 */
	public CategoryForm getSubcategoryBySubcategoryName(String subcategoryName) throws Exception {

		SubcategoryEntity entityList = null;
		CategoryForm formList = null;

		entityList = staffSubcategoryRepository.searchBySubcategoryName(subcategoryName);
		formList = convert(entityList);

		return formList;
	}
	
	/**
	 * 指定されたカテゴリIDおよびサブカテゴリIDをキーにサブカテゴリ情報を検索し、DTOに変換して返す。<br>
	 * 
	 * @param categoryId 大分類カテゴリID
	 * @param subcategoryId 中分類カテゴリID
	 * @return 該当するサブカテゴリ情報のDTO
	 * @throws Exception データ取得または変換時に例外が発生した場合
	 */
	public CategoryForm getSubcategoryBySubcategoryId(String categoryId, String subcategoryId) throws Exception {

		SubcategoryEntity entityList = null;
		CategoryForm formList = null;

		entityList = staffSubcategoryRepository.searchBySubcategoryId(categoryId, subcategoryId);
		formList = convert(entityList);

		return formList;
	}
	
	/**
	 * サブカテゴリ名を部分一致で検索し、該当する複数のサブカテゴリ情報をDTOリストで返す。<br>
	 * 
	 * @param subcategoryName 検索キーワードとなるサブカテゴリ名の一部または全体
	 * @return 該当するサブカテゴリ情報のDTOリスト
	 * @throws Exception データ取得または変換時に例外が発生した場合
	 */
	public List<CategoryForm> getSubcategoryListSearchBySubcategoryName(String subcategoryName) throws Exception {

		List<SubcategoryEntity> entityList = null;
		List<CategoryForm> formList = null;

		entityList = staffSubcategoryRepository.searchSubcategoryListBySubcategoryName(subcategoryName);
		formList = convert(entityList);
		
		System.out.println(formList.size());

		return formList;
	}
	
	
	/**
	 * 新規サブカテゴリ情報を登録し、登録結果のメッセージを返す。<br>
	 * サブカテゴリIDは既存の最大IDから1を足した値が自動で割り当てられる。<br>
	 * 
	 * @param categoryForm 登録対象のサブカテゴリ情報を保持するDTO
	 * @return 登録成功時は「カテゴリー情報を登録しました。」、失敗時は「登録に失敗しました。」
	 * @throws Exception 登録処理中に例外が発生した場合
	 */
	public String registSubcategory(CategoryForm categoryForm) throws Exception {
		
		CategoryForm tmpSubCategoryList = convert(staffSubcategoryRepository.serchMaxSubcategoryId(categoryForm.getCategoryId()));
		String maxSubcategoryId = tmpSubCategoryList.getSubcategoryId();
		maxSubcategoryId = String.valueOf(Integer.parseInt(maxSubcategoryId) + 1);
		
		int successRowNum = staffSubcategoryRepository.insertSubcategory(categoryForm.getCategoryId(), maxSubcategoryId, categoryForm.getSubcategoryName());
		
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
	 * SubcategoryEntityのリストをCategoryFormのリストへ変換する。<br>
	 * ModelMapperを用いて変換を行い、IDは2桁形式に変換してセットする。<br>
	 * 
	 * @param entityList 変換対象のSubcategoryEntityリスト
	 * @return 変換後のCategoryFormリスト
	 */
	private List<CategoryForm> convert(List<SubcategoryEntity> entityList) {

		List<CategoryForm> formList = new ArrayList<CategoryForm>();

		for (SubcategoryEntity entity : entityList) {
			CategoryForm form = modelMapper.map(entity, CategoryForm.class);
			form.setCategoryId(convertToTwoDigitId(form.getCategoryId()));
			form.setSubcategoryId(convertToTwoDigitId(form.getSubcategoryId()));
			formList.add(form);
		}

		return formList;
	}
	
	/**
	 * SubcategoryEntityをCategoryFormに変換する。<br>
	 * ModelMapperを用いて変換を行い、IDは2桁形式に変換してセットする。<br>
	 * 
	 * @param entity 変換対象のSubcategoryEntity
	 * @return 変換後のCategoryForm
	 */
	private CategoryForm convert(SubcategoryEntity entityList) {
		
		CategoryForm form = modelMapper.map(entityList, CategoryForm.class);
		form.setCategoryId(convertToTwoDigitId(form.getCategoryId()));
		form.setSubcategoryId(convertToTwoDigitId(form.getSubcategoryId()));
		return form;
	}
	
	/**
	 * ID文字列から末尾2桁を抽出して返す。<br>
	 * 例: "20230609XX" -> "XX" の形式で取り出す想定。<br>
	 * 
	 * @param id 元のID文字列
	 * @return 末尾2桁のID文字列
	 */
	public String convertToTwoDigitId(String id) {
		id = id.substring(8,10);
		return id;
	}

}
