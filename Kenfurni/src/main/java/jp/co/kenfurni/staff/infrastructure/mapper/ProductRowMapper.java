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

package jp.co.kenfurni.staff.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.ProductEntity;

public class ProductRowMapper implements RowMapper<ProductEntity>{
	/**
	 * ResultSetから情報を抽出し、Entityにマッピングするメソッド。
	 * 
	 * `RowMapper<ProductEntity>` を実装し、データベースの `m_product` テーブルから取得した
	 * `ResultSet` を `ProductEntity` に変換する。
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理している行の番号（通常は無視される）
	 * @return `ProductEntity` のインスタンス（抽出したカテゴリ情報を格納）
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
