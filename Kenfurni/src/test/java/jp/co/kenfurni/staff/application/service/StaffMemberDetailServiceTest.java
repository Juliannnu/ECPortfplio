package jp.co.kenfurni.staff.application.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.repository.StaffMemberListRepository;
import jp.co.kenfurni.staff.presentation.form.MemberForm;

@SpringBootTest

class StaffMemberDetailServiceTest  {


	@Autowired
    private StaffMemberDetailService staffMemberDetailService;

    @Autowired
    private StaffMemberListRepository staffMemberListRepository;


//	@Test
//	void testStaffMemberDetailService() {
//		fail("まだ実装されていません");
//	}

	@Test
	void testGetStaffMemberFormById() throws Exception{
		
        String testMemberId = "1";

        MemberForm result = staffMemberDetailService.getStaffMemberFormById(testMemberId);

        assertNotNull(result);
        assertEquals(testMemberId, String.valueOf(result.getMemberId())); // getId() は仮のメソッドです
        
        System.out.println("会員ID: " + result.getMemberId() + result.getMemberName() + result.getMemberPost());

	}

//	@Test
//	void testUpdateStaffMember() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testModifyStaffMemberAndGetMemberData() {
//		fail("まだ実装されていません");
//	}

}
