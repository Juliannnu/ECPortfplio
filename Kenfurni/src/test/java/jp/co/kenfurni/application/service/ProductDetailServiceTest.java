package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.domain.repository.ProductRepository;
import jp.co.kenfurni.presentation.form.ProductForm;

@SpringBootTest
class ProductDetailServiceTest extends ProductDetailService {

	@Autowired
	public ProductDetailServiceTest(ProductRepository productRepository, ModelMapper modelMapper) {
		super(productRepository, modelMapper);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	ProductForm productForm = new ProductForm();
	
    /**
     * 正常系テスト：商品IDから商品詳細情報を取得
     */
	@Test
	void testGetProductDetail_1() throws Exception {
		productForm.setProductId("0101-000001");
		productForm = getProductDetail(productForm);
		assertEquals(productForm.getProductName(), "シングルベッドフレーム(ジオ チェスト40J WW)");
		assertEquals(productForm.getCategoryId(), "0000000001");
		assertEquals(productForm.getSubcategoryId(), "0000000001");
		assertEquals(productForm.getProductPrice(), "39900");
		assertEquals(productForm.getProductDiscountPrice(), "3990");
		assertEquals(productForm.getProductImage(), "203922001.jpg");
		assertEquals(productForm.getProductSize(), "幅98×奥行206×高さ85cm");
		assertEquals(productForm.getProductColor(), "ホワイトウォッシュ");
		assertEquals(productForm.getProductMaterial(), "プリント紙化粧繊維板");
		assertEquals(productForm.getProductWeight(), "約82kg");
		assertEquals(productForm.getProductPackingsize(),
				"梱包1：幅67×奥行60×高さ125cm　梱包2：幅105×奥行15×高さ94cm　梱包3：幅100×奥行43×高さ10cm　梱包4：幅102×奥行42×高さ7cm　梱包5：幅198×奥行42×高さ8cm");
		assertEquals(productForm.getProductManufacture(), "日本");
		assertEquals(productForm.getProductSaleStartday(), "2020-04-01");
		assertNull(productForm.getProductSaleStopday());
		assertEquals(productForm.getComment(), "");
		assertEquals(productForm.getValidFlag(), "0");

	}

}
