package jp.co.kenfurni.staff.application.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.repository.StaffProductListRepository;
@SpringBootTest
class StaffProductListServiceTest extends StaffProductListService {
	@Autowired
	public StaffProductListServiceTest(StaffProductListRepository staffProductListRepository, ModelMapper modelMapper) {
		super(staffProductListRepository, modelMapper);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testGetAllProduct_1() {
		fail("まだ実装されていません");
	}

	@Test
	void testGetProductSearchByCategory_2() {
		fail("まだ実装されていません");
	}

}
