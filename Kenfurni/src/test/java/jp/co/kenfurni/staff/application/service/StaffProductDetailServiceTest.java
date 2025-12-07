package jp.co.kenfurni.staff.application.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.repository.StaffProductDetailRepository;
@SpringBootTest
class StaffProductDetailServiceTest extends StaffProductDetailService {
	@Autowired
	public StaffProductDetailServiceTest(StaffProductDetailRepository staffProductDetailRepository,
			ModelMapper modelMapper) {
		super(staffProductDetailRepository, modelMapper);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testProductUpdate_1() {
		fail("まだ実装されていません");
	}

	@Test
	void testChangeValidFlag_2() {
		fail("まだ実装されていません");
	}

	@Test
	void testGetProductDetail_3() {
		fail("まだ実装されていません");
	}

}
