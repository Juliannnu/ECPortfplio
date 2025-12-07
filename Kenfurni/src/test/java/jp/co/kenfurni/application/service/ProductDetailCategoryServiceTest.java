package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.domain.repository.ProductDetailRepository;
import jp.co.kenfurni.presentation.form.CategoryForm;

@SpringBootTest
class ProductDetailCategoryServiceTest extends ProductDetailCategoryService {
	
	@Autowired
	public ProductDetailCategoryServiceTest(ProductDetailRepository productDetailRepository, ModelMapper modelMapper) {
		super(productDetailRepository, modelMapper);
		// TODO 自動生成されたコンストラクター・スタブ
	}
	
    /**
     * 正常系テスト：カテゴリ一覧取得
     * カテゴリ一覧を取得できること
     * 件数5件
     */
	@Test
	void testGetCategoryList_1() throws Exception{
		List<CategoryForm> formList = getCategoryList();
		assertEquals(5, formList.size());
	}

}
