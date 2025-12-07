package jp.co.kenfurni.application.service;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.domain.repository.MemberRepository;

@ExtendWith(MockitoExtension.class)
class MemberModifyServiceTest {

	@InjectMocks
    private MemberModifyService memberModifyService;

    @Mock
    private MemberRepository memberRepository;
    @Mock
    private MemberEntity memberEntity;


//	@Test
//	void testMemberModifyService() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testUpdateMember() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testGetMemberDetail() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testModifyMemberAndGetData() {
//		fail("まだ実装されていません");
//	}

	@Test
	void testWithdrawMember()  throws Exception{
		int memberId = 1;

		memberModifyService.withdrawMember(memberId);

        verify(memberRepository).updateValidFlag("9", memberId);
    }

	}


