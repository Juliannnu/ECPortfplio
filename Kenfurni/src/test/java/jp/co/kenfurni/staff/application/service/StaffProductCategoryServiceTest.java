package jp.co.kenfurni.staff.application.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.repository.StaffProductCategoryRepository;
@SpringBootTest
class StaffProductCategoryServiceTest extends StaffProductCategoryService {
	@Autowired
	public StaffProductCategoryServiceTest(StaffProductCategoryRepository staffProductCategoryRepository,
			ModelMapper modelMapper) {
		super(staffProductCategoryRepository, modelMapper);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testGetCategoryList_1() {
		fail("まだ実装されていません");
	}

}
