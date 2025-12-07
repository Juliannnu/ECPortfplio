package jp.co.kenfurni.staff.application.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.repository.StaffMemberListRepository;
import jp.co.kenfurni.staff.presentation.form.MemberForm;

@SpringBootTest
class StaffMemberListServiceTest {

	@Autowired
	private StaffMemberListService staffMemberListService;

	@Autowired
	private StaffMemberListRepository staffMemberListRepository;

	@Test
	void testStaffMemberListService() throws Exception{
		// 事前にDBに登録されている名前を想定
        MemberForm searchForm = new MemberForm();
        searchForm.setMemberName("菅原");

        List<MemberForm> result = staffMemberListService.getMemberList(searchForm);

        assertNotNull(result);
        assertFalse(result.isEmpty());
        result.forEach(form -> System.out.println("名前：" + form.getMemberName() + form.getMemberPost() ));
	}

//	@Test
//	void testGetMemberList() {
//		fail("まだ実装されていません");
//	}

}
