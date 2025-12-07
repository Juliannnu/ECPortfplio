/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：ProductDetailCategoryService
 * 概要　　　　　　：カテゴリ情報を取得・変換するサービス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/13 作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.application.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.domain.entity.CategoryEntity;
import jp.co.kenfurni.domain.repository.ProductDetailRepository;
import jp.co.kenfurni.presentation.form.CategoryForm;

/**
 * 商品詳細に関連するカテゴリ情報を取得・変換するサービスクラス。
 * 
 * <p>
 * カテゴリ情報をデータベースから取得し、画面表示用のフォームクラスに変換する機能を提供します。
 * </p>
 * 
 * @author 
 * @version 1.0.0
 */
@Service
public class ProductDetailCategoryService {
	
	
	/** 商品詳細リポジトリ */
	private ProductDetailRepository productDetailRepository;
	
	/** EntityとFormのマッピングを行うModelMapper */
	private ModelMapper modelMapper;
	
	/**
	 * コンストラクタ
	 *
	 * @param productDetailRepository 商品詳細リポジトリ
	 * @param modelMapper             エンティティとフォームのマッピングを行うModelMapper
	 */
	public ProductDetailCategoryService(ProductDetailRepository productDetailRepository, ModelMapper modelMapper) {
		super();
		this.productDetailRepository = productDetailRepository;
		this.modelMapper = modelMapper;
	}


	/**
	 * カテゴリ情報の一覧を取得する。
	 *
	 * @return カテゴリフォームのリスト
	 * @throws Exception カテゴリ情報の取得または変換時に例外が発生した場合
	 */	
	public List<CategoryForm> getCategoryList() throws Exception{
		
		List<CategoryEntity> entityList = null;
		List<CategoryForm> formList = null;
		
		entityList = productDetailRepository.getCategoryList();
		formList = convert(entityList);
		
		return formList;
		
	}
	

	/**
	 * カテゴリエンティティのリストをカテゴリフォームのリストに変換する。
	 *
	 * @param entityList カテゴリエンティティのリスト
	 * @return カテゴリフォームのリスト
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
