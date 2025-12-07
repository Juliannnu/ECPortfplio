/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductRegistService																			
 * 概要　　　　　　：管理者の商品登録																	
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/25 作成者　									
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.application.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.entity.ProductEntity;
import jp.co.kenfurni.staff.domain.repository.StaffProductRegistRepository;
import jp.co.kenfurni.staff.presentation.form.ProductForm;

/**
 * 商品登録機能を提供するサービスクラス。
 * 
 * <p>スタッフ管理画面での商品登録処理を担当し、フォームデータをエンティティに変換して
 * リポジトリ層を介してデータベースに保存します。</p>
 */
@Service
public class StaffProductRegistService {
	
	/** 商品登録リポジトリ */
	private StaffProductRegistRepository staffProductRegistRepository;
	
	/** ModelMapper：DTOとエンティティ間のマッピング用 */
	private ModelMapper modelMapper;
	
	/**
	 * コンストラクタ
	 * 
	 * @param staffProductRegistRepository 商品登録リポジトリ
	 * @param modelMapper モデルマッピングライブラリ（ModelMapper）
	 */
	public StaffProductRegistService(StaffProductRegistRepository staffProductRegistRepository,
			ModelMapper modelMapper) {
		super();
		this.staffProductRegistRepository = staffProductRegistRepository;
		this.modelMapper = modelMapper;
	}
	
	/**
	 * 商品を新規登録するメソッド。
	 * 
	 * <p>フォームデータをエンティティに変換後、リポジトリを使ってDBへ保存します。</p>
	 * 
	 * @param productForm 入力された商品情報（フォーム）
	 * @return 登録件数（通常は1、失敗時は0）
	 */
	public int productRegist(ProductForm productForm) {
		ProductEntity productEntity = null;
		productEntity = convert(productForm);
		int resultRow = staffProductRegistRepository.productRegist(productEntity);
		return resultRow;
	}
	
	/**
	 * {@code ProductForm} を {@code ProductEntity} に変換するプライベートメソッド。
	 * 
	 * <p>ModelMapperを使用してフィールド間のマッピングを自動的に行う。</p>
	 * 
	 * @param productForm フォームデータ
	 * @return 変換されたエンティティ
	 */
	private ProductEntity convert(ProductForm productForm) {
		ProductEntity productEntity = modelMapper.map(productForm, ProductEntity.class);
		return productEntity;
	}

}
