package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.domain.entity.CategoryEntity;

@SpringBootTest
class CategoryRepositoryTest {

	@BeforeEach
	void setUp() throws Exception {
	}

	@Autowired
	CategoryRepository categoryRepository;

	@Test
	void testGetCategoryAllList() {
		try {
			//SELECT * FROM m_category ORDER BY category_id;
			List<CategoryEntity> result = categoryRepository.getCategoryAllList();	
			
			assertNotNull(result);
	        assertEquals(6, result.size());
	        assertEquals("椅子・チェア", result.get(3).getCategoryName());
	        
	        System.out.println("---resultの中身---");
	        for(CategoryEntity r : result) {
	        	System.out.println("categoryId: " + r.getCategoryId());
	            System.out.println("categoryName: " + r.getCategoryName());
	            System.out.println("validFlag: " + r.getValidFlag());
	            System.out.println("----------");

	        }

			
		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
	}

}
