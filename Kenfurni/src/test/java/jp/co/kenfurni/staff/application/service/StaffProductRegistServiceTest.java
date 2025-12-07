package jp.co.kenfurni.staff.application.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.repository.StaffProductRegistRepository;
@SpringBootTest
class StaffProductRegistServiceTest extends StaffProductRegistService {
	@Autowired
	public StaffProductRegistServiceTest(StaffProductRegistRepository staffProductRegistRepository,
			ModelMapper modelMapper) {
		super(staffProductRegistRepository, modelMapper);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testProductRegist_1() {
		fail("まだ実装されていません");
	}

}
