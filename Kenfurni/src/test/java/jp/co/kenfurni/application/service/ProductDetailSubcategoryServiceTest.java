package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.domain.repository.ProductDetailRepository;
import jp.co.kenfurni.presentation.form.SubcategoryForm;

@SpringBootTest
class ProductDetailSubcategoryServiceTest extends ProductDetailSubcategoryService {
	
	@Autowired
	public ProductDetailSubcategoryServiceTest(ProductDetailRepository productDetailRepository,
			ModelMapper modelMapper) {
		super(productDetailRepository, modelMapper);
		// TODO 自動生成されたコンストラクター・スタブ
	}
    /**
     * 正常系テスト：サブカテゴリ一覧取得
     * サブカテゴリ一覧を取得できること
     * 件数17件
     */
	@Test
	void testGetSubcategoryList_1() throws Exception {
		List<SubcategoryForm> formList = getSubcategoryList();
		assertEquals(17, formList.size());
	}

}
