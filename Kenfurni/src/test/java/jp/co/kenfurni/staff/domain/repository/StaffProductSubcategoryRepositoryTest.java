package jp.co.kenfurni.staff.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import jp.co.kenfurni.staff.domain.entity.SubcategoryEntity;
@SpringBootTest
class StaffProductSubcategoryRepositoryTest extends StaffProductSubcategoryRepository {
	@Autowired
	public StaffProductSubcategoryRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}
    /**
     * 正常系テスト：対象のカテゴリーに登録されているサブカテゴリ一覧取得
     * サブカテゴリ一覧を取得できること
     */
	String categoryId ="1";
	
	@Test
	void testGetSubcategoryList_1() throws Exception {
		List<SubcategoryEntity> entityList = getSubcategoryList(categoryId);
		assertEquals(5, entityList.size());
	}

}
