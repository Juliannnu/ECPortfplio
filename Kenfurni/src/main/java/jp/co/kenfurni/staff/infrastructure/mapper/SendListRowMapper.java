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

import jp.co.kenfurni.staff.domain.entity.SendListEntity;

public class SendListRowMapper implements RowMapper<SendListEntity>{
	/**
	 * ResultSetから情報を抽出し、Entityにマッピングするメソッド。
	 * 
	 * `RowMapper<SentEntity>` を実装し、データベースの `m_product`, `t_member`, `t_member_history`テーブルから取得した
	 * `ResultSet` を `SentEntity` に変換する。
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理している行の番号（通常は無視される）
	 * @return `SentEntity` のインスタンス（抽出したカテゴリ情報を格納）
	 * @throws SQLException SQL処理中にエラーが発生した場合
	 */
	@Override
	public SendListEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
		SendListEntity sendListEntity = new SendListEntity();
		
		sendListEntity.setSendScheduleDay(rs.getDate("send_schedule_day"));
		sendListEntity.setMemberPost(rs.getString("member_post"));
		sendListEntity.setMemberAddress(rs.getString("member_address"));
		sendListEntity.setMemberPhone(rs.getString("member_phone"));
		sendListEntity.setMemberName(rs.getString("member_name"));
		sendListEntity.setPurchaseId(rs.getInt("purchase_id"));
		sendListEntity.setPurchaseDay(rs.getDate("purchase_day"));
		sendListEntity.setMemberPayment(rs.getInt("member_payment"));
		sendListEntity.setUsedPointTotalAmount(rs.getInt("used_point_total_amount"));
		sendListEntity.setProductName(rs.getString("product_name"));
		sendListEntity.setPurchaseQuantity(rs.getInt("purchase_quantity"));
		sendListEntity.setProductPurchasePrice(rs.getInt("product_purchase_price"));
		
		return sendListEntity;
	}

}
