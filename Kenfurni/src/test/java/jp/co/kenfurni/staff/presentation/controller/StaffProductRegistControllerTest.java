package jp.co.kenfurni.staff.presentation.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.application.service.StaffCreateProductIdService;
import jp.co.kenfurni.staff.application.service.StaffProductCategoryService;
import jp.co.kenfurni.staff.application.service.StaffProductDetailService;
import jp.co.kenfurni.staff.application.service.StaffProductListService;
import jp.co.kenfurni.staff.application.service.StaffProductRegistService;
import jp.co.kenfurni.staff.application.service.StaffProductSubcategoryService;
@SpringBootTest
class StaffProductRegistControllerTest extends StaffProductRegistController {
	@Autowired
	public StaffProductRegistControllerTest(StaffProductCategoryService staffProductCategoryService,
			StaffProductSubcategoryService staffProductSubcategoryService,
			StaffProductRegistService staffProductRegistService,
			StaffCreateProductIdService staffCreateProductIdService,
			StaffProductDetailService staffProductDetailService, StaffProductListService staffProductListService) {
		super(staffProductCategoryService, staffProductSubcategoryService, staffProductRegistService,
				staffCreateProductIdService, staffProductDetailService, staffProductListService);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testSetupProductForm() {
		fail("まだ実装されていません");
	}

	@Test
	void testToStaffProductRegist() {
		fail("まだ実装されていません");
	}

	@Test
	void testStaffProductCategorySelect() {
		fail("まだ実装されていません");
	}

	@Test
	void testStaffProductRegist() {
		fail("まだ実装されていません");
	}

}
