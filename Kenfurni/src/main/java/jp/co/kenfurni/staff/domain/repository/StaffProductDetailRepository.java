/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductDetailRepository																			
 * 概要　　　　　　：管理者向けの商品カテゴリーの取得・変換サービス																			
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/25 作成者　									
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.domain.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.ProductEntity;
import jp.co.kenfurni.staff.infrastructure.mapper.ProductRowMapper;
import jp.co.kenfurni.staff.presentation.form.ProductForm;

/**
 * 商品詳細に関するデータアクセスを担当するリポジトリクラス。
 *
 * <p>商品の取得や更新に関するDB操作を {@link JdbcTemplate} を用いて実行する。</p>
 */
@Repository
public class StaffProductDetailRepository {
	
    /** 商品情報をDBからマッピングするためのRowMapper */
	private ProductRowMapper productRowMapper = new ProductRowMapper();
	
	/** SQL実行用のJDBCテンプレート */
	private JdbcTemplate jdbcTemplate;
	
    /**
     * StaffProductDetailRepositoryのコンストラクタ。
     *
     * @param jdbcTemplate SQL実行用の {@link JdbcTemplate}
     */
	public StaffProductDetailRepository(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}



    /**
     * 指定された商品IDに該当する商品の詳細情報を取得する。
     *
     * <p>対象テーブル：{@code m_product}<br>
     * 主キーである {@code product_id} により1件のみを取得する。</p>
     *
     * @param productId 対象となる商品ID
     * @return 取得した商品のエンティティ情報
     * @throws Exception SQL実行時にエラーが発生した場合
     */
	public ProductEntity getProductDetail(String productId) throws Exception{
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_product");
		sb.append(" WHERE");
		sb.append(" product_id = ?");
		String sql = sb.toString();
		
		ProductEntity productEntity = jdbcTemplate.queryForObject(sql, productRowMapper, productId);
		
		return productEntity;
	}
	
	
    /**
     * 商品情報を更新する。
     *
     * <p>対象テーブル：{@code m_product}<br>
     * フォームから受け取った各項目を更新対象とし、主キーの {@code product_id} により該当商品を特定する。</p>
     *
     * @param productForm 更新内容が格納された {@link ProductForm}
     * @return 更新されたレコード数（正常時は1）
     * @throws Exception SQL実行時にエラーが発生した場合
     */
	public int productUpdate(ProductForm productForm) throws Exception{
		
		StringBuilder sb = new StringBuilder();
		sb.append("UPDATE");
		sb.append(" m_product");
		sb.append(" SET");
		sb.append(" product_name = ?");
		sb.append(" ,product_price = ?");
		sb.append(" ,product_discount_price = ?");
		sb.append(" ,product_image = ?");
		sb.append(" ,product_size = ?");
		sb.append(" ,product_color = ?");
		sb.append(" ,product_material = ?");
		sb.append(" ,product_weight = ?");
		sb.append(" ,product_packingsize = ?");
		sb.append(" ,product_manufacture = ?");
		sb.append(" ,product_sale_startday = ?");
		sb.append(" ,product_sale_stopday = ?");
		sb.append(" ,comment = ?");
		sb.append(" ,valid_flag = ?");
		sb.append(" WHERE");
		sb.append(" product_id = ?");
		String sql = sb.toString();
		
		return jdbcTemplate.update(sql,
				productForm.getProductName(),
				productForm.getProductPrice(),
				productForm.getProductDiscountPrice(),
				productForm.getProductImage(),
				productForm.getProductSize(),
				productForm.getProductColor(),
				productForm.getProductMaterial(),
				productForm.getProductWeight(),
				productForm.getProductPackingsize(),
				productForm.getProductManufacture(),
				productForm.getProductSaleStartday(),
				productForm.getProductSaleStopday(),
				productForm.getComment(),
				productForm.getValidFlag(),
				productForm.getProductId()  // ← WHERE句の条件
			);

	}

}
