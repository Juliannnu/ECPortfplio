package jp.co.kenfurni.presentation.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import jp.co.kenfurni.application.service.CalcCartNumService;
import jp.co.kenfurni.application.service.MemberService;
import jp.co.kenfurni.presentation.form.CartForm;

@WebMvcTest(MemberRegistController.class)
@AutoConfigureMockMvc

class MemberRegistControllerTest  {
	@Autowired
    private MockMvc mockMvc;
	
	@MockBean
    private CalcCartNumService calcCartNumService;
	
	@MockBean
    private MemberService memberService; 


//
//	@Test
//	void testMemberRegistController() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testMemberForm() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testToMemberRegist() {
		
	@Test // cartに値がない場合（＝セッションに"cartFormList"が存在しない）
	void testToMemberRegist_noCartInSession() throws Exception {
	    mockMvc.perform(get("/memberRegist")) // セッション属性を何も渡さない
	        .andExpect(status().isOk())
	        .andExpect(model().attribute("cartNum", 0))
	        .andExpect(view().name("user/memberRegist"));
	    System.out.println();
	}

		@Test //cartに値がある場合
		void testToMemberRegist_withCartInSession() throws Exception {
		    List<CartForm> mockCartList = List.of(new CartForm(), new CartForm());
		    when(calcCartNumService.calcCartNum(mockCartList)).thenReturn(2); // 仮にカート数2を返すようにモック

		    mockMvc.perform(get("/memberRegist")
		            .sessionAttr("cartFormList", mockCartList)) // セッションに値がある状態
		        .andExpect(status().isOk())
		        .andExpect(model().attribute("cartNum", 2))
		        .andExpect(view().name("user/memberRegist"));
		    System.out.println("cartFormList"
		    		+ mockCartList);
		}
	

//	@Test
//	void testRegistration() {
//		fail("まだ実装されていません");
//	}

}

