/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：ProductDetailService
 * 概要　　　　　　：商品の詳細情報を取得・変換するサービス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/13 作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.application.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.domain.entity.ProductEntity;
import jp.co.kenfurni.domain.repository.ProductRepository;
import jp.co.kenfurni.presentation.form.ProductForm;

/**
 * 商品詳細情報を取得するサービスクラス。
 * 
 * <p>
 * 指定された商品IDに基づいて、商品詳細情報をデータベースから取得し、表示用のフォームに変換する機能を提供します。
 * </p>
 * 
 * @author <<作成者(PCアカウント名)>>
 * @version 1.0.0
 */
@Service
public class ProductDetailService {
	
	/** 商品情報を取得するリポジトリ */
	private ProductRepository productRepository;
	
	/** EntityとFormの変換を行うModelMapper */
	private ModelMapper modelMapper;
	

    /**
     * コンストラクタ。
     * 
     * @param productRepository 商品情報を取得するリポジトリ
     * @param modelMapper       エンティティとフォームのマッピングを行うModelMapper
     */
	public ProductDetailService(ProductRepository productRepository, ModelMapper modelMapper) {
		super();
		this.productRepository = productRepository;
		this.modelMapper = modelMapper;
	}
	
    /**
     * 商品詳細情報を取得する。
     * 
     * @param productForm リクエストされた商品情報（主に商品IDを保持）
     * @return 商品詳細情報を含むProductForm
     * @throws Exception 商品情報取得処理中に例外が発生した場合
     */
	public ProductForm getProductDetail(ProductForm productForm) throws Exception{
		
		ProductEntity productEntity = null;
		
		String productId = productForm.getProductId();
		
		if(!productId.isEmpty()) {
			productEntity = productRepository.getProductDetail(productId);
		}
			
		productForm = convert(productEntity);
				
		return productForm;
	}
	
    /**
     * 商品エンティティをフォームに変換する。
     * 
     * @param productEntity 商品エンティティ
     * @return ProductForm 変換後の商品フォーム
     */
	private ProductForm convert(ProductEntity productEntity){
		
		ProductForm productForm = modelMapper.map(productEntity, ProductForm.class);
		
		return productForm;
	}
}
