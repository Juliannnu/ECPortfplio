package jp.co.kenfurni.staff.domain.repository;

import org.springframework.jdbc.core.JdbcTemplate;
/*import org.springframework.jdbc.core.RowMapper;*/
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.StaffEntity;
/*import jp.co.kenfurni.staff.infrastructure.mapper.StaffRowMapper;*/

@Repository
public class StaffRegistRepository {
	private JdbcTemplate jdbcTemplate;
	/*	private RowMapper<StaffEntity> staffMapper = new StaffRowMapper();*/
	
	public StaffRegistRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public int regist(StaffEntity staffEntity) {
		
	StringBuilder sb = new StringBuilder();
	sb.append("INSERT INTO m_staff");
	sb.append("(staff_id, staff_name, staff_kana,");
	sb.append(" staff_password, staff_authority_flag,");
	sb.append(" staff_registday, staff_retirementday, valid_flag)");
	sb.append("VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
	String sql = sb.toString();
	
	Object[] paramaters = {staffEntity.getStaffId(),
			staffEntity.getStaffName(),staffEntity.getStaffKana(),
			staffEntity.getStaffPassword(),staffEntity.getStaffAuthorityFlag(),
			staffEntity.getStaffRegistday(),null,0};
	
	int numberOfRow = 0;
	numberOfRow = jdbcTemplate.update(sql,paramaters);
	return numberOfRow;
	}
}
