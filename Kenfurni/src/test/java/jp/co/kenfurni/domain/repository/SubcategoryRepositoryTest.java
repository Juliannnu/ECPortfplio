package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.domain.entity.SubcategoryEntity;

@SpringBootTest
class SubcategoryRepositoryTest {
	@Autowired
	SubcategoryRepository subcategoryRepository;
	
	@BeforeEach
	void setUp() throws Exception {
	}

	@Test
	void testGetSubcategoryList() {
		try {
			//SELECT * FROM m_subcategory WHERE category_id = 04 ORDER BY subcategory_id;
			List<SubcategoryEntity> result = subcategoryRepository.getSubcategoryList("04");
			
			assertNotNull(result);
	        assertEquals(4, result.size());
	        assertEquals("座椅子", result.get(1).getSubcategoryName());
	        assertEquals("キャンピングチェア", result.get(3).getSubcategoryName());
	        
	        System.out.println("---resultの中身---");
	        for (SubcategoryEntity entity : result) {
	            System.out.println("categoryId: " + entity.getCategoryId());
	            System.out.println("subcategoryId: " + entity.getSubcategoryId());
	            System.out.println("subcategoryName: " + entity.getSubcategoryName());
	            System.out.println("validFlag: " + entity.getValidFlag());
	            System.out.println("---------------");
	        }

	        
		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
	}

}
