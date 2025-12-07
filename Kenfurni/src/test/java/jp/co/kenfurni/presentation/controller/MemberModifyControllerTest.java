package jp.co.kenfurni.presentation.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import jp.co.kenfurni.application.service.MemberModifyService;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.common.util.MessageList;
@WebMvcTest(MemberModifyController.class)
@AutoConfigureMockMvc
class MemberModifyControllerTest {
	
	
	

	@Autowired
    private MockMvc mockMvc;

    @MockBean
    private MemberModifyService memberModifyService;


//	@Test
//	void testMemberModifyController() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testMemberForm() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testShowModifyForm() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testModifyMember() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testCommitWithdrawal() throws Exception{
//		fail("まだ実装されていません");
//	}
    
    //退会処理
       
        @Test // セッションにログイン情報がある場合
        void testCommitWithdrawal_withLoginSession() throws Exception {
            LoginSession loginSession = new LoginSession();
            loginSession.setMemberId(1);

            mockMvc.perform(post("/cancelMember")
                    .sessionAttr("loginSession", loginSession))
                .andExpect(status().isOk())
                .andExpect(view().name("user/cancelMember"))
                .andExpect(model().attribute("message", MessageList.MSG_003));

            verify(memberModifyService).withdrawMember(1);
        }

        @Test // セッションにログイン情報がない場合（未ログイン状態）
        void testCommitWithdrawal_withoutLoginSession() throws Exception {
            mockMvc.perform(post("/cancelMember"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/system_error"));
        }
    


}
