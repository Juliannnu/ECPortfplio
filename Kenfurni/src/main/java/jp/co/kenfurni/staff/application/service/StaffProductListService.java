/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductListService																			
 * 概要　　　　　　：管理者画面の商品詳細情報の取得・更新																		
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

import jp.co.kenfurni.staff.domain.entity.ProductEntity;
import jp.co.kenfurni.staff.domain.repository.StaffProductListRepository;
import jp.co.kenfurni.staff.presentation.form.ProductForm;

/**
 * 管理画面における商品一覧情報の取得を担うサービスクラス。
 * 
 * <p>全商品一覧、カテゴリー/サブカテゴリーでの検索、エンティティからフォームへの変換処理を提供。</p>
 */
@Service
public class StaffProductListService {
	
	private StaffProductListRepository staffProductListRepository;
	private ModelMapper modelMapper;
	

	/**
	 * コンストラクタ
	 * 
	 * @param staffProductListRepository 商品一覧取得用のリポジトリ
	 * @param modelMapper エンティティとフォームのマッピングに使用される ModelMapper
	 */
	public StaffProductListService(StaffProductListRepository staffProductListRepository, ModelMapper modelMapper) {
		super();
		this.staffProductListRepository = staffProductListRepository;
		this.modelMapper = modelMapper;
	}
	
	

	/**
	 * カテゴリおよびサブカテゴリを指定して商品を検索するメソッド。
	 * 
	 * @param form カテゴリIDとサブカテゴリIDを含む {@code ProductForm}
	 * @return 条件に一致する商品リスト（ProductFormのリスト）
	 * @throws Exception 検索処理中に発生した例外
	 */
	public List<ProductForm> getAllProduct()throws Exception {
		
		List<ProductEntity> entityList = null;
		List<ProductForm> formList = null;
		
		entityList = staffProductListRepository.getAllProduct();
		
		formList = convert(entityList);
		
		return formList;
		
	}
	
	/**
	 * {@code ProductEntity} のリストを {@code ProductForm} のリストに変換するメソッド。
	 * 
	 * <p>{@code ModelMapper} を利用して、Entity→DTO（フォーム）へ変換します。</p>
	 * 
	 * @param entityList 変換対象のエンティティリスト
	 * @return 変換されたフォームリスト
	 */
	public List<ProductForm> getProductSearchByCategory(ProductForm form) throws Exception {

		List<ProductEntity> entityList = null;
		List<ProductForm> formList = null;
		
		String categoryId = form.getCategoryId();
		String subcategoryId = form.getSubcategoryId();
		
		if(categoryId != null && subcategoryId != null) {
				entityList = staffProductListRepository.getProductListBySubcategoryId(categoryId, subcategoryId);
		}
			
		formList = convert(entityList);

		return formList;
	}
	
	/**
	 * {@code ProductEntity} のリストを {@code ProductForm} のリストに変換するメソッド。
	 * 
	 * <p>{@code ModelMapper} を利用して、Entity→DTO（フォーム）へ変換します。</p>
	 * 
	 * @param entityList 変換対象のエンティティリスト
	 * @return 変換されたフォームリスト
	 */
	private List<ProductForm> convert(List<ProductEntity> entityList) {

		List<ProductForm> formList = new ArrayList<ProductForm>();

		for (ProductEntity entity : entityList) {
			ProductForm form = modelMapper.map(entity, ProductForm.class);
			formList.add(form);
		}

		return formList;
	}

}
