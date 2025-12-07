package jp.co.kenfurni.staff.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import jp.co.kenfurni.staff.domain.entity.CategoryEntity;
@SpringBootTest
class StaffProductCategoryRepositoryTest extends StaffProductCategoryRepository {
	
	@Autowired
	public StaffProductCategoryRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}

    /**
     * 正常系テスト：カテゴリ一覧取得
     * カテゴリ一覧を取得できること
     * 件数5件
     */
	@Test
	void testGetCategoryAllList_1() throws Exception {
		List<CategoryEntity> EntityList = getCategoryAllList();
		assertEquals(5, EntityList.size());
	}

}
