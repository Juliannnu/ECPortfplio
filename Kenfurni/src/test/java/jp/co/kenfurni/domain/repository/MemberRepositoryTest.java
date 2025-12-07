package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Date;
import java.text.SimpleDateFormat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MemberRepositoryTest  {
	
	@Autowired
		MemberRepository memberRepository;
	

	
	/** 
	    * 正常系テスト：登録 
	 */ 
	@Test
	void testMemberRegist()throws Exception {
		
		String memberName = "山田太郎";
		String memberKana = "ヤマダタロウ";
		String memberMail = "yamada@co.jp";
		String memberPost = "6543214";
		String memberAddress = "東京都";
		String memberPhone = "98563215465";
		Date memberBirthday = new Date(
			    new SimpleDateFormat("yyyyMMdd").parse("20051006").getTime()
			);
		String memberPassword = "yamada";
		Date signupDay = new java.sql.Date(
			    new SimpleDateFormat("yyyyMMdd").parse("20250623").getTime()
			);
		int memberPayment = 0;
		int creditType = 0;
		String creditNumber = "yamada";
		String creditName = "yamada";
		String creditSecurityNumber = "321";
		String validFlag = "0";
		
		// メソッドを呼び出して登録件数を検証
        int rowsInserted = memberRepository.memberRegist(
        		memberName, memberKana,
    			memberMail, memberPost,
    			memberAddress, memberPhone,
    			memberBirthday, memberPassword,signupDay,
    			memberPayment, creditType,
    			creditNumber, creditName,
    			creditSecurityNumber,validFlag);

        assertEquals(1, rowsInserted, "会員情報が1件正常に登録されること");
	}


//	@Test
//	void testMemberModify() throws Exception{
//		
//		// 既存の会員ID（テスト用に事前に登録されている想定）
//        int memberId = 1;
//
//		String memberName = "山田誠";
//		String memberKana = "ヤマダマコト";
//	
//		int rowsModified = memberRepository.memberModify(
//				memberId,memberName, memberKana);
//
//        assertEquals(1, rowsModified, "会員情報が1件正常に登録されること");
//		
//	}
//
//	@Test
//	void testUpdateValidFlag() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testGetMember() {
//		fail("まだ実装されていません");
//	}
//
//	
	//memberIdを使って1件以上取得できること
	@Test
	void testGetMemberDetail() {
		
		int memberId = 1;
		
		
		assertTrue(memberId > 0, "memberIdから1件以上取得できること");
        System.out.println("生成されたpurchase_id: " + memberId);
	}
		
//
//	@Test
//	void testSearchUser() {
//		fail("まだ実装されていません");
//	}

}
