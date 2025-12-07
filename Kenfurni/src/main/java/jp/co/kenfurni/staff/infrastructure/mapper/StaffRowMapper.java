/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffRowMapper>>
 * 概要　　　　　　：スタッフテーブルの情報をスタッフエンティティにマッピングするクラス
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

import jp.co.kenfurni.staff.domain.entity.StaffEntity;


public class StaffRowMapper implements RowMapper<StaffEntity> {
	/**
	 * @author　
	 * @version 1.0.0
	 * 
	 */
	@Override
	public StaffEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
		/**
		 * ResultSetからカテゴリ情報を抽出し、StaffEntityにマッピングするメソッド。
		 * 
		 * `RowMapper<StaffEntity>` を実装し、データベースの `m_staff` テーブルから取得した
		 * `ResultSet` を `StaffEntity` に変換する。
		 *
		 * @param rs データベースクエリの結果セット
		 * @param rowNum 処理している行の番号
		 * @return `StaffEntity` のインスタンス
		 * @throws SQLException SQL処理中にエラーが発生した場合
		 */
		StaffEntity staffEntity = new StaffEntity();
		
		staffEntity.setStaffId(rs.getString("staff_id"));
		staffEntity.setStaffName(rs.getString("staff_name"));
		staffEntity.setStaffKana(rs.getString("staff_kana"));
		staffEntity.setStaffPassword(rs.getString("staff_password"));
		staffEntity.setStaffAuthorityFlag(rs.getInt("staff_authority_flag"));
		staffEntity.setStaffRegistday(rs.getDate("staff_registday"));
		staffEntity.setStaffRetirementday(rs.getDate("staff_retirementday"));
		staffEntity.setValidFlag(rs.getInt("valid_flag"));
		
		return staffEntity;
	}

}
