package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.domain.entity.ProductEntity;

@SpringBootTest
class ProductRepositoryTest {
	
	@Autowired
	ProductRepository productRepository;

	@BeforeEach
	void setUp() throws Exception {
	}

	@Test
	void testGetProductListByCategoryId() {
		try {
			
			//SQL:::select * from m_product where category_id = 03;
			List<ProductEntity> result = productRepository.getProductListByCategoryId("03");
			
			// Assert
	        assertNotNull(result);
	        assertEquals(8, result.size());
	        assertEquals("収納ケース Nインボックス(W) レギュラー ホワイト", result.get(0).getProductName());
	        assertEquals("収納ケース ソフトNインボックス よこ型ハーフ ホワイト", result.get(1).getProductName());
	        
	        System.out.println("---resultの中身---");
			/*for (ProductEntity p : result) {
			    System.out.println("productId: " + p.getProductId());
			    System.out.println("productName: " + p.getProductName());
			    System.out.println("categoryId: " + p.getCategoryId());
			    System.out.println("subcategoryId: " + p.getSubcategoryId());
			    System.out.println("productPrice: " + p.getProductPrice());
			    System.out.println("productDiscountPrice: " + p.getProductDiscountPrice());
			    System.out.println("productImage: " + p.getProductImage());
			    System.out.println("productSize: " + p.getProductSize());
			    System.out.println("productColor: " + p.getProductColor());
			    System.out.println("productMaterial: " + p.getProductMaterial());
			    System.out.println("productWeight: " + p.getProductWeight());
			    System.out.println("productPackingsize: " + p.getProductPackingsize());
			    System.out.println("productManufacture: " + p.getProductManufacture());
			    System.out.println("productSaleStartday: " + p.getProductSaleStartday());
			    System.out.println("productSaleStopday: " + p.getProductSaleStopday());
			    System.out.println("comment: " + p.getComment());
			    System.out.println("validFlag: " + p.getValidFlag());
			    System.out.println("---------------");
			}
			*/
		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
	}

	@Test
	void testGetProductListBySubcategoryId() {
		try {
			
			List<ProductEntity> result = productRepository.getProductListBySubcategoryId("02", "01");
			
	        assertNotNull(result);
	        assertEquals(3, result.size());
	        assertEquals("ダイニングテーブル5点セット (DT CLS 120×75cm NA/DC PRT NA)", result.get(0).getProductName());
	        assertEquals("天然木パイン材天板 食卓3点セット(W75)", result.get(1).getProductName());
	        
	        System.out.println("---resultの中身---");
			/*for (ProductEntity p : result) {
			    System.out.println("productId: " + p.getProductId());
			    System.out.println("productName: " + p.getProductName());
			    System.out.println("categoryId: " + p.getCategoryId());
			    System.out.println("subcategoryId: " + p.getSubcategoryId());
			    System.out.println("productPrice: " + p.getProductPrice());
			    System.out.println("productDiscountPrice: " + p.getProductDiscountPrice());
			    System.out.println("productImage: " + p.getProductImage());
			    System.out.println("productSize: " + p.getProductSize());
			    System.out.println("productColor: " + p.getProductColor());
			    System.out.println("productMaterial: " + p.getProductMaterial());
			    System.out.println("productWeight: " + p.getProductWeight());
			    System.out.println("productPackingsize: " + p.getProductPackingsize());
			    System.out.println("productManufacture: " + p.getProductManufacture());
			    System.out.println("productSaleStartday: " + p.getProductSaleStartday());
			    System.out.println("productSaleStopday: " + p.getProductSaleStopday());
			    System.out.println("comment: " + p.getComment());
			    System.out.println("validFlag: " + p.getValidFlag());
			    System.out.println("---------------");
			}*/


		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
	}

	@Test
	void testGetProductListByPuroductName() {
		try {
			//SQL:::SELECT * FROM  m_product WHERE product_name LIKE "%ゲーミング%" ORDER BY product_id;
			List<ProductEntity> result = productRepository.getProductListByPuroductName("ゲーミング");
			assertNotNull(result);
	        assertEquals(3, result.size());
	        assertEquals("ゲーミングデスク(ウィン 118 BK/RE)", result.get(0).getProductName());
	        assertEquals("ゲーミングチェア(ヘイデンPRO2 フットレスト付き BK/RE)", result.get(1).getProductName());
	        
			/*System.out.println("---resultの中身---");
			for (ProductEntity p : result) {
			    System.out.println("productId: " + p.getProductId());
			    System.out.println("productName: " + p.getProductName());
			    System.out.println("categoryId: " + p.getCategoryId());
			    System.out.println("subcategoryId: " + p.getSubcategoryId());
			    System.out.println("productPrice: " + p.getProductPrice());
			    System.out.println("productDiscountPrice: " + p.getProductDiscountPrice());
			    System.out.println("productImage: " + p.getProductImage());
			    System.out.println("productSize: " + p.getProductSize());
			    System.out.println("productColor: " + p.getProductColor());
			    System.out.println("productMaterial: " + p.getProductMaterial());
			    System.out.println("productWeight: " + p.getProductWeight());
			    System.out.println("productPackingsize: " + p.getProductPackingsize());
			    System.out.println("productManufacture: " + p.getProductManufacture());
			    System.out.println("productSaleStartday: " + p.getProductSaleStartday());
			    System.out.println("productSaleStopday: " + p.getProductSaleStopday());
			    System.out.println("comment: " + p.getComment());
			    System.out.println("validFlag: " + p.getValidFlag());
			    System.out.println("---------------");
			}*/


		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
	}

	@Test
	void testGetReleaseProductList() {
		Date date1 = Date.valueOf("2022-10-01");
		Date date2 = Date.valueOf("2022-12-01");
		
		List<ProductEntity> result;
		try {
			
			//SELECT * FROM m_product WHERE product_sale_startday BETWEEN "2022-10-01" AND "2022-12-01" ORDER BY product_sale_startday LIMIT 5;
			result = productRepository.getReleaseProductList(date1, date2);
			
			assertNotNull(result);
	        assertEquals(5, result.size());
	        assertEquals("引き出し付きハイタイプ壁面収納(120 WH)", result.get(0).getProductName());
	        assertTrue(result.get(1).getProductPrice() == 49940);
	        
			/*System.out.println("---resultの中身---");
			for (ProductEntity p : result) {
			    System.out.println("productId: " + p.getProductId());
			    System.out.println("productName: " + p.getProductName());
			    System.out.println("categoryId: " + p.getCategoryId());
			    System.out.println("subcategoryId: " + p.getSubcategoryId());
			    System.out.println("productPrice: " + p.getProductPrice());
			    System.out.println("productDiscountPrice: " + p.getProductDiscountPrice());
			    System.out.println("productImage: " + p.getProductImage());
			    System.out.println("productSize: " + p.getProductSize());
			    System.out.println("productColor: " + p.getProductColor());
			    System.out.println("productMaterial: " + p.getProductMaterial());
			    System.out.println("productWeight: " + p.getProductWeight());
			    System.out.println("productPackingsize: " + p.getProductPackingsize());
			    System.out.println("productManufacture: " + p.getProductManufacture());
			    System.out.println("productSaleStartday: " + p.getProductSaleStartday());
			    System.out.println("productSaleStopday: " + p.getProductSaleStopday());
			    System.out.println("comment: " + p.getComment());
			    System.out.println("validFlag: " + p.getValidFlag());
			    System.out.println("---------------");
			}*/
	        
		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
	}

	@Test
	void testGetProductDetail() {
		ProductEntity result;
		
		try {
			//SELECT * FROM m_product WHERE product_id = "0203-000002";
			result = productRepository.getProductDetail("0203-000002");
			
			assertNotNull(result);
	        assertEquals("0203-000002", result.getProductId());
	        assertEquals("システムデスク(ラボーロ 140 MBR)", result.getProductName());

	        
			
			/*System.out.println("productId: " + result.getProductId());
			System.out.println("productName: " + result.getProductName());
			System.out.println("categoryId: " + result.getCategoryId());
			System.out.println("subcategoryId: " + result.getSubcategoryId());
			System.out.println("productPrice: " + result.getProductPrice());
			System.out.println("productDiscountPrice: " + result.getProductDiscountPrice());
			System.out.println("productImage: " + result.getProductImage());
			System.out.println("productSize: " + result.getProductSize());
			System.out.println("productColor: " + result.getProductColor());
			System.out.println("productMaterial: " + result.getProductMaterial());
			System.out.println("productWeight: " + result.getProductWeight());
			System.out.println("productPackingsize: " + result.getProductPackingsize());
			System.out.println("productManufacture: " + result.getProductManufacture());
			System.out.println("productSaleStartday: " + result.getProductSaleStartday());
			System.out.println("productSaleStopday: " + result.getProductSaleStopday());
			System.out.println("comment: " + result.getComment());
			System.out.println("validFlag: " + result.getValidFlag());
			System.out.println("---------------");*/
			
		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
	}

}
