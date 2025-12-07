package jp.co.kenfurni.staff.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
@SpringBootTest
class StaffProductRegistRepositoryTest extends StaffProductRegistRepository {
	@Autowired
	public StaffProductRegistRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testProductRegist_1() {
		fail("まだ実装されていません");
	}

}
