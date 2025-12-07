/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop（スタッフ管理）
 * プログラム名　　：StaffListRepository
 * 概要　　　　　　：スタッフ情報を操作するリポジトリクラス（一覧取得、詳細取得、更新）
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.domain.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.StaffEntity;
import jp.co.kenfurni.staff.infrastructure.mapper.StaffRowMapper;
import jp.co.kenfurni.staff.presentation.form.StaffForm;

@Repository
public class StaffListRepository {

    private final JdbcTemplate jdbcTemplate;
    private RowMapper<StaffEntity> staffMapper = new StaffRowMapper();

    /**
     * コンストラクタ
     * 
     * @param jdbcTemplate JdbcTemplateインスタンス
     */
    public StaffListRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 全スタッフ情報を取得する
     *
     * @return スタッフエンティティのリスト
     */
    public List<StaffEntity> getAllStaffList() {
    	StringBuilder sb = createCommonSQL();
		sb.append(" ORDER BY staff_id ASC");
		String sql = sb.toString();
        List<StaffEntity> allList = jdbcTemplate.query(sql, staffMapper);
        return allList;
    }

    /**
     * 指定されたスタッフIDに該当するスタッフ情報を取得する
     *
     * @param staffId スタッフID
     * @return スタッフエンティティ（該当がなければ例外発生）
     */
	public StaffEntity getStaffDetail(String staffId) {
		StringBuilder sb = createCommonSQL();
		sb.append(" Where staff_id=?");
		String sql = sb.toString();
		StaffEntity staffIdSearchentity = jdbcTemplate.queryForObject(sql, staffMapper,staffId);
		return staffIdSearchentity;
	}
	
	/**
     * スタッフ情報を更新する
     *
     * @param form 更新対象のスタッフフォーム
     * @return 更新件数（通常1件）
     */
	public int updateStaff(StaffForm form) {
        String sql = """
            UPDATE m_staff
            SET staff_name = ?, 
                staff_kana = ?, 
                staff_password = ?, 
                staff_authority_flag = ?, 
                valid_flag = ?, 
                staff_registday = ?, 
                staff_retirementday = ?
            WHERE staff_id = ?
        """;

        return jdbcTemplate.update(sql,
            form.getStaffName(),
            form.getStaffKana(),
            form.getStaffPassword(),
            form.getStaffAuthorityFlag(),
            form.getValidFlag(),
            form.getStaffRegistday(),
            form.getStaffRetirementday(),
            form.getStaffId()
        );
    }
	
	/**
     * SELECT句とFROM句を含む共通SQLを作成する
     *
     * @return SQL文構築用のStringBuilder
     */
	private StringBuilder createCommonSQL() {
		StringBuilder sb = new StringBuilder();
		sb.append("Select *");
		sb.append(" From m_staff");
		return sb;
	}

	
}
