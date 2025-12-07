package jp.co.kenfurni.staff.application.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.repository.StaffProductSubcategoryRepository;
@SpringBootTest
class StaffProductSubcategoryServiceTest extends StaffProductSubcategoryService {
	@Autowired
	public StaffProductSubcategoryServiceTest(StaffProductSubcategoryRepository staffSubcategoryRepository,
			ModelMapper modelMapper) {
		super(staffSubcategoryRepository, modelMapper);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testGetSubcategory_1() {
		fail("まだ実装されていません");
	}

}
