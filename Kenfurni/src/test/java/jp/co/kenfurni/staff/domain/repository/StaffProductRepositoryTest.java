package jp.co.kenfurni.staff.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
@SpringBootTest
class StaffProductRepositoryTest extends StaffProductRepository {
	@Autowired
	public StaffProductRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testGetProductListByCategoryId_1() {
		fail("まだ実装されていません");
	}

	@Test
	void testGetProductListBySubcategoryId_2() {
		fail("まだ実装されていません");
	}

	@Test
	void testGetProductListByPuroductName_3() {
		fail("まだ実装されていません");
	}

	@Test
	void testGetReleaseProductList_4() {
		fail("まだ実装されていません");
	}

	@Test
	void testGetProductDetail_5() {
		fail("まだ実装されていません");
	}

	@Test
	void testGetAllProduct_6() {
		fail("まだ実装されていません");
	}

}
