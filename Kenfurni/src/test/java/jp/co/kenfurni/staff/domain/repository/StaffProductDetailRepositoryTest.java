package jp.co.kenfurni.staff.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
@SpringBootTest
class StaffProductDetailRepositoryTest extends StaffProductDetailRepository {
	@Autowired
	public StaffProductDetailRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testGetProductDetail_1() {
		fail("まだ実装されていません");
	}

	@Test
	void testProductUpdate_2() {
		fail("まだ実装されていません");
	}

}
