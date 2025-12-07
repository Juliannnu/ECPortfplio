/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductDetailService																			
 * 概要　　　　　　：管理者画面の商品詳細情報の取得・更新																		
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/25 作成者　									
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.application.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.entity.ProductEntity;
import jp.co.kenfurni.staff.domain.repository.StaffProductDetailRepository;
import jp.co.kenfurni.staff.presentation.form.ProductForm;

/**
 * 管理者画面の商品詳細に関するサービスクラス。
 * 
 * <p>商品情報の取得・更新、状態フラグの変換などを担当します。</p>
 * 
 * @author 
 */
@Service
public class StaffProductDetailService {
	
	private StaffProductDetailRepository staffProductDetailRepository;
	private ModelMapper modelMapper;
	
	/**
	 * コンストラクタ
	 * 
	 * @param staffProductDetailRepository 商品情報取得・更新用のリポジトリ
	 * @param modelMapper ModelMapperインスタンス（Entity→Form変換用）
	 */
	public StaffProductDetailService(StaffProductDetailRepository staffProductDetailRepository,
			ModelMapper modelMapper) {
		this.staffProductDetailRepository = staffProductDetailRepository;
		this.modelMapper = modelMapper;
	}

	/**
	 * 有効フラグの値（文字列）をラベル（有効／無効）に変換するメソッド。
	 * 
	 * @param validFlag 有効フラグ（"0" = 有効, "9" = 無効）
	 * @return "有効", "無効", または無効な値に対しては "error"
	 * @throws Exception フラグ処理時の例外（※現状では発生しない想定）
	 */
	public int productUpdate(ProductForm form) throws Exception{
		int resultRow = 0;
		
		//停止年月日が未設定の場合、nullを設定する
		if(form.getProductSaleStopday().isEmpty()) {
			form.setProductSaleStopday(null);
		}	
		resultRow = staffProductDetailRepository.productUpdate(form);
		return resultRow;	
	}
	
	public String comparePrices(ProductForm form) {
		//金額比較用の変数
		String priceStr = form.getProductPrice();
		String discountStr = form.getProductDiscountPrice();
		Integer checkPrice = Integer.parseInt(priceStr);
		Integer checkDiscountPrice = Integer.parseInt(discountStr);
		
		//通常価格と割引金額を比較
		if (checkPrice < checkDiscountPrice) {

			//8：通常価格＜割引価格
			return "8";
		}
		//0：通常価格＞割引価格
		return "0";
	}
	
	/**
	 * 指定された商品IDに対応する商品情報を取得するメソッド。
	 * 
	 * @param productId 商品ID
	 * @return 商品情報を格納した {@code ProductForm} オブジェクト
	 * @throws Exception 取得処理中に発生した例外
	 */
	public ProductForm getProductDetail(String productId) throws Exception{
		
		ProductEntity productEntity = null;
		ProductForm productForm = null;
		
		if(!productId.isEmpty()) {
			productEntity = staffProductDetailRepository.getProductDetail(productId);
		}
			
		productForm = convert(productEntity);
				
		return productForm;
	}
	
	/**
	 * {@code ProductEntity} を {@code ProductForm} に変換するプライベートメソッド。
	 * 
	 * <p>ModelMapper を使用してフィールドをマッピングします。</p>
	 * 
	 * @param productEntity 変換対象のエンティティ
	 * @return 変換されたフォームオブジェクト
	 */
	private ProductForm convert(ProductEntity productEntity){
		
		ProductForm productForm = modelMapper.map(productEntity, ProductForm.class);
		
		return productForm;
	}

}
