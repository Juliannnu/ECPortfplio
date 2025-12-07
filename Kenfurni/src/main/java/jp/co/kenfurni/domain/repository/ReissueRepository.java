package jp.co.kenfurni.domain.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.infrastructure.mapper.MemberRowMapper;

@Repository
public class ReissueRepository {

	private final RowMapper<MemberEntity> memberMapper = new MemberRowMapper();
	private final JdbcTemplate jdbcTemplate;

	public ReissueRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	/**
	 * パスワードの変更
	 */
	public MemberEntity findByLoginIdAndPhone(String loginId, String phone) {
		StringBuilder selectsb = new StringBuilder();
		selectsb.append("SELECT");
		selectsb.append(" *");
		selectsb.append(" FROM");
		selectsb.append(" t_member");
		selectsb.append(" WHERE");
		selectsb.append(" (");
		selectsb.append(" member_id = ?");
		selectsb.append(" OR");
		selectsb.append(" member_mail = ?");
		selectsb.append(" )");
		selectsb.append(" AND");
		selectsb.append(" member_phone = ?");
		selectsb.append(" AND");
		selectsb.append(" (");
		selectsb.append(" valid_flag = 0");
		selectsb.append(" OR");
		selectsb.append(" valid_flag IS NULL");
		selectsb.append(" )");

		String selectSql = selectsb.toString();
	    List<MemberEntity> result = jdbcTemplate.query(selectSql, memberMapper, loginId, loginId, phone);
	    return result.isEmpty() ? null : result.get(0);
	}

	public MemberEntity reissuePassword(int memberId, String memberPassword) {
		StringBuilder sb = new StringBuilder();
		sb.append("UPDATE");
		sb.append(" t_member");
		sb.append(" SET");
		sb.append(" member_password");
		sb.append(" =");
		sb.append(" ?");
		sb.append(" WHERE");
		sb.append(" member_id = ?");
		String sql = sb.toString();
		jdbcTemplate.update(sql, memberPassword,memberId);
		
		StringBuilder selectsb = new StringBuilder();
		selectsb.append("SELECT");
		selectsb.append(" *");
		selectsb.append(" FROM");
		selectsb.append(" t_member");
		selectsb.append(" WHERE");
		selectsb.append(" member_id");
		selectsb.append(" =");
		selectsb.append(" ?");
		String selectSql = selectsb.toString();
		
		return jdbcTemplate.queryForObject(selectSql, memberMapper,memberId);
	}
}
