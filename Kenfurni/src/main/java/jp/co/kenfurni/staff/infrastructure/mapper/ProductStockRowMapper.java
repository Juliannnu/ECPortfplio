/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<ProductStockRowMapper>>
 * 概要　　　　　　：テーブルの情報をエンティティにマッピングするクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.staff.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.ProductStockEntity;

public class ProductStockRowMapper implements RowMapper<ProductStockEntity> {
	
	/**
	 * ResultSetからカテゴリ情報を抽出し、ProductStockEntityにマッピングするメソッド。
	 * 
	 * `RowMapper<ProductStockEntity>` を実装し、データベースの `m_product_stock` テーブルから取得した
	 * `ResultSet` を `ProductStockEntity` に変換する。
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理している行の番号
	 * @return `ProductStockEntity` のインスタンス
	 * @throws SQLException SQL処理中にエラーが発生した場合
	 */
	
	@Override
	public ProductStockEntity mapRow(ResultSet rs, int rowNum) throws SQLException{
	
		ProductStockEntity productStockEntity = new ProductStockEntity();
		
		productStockEntity.setProductId(rs.getString("product_id"));
		productStockEntity.setProductStock(rs.getInt("product_stock"));
		
		return productStockEntity;
	
	}

}
