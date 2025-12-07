package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.domain.repository.SubcategoryRepository;
import jp.co.kenfurni.presentation.form.TopForm;

@SpringBootTest
class SubcategoryServiceTest {
	@Autowired
    private SubcategoryService subcategoryService;

    @Mock
    private SubcategoryRepository subcategoryRepository;
    
    TopForm expectedForm;
    List<TopForm> expectedFormList;



	@BeforeEach
	void setUp() throws Exception {
		expectedForm = new TopForm();
	}


	@Test
	void testGetSubcategory() {
		try {
			expectedFormList = subcategoryService.getSubcategory("01");
			// Assert
	        assertEquals(6,expectedFormList.size()); //大分類ID：01に紐づく中分類は6件
	        assertEquals("収納付きベッド" ,expectedFormList.get(0).getSubcategoryName()); //大分類ID:01　中分類ID：01の中分類名
	        
	        System.out.println("---リストの中身---");
			for(TopForm t : expectedFormList) {
				System.out.println("categoryId=" + t.getCategoryId());
				System.out.println("categoryName=" + t.getCategoryName());
				System.out.println("subcategoryId=" +t.getSubcategoryId());
				System.out.println("subcategoryName=" + t.getSubcategoryName());
				System.out.println("productId=" + t.getProductId());
				System.out.println("productName=" + t.getProductName());
				System.out.println("productPrice=" + t.getProductPrice());
				System.out.println("productDiscountPrice=" + t.getProductDiscountPrice());
				System.out.println("productImage=" + t.getProductImage());


			}
	    

		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
	}

}
