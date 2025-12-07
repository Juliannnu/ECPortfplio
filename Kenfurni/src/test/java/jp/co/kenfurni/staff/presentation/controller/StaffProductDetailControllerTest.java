package jp.co.kenfurni.staff.presentation.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.application.service.StaffProductDetailService;
@SpringBootTest
class StaffProductDetailControllerTest extends StaffProductDetailController {
	@Autowired
	public StaffProductDetailControllerTest(StaffProductDetailService staffProductDetailService) {
		super(staffProductDetailService);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testToStaffProductDetail() {
		fail("まだ実装されていません");
	}

	@Test
	void testStaffProductDetailUpdate() {
		fail("まだ実装されていません");
	}

}
