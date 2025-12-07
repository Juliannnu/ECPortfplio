/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<MemberHistoryRowMapper>>
 * 概要　　　　　　：会員購入履歴テーブルの情報を会員購入履歴エンティティにマッピングするクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */
package jp.co.kenfurni.staff.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.MemberHistoryEntity;


public class MemberHistoryRowMapper implements RowMapper<MemberHistoryEntity> {
	/**
	 * @author　
	 * @version 1.0.0
	 * 
	 */
	@Override
	public MemberHistoryEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
		/**
		 * ResultSetからカテゴリ情報を抽出し、MemberHistoryEntityにマッピングするメソッド。
		 * 
		 * `RowMapper<MemberHistoryEntity>` を実装し、データベースの `t_member_history`テーブルから取得した
		 * `ResultSet` を `MemberHistoryEntity` に変換する。
		 *
		 * @param rs データベースクエリの結果セット
		 * @param rowNum 処理している行の番号
		 * @return `MemberHistoryEntity` のインスタンス
		 * @throws SQLException SQL処理中にエラーが発生した場合
		 */
		
		MemberHistoryEntity memberHistoryEntity = new MemberHistoryEntity();
		
		memberHistoryEntity.setPurchaseId(rs.getInt("purchase_id"));
		memberHistoryEntity.setMemberId(rs.getInt("menber_id"));
		memberHistoryEntity.setUsedPoint(rs.getInt("used_point"));
		memberHistoryEntity.setTotalAmount(rs.getInt("total_amount"));
		memberHistoryEntity.setUsedPointTotalAmount(rs.getInt("used_point_total_amount"));
		memberHistoryEntity.setCancelFlag(rs.getInt("cancel_flag"));
		memberHistoryEntity.setPurchaseDay(rs.getDate("purchase_day"));
		memberHistoryEntity.setSentDay(rs.getDate("sent_day"));
		memberHistoryEntity.setCancelDay(rs.getDate("cancel_day"));
		memberHistoryEntity.setValidFlag(rs.getInt("valid_flag"));
		
		return memberHistoryEntity;
	}

}
