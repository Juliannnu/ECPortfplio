/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：ProductDetailSubcategoryService
 * 概要　　　　　　：サブカテゴリのを取得・変換するサービス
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

import jp.co.kenfurni.domain.entity.SubcategoryEntity;
import jp.co.kenfurni.domain.repository.ProductDetailRepository;
import jp.co.kenfurni.presentation.form.SubcategoryForm;


/**
 * 商品詳細に関連するサブカテゴリ情報を取得・変換するサービスクラス。
 * 
 * <p>
 * データベースからサブカテゴリ情報を取得し、画面表示用のフォーム形式へ変換する処理を行います。
 * </p>
 * 
 * @author <<作成者(PCアカウント名)>>
 * @version 1.0.0
 */
@Service
public class ProductDetailSubcategoryService {
	
	/** 商品詳細に関するデータ取得を行うリポジトリ */
	private ProductDetailRepository productDetailRepository;
	
	/** EntityとFormのマッピングを行うModelMapper */
	private ModelMapper modelMapper;
	
	/**
	 * コンストラクタ。
	 * 
	 * @param productDetailRepository 商品詳細リポジトリ
	 * @param modelMapper             エンティティとフォームの変換を行うModelMapper
	 */
	public ProductDetailSubcategoryService(ProductDetailRepository productDetailRepository, ModelMapper modelMapper) {
		super();
		this.productDetailRepository = productDetailRepository;
		this.modelMapper = modelMapper;
	}
	
	/**
	 * サブカテゴリ情報の一覧を取得する。
	 * 
	 * @return サブカテゴリ情報を格納したフォームリスト
	 * @throws Exception サブカテゴリ情報の取得または変換時に例外が発生した場合
	 */
	public List<SubcategoryForm> getSubcategoryList() throws Exception{
		
		List<SubcategoryEntity> entityList = null;
		List<SubcategoryForm> formList = null;
		
		entityList = productDetailRepository.getSubcategoryList();
		formList = convert(entityList);
		
		return formList;
		
	}
	
	/**
	 * サブカテゴリエンティティのリストをサブカテゴリフォームのリストに変換する。
	 * 
	 * @param entityList サブカテゴリエンティティのリスト
	 * @return 変換後のサブカテゴリフォームリスト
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
