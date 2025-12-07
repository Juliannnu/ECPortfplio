package jp.co.kenfurni.staff.presentation.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.application.service.StaffProductCategoryService;
import jp.co.kenfurni.staff.application.service.StaffProductListService;
import jp.co.kenfurni.staff.application.service.StaffProductSubcategoryService;
@SpringBootTest
class StaffProductListControllerTest extends StaffProductListController {
	@Autowired
	public StaffProductListControllerTest(StaffProductCategoryService staffProductCategoryService,
			StaffProductSubcategoryService staffProductSubcategoryService,
			StaffProductListService staffProductListService) {
		super(staffProductCategoryService, staffProductSubcategoryService, staffProductListService);
		// TODO 自動生成されたコンストラクター・スタブ
	}
	
	@Test
	void testCategorySession() {
		fail("まだ実装されていません");
	}

	@Test
	void testTostaffProductList() {
		fail("まだ実装されていません");
	}

	@Test
	void testChoiceCategory() {
		fail("まだ実装されていません");
	}

	@Test
	void testSearchProduct() {
		fail("まだ実装されていません");
	}

}
