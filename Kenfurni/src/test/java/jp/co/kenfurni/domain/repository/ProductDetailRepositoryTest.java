package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import jp.co.kenfurni.domain.entity.CategoryEntity;
import jp.co.kenfurni.domain.entity.SubcategoryEntity;

@SpringBootTest
class ProductDetailRepositoryTest extends ProductDetailRepository {
	
	
	@Autowired
	public ProductDetailRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testGetCategoryList_1() throws Exception {
		List<CategoryEntity> categoryEntityList = getCategoryList();
		// Assert：件数チェック 
	      assertEquals(5, categoryEntityList.size()); 
	   
	}

	@Test
	void testGetSubcategoryList_2() throws Exception {
		List<SubcategoryEntity> subcategoryEntityList = getSubcategoryList();
		// Assert：件数チェック 
	      assertEquals(17, subcategoryEntityList.size()); 
	}

}
