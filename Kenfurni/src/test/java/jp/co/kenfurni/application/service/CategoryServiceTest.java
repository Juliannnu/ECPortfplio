package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.presentation.form.TopForm;

@SpringBootTest
class CategoryServiceTest {
	
	@Autowired
    CategoryService categoryService;

	
	List<TopForm> top;
	
	@BeforeEach
	void setUp() throws Exception {
		
	}

	@Test
	void testGetCategoryList() {
		//DBで大分類テーブルのレコードが何件あるか確認し、getCategoryListメソッドを実行することで
		//DBに登録されている全ての大分類の情報を取得できているか確認する
		//getCategoryListメソッドはCategoryServiceクラスのconvertメソッドも実行しており、コンソールへの出力で
		//大分類IDと大分類名のみデータが取得できていることを確認できればconvertメソッドのテストも完了とする。
		try {
			top = categoryService.getCategoryList();
			assertTrue(top.size() == 6, "リストサイズが5件であることを期待しました");
			System.out.println("---リストの中身---");
			for(TopForm t : top) {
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
