/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<ProductSendRowMapper>>
 * 概要　　　　　　：テーブルの情報をエンティティにマッピングするクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　瀬浪　ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.staff.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.ProductSendEntity;

public class ProductSendRowMapper implements RowMapper<ProductSendEntity> {
	
	@Override
	
	/**
	 * ResultSetからカテゴリ情報を抽出し、ProductSendEntityにマッピングするメソッド。
	 * 
	 * `RowMapper<ProductSendEntity>` を実装し、データベースの `t_product_send` テーブルから取得した
	 * `ResultSet` を `ProductSendEntity` に変換する。
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理している行の番号
	 * @return `ProductSendEntity` のインスタンス
	 * @throws SQLException SQL処理中にエラーが発生した場合
	 */
	
	public ProductSendEntity mapRow(ResultSet rs,int rowNum)throws SQLException{
		
		ProductSendEntity productSendEntity = new ProductSendEntity();
		
		productSendEntity.setPurchaseId(rs.getInt("purchase_id"));
		productSendEntity.setPurchaseIdNumber(rs.getInt("purchase_id_number"));
		productSendEntity.setMemberId(rs.getInt("member_id")); 
		productSendEntity.setPurchaseDay(rs.getDate("purchase_day"));
		productSendEntity.setProductId(rs.getString("product_id"));
		productSendEntity.setPurchaseProductQuantity(rs.getInt("purchase_product_quantity"));
		productSendEntity.setMemberPayment(rs.getInt("member_payment"));
		productSendEntity.setDesignation(rs.getInt("designation"));
		productSendEntity.setSendScheduleDay(rs.getDate("send_schedule_day"));
		productSendEntity.setSentDay(rs.getDate("sent_day"));
		
		return productSendEntity;
	}
}
