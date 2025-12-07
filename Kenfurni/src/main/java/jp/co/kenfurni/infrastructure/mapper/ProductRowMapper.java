/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<ProductRowMapper>>
 * 概要　　　　　　：テーブルの情報をエンティティにマッピングするクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.domain.entity.ProductEntity;


/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
public class ProductRowMapper implements RowMapper<ProductEntity>{
	/**
	 * {@link ResultSet} から情報を抽出し、{@link ProductEntity} にマッピングするメソッド。
	 * 
	 * <p>このメソッドは {@code RowMapper<ProductEntity>} インターフェースの実装であり、
	 * データベースの {@code m_product} テーブルから取得した {@code ResultSet} の各行を
	 * {@code ProductEntity} に変換します。</p>
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理対象の行番号（通常は使用しません）
	 * @return 抽出した商品情報を格納した {@link ProductEntity} のインスタンス
	 * @throws SQLException SQL処理中にエラーが発生した場合
	 */
	@Override
	public ProductEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
		ProductEntity productEntity = new ProductEntity();
		
		productEntity.setProductId(rs.getString("product_id"));
		productEntity.setProductName(rs.getString("product_name"));
		productEntity.setCategoryId(rs.getString("category_id"));
		productEntity.setSubcategoryId(rs.getString("subcategory_id"));
		productEntity.setProductPrice(rs.getInt("product_price"));
		productEntity.setProductDiscountPrice(rs.getInt("product_discount_price"));
		productEntity.setProductImage(rs.getString("product_image"));
		productEntity.setProductSize(rs.getString("product_size"));
		productEntity.setProductColor(rs.getString("product_color"));
		productEntity.setProductMaterial(rs.getString("product_material"));
		productEntity.setProductWeight(rs.getString("product_weight"));
		productEntity.setProductPackingsize(rs.getString("product_packingsize"));
		productEntity.setProductManufacture(rs.getString("product_manufacture"));
		productEntity.setProductSaleStartday(rs.getDate("product_sale_startday"));
		productEntity.setProductSaleStopday(rs.getDate("product_sale_stopday"));
		productEntity.setComment(rs.getString("comment"));	
		productEntity.setValidFlag(rs.getInt("valid_flag"));
		
		return productEntity;
	}

}
