package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.domain.repository.MemberRepository;
import jp.co.kenfurni.presentation.form.MemberForm;


//テストクラスで @Mock や @InjectMocks が使えるようにするため
@ExtendWith(MockitoExtension.class)
class MemberServiceTest {
	@Mock//テスト用のダミーオブジェクト
    private MemberRepository memberRepository;

    @InjectMocks//テスト用のダミーインジェクション
    private MemberService memberService;


	
	
	

//	@Test
//	void testMemberService() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testAddMember() {
//		fail("まだ実装されていません");
//	}

	@Test//MemberService クラスの getRegistMember() メソッドが正しくリポジトリからデータを取得して、convert処理を通して正しい MemberForm を返しているかを検証

	void testGetRegistMember() throws Exception{
		// Arrange
        MemberForm inputForm = new MemberForm();
        	
        inputForm.setMemberName("山田花子");
        inputForm.setMemberPhone("88812340000");

        MemberEntity mockEntity = new MemberEntity();
        // mockEntity に必要なフィールドをセットしてもOK

        MemberForm expectedForm = new MemberForm();
        expectedForm.setMemberName("山田花子");
        expectedForm.setMemberPhone("88812340000");

        // Repositoryの戻り値をモック
        when(memberRepository.getMember("山田花子", "88812340000")).thenReturn(mockEntity);
        // convertメソッドをスパイしてテスト可能にする場合はメソッドをprotectedにする or MemberServiceの部分的モックを使う

        // Spyでconvertをモック（例：部分モック）
        MemberService spyService = Mockito.spy(memberService);
        doReturn(expectedForm).when(spyService).convert(mockEntity);

        // Act
        MemberForm result = spyService.getRegistMember(inputForm);

        // Assert
        assertNotNull(result);
        assertEquals("山田花子", result.getMemberName());
        assertEquals("88812340000", result.getMemberPhone());
        verify(memberRepository).getMember("山田花子", "88812340000");
        verify(spyService).convert(mockEntity);
	}

//	@Test
//	void testRegistMemberAndGetData() {
//		fail("まだ実装されていません");
//	}

}
