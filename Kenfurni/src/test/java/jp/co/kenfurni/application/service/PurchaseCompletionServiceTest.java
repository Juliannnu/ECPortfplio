package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.domain.repository.PurchaseCompletionRepositry;
import jp.co.kenfurni.presentation.form.MemberForm;

@SpringBootTest
class PurchaseCompletionServiceTest extends PurchaseCompletionService {
	
	@Autowired
	public PurchaseCompletionServiceTest(PurchaseCompletionRepositry purchaseCompletionRepositry,
			ModelMapper modelMapper) {
		super(purchaseCompletionRepositry, modelMapper);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	// 正常系：会員情報取得
    @Test
    void testGetMemberFormById_1() {
        PurchaseCompletionService service = new PurchaseCompletionService(purchaseCompletionRepositry, modelMapper);

        MemberForm form = service.getMemberFormById(1); // ※事前にDBにID=1のデータがある想定
        assertNotNull(form);
        assertEquals("1", form.getMemberId());
        assertEquals("菅原綾", form.getMemberName()); // 名前は実データに合わせてね
    }

    // 異常系：存在しない会員IDを指定したときにnullが返る
    @Test
    void testGetMemberFormById_2() {
        PurchaseCompletionService service = new PurchaseCompletionService(purchaseCompletionRepositry, modelMapper);

        MemberForm form = service.getMemberFormById(9999); // 存在しないID
        assertNull(form);
    }

    // 正常系：購入IDの最大値が返る
    @Test
    void testGetMaxPurchaseId_1() {
        PurchaseCompletionService service = new PurchaseCompletionService(purchaseCompletionRepositry, modelMapper);

        int maxId = service.getMaxPurchaseId(1); 
        assertTrue(maxId >= 0);
    }

    // 異常系：購入履歴がない会員ID → 0を返す
    @Test
    void testGetMaxPurchaseId_2() {
        PurchaseCompletionService service = new PurchaseCompletionService(purchaseCompletionRepositry, modelMapper);

        int maxId = service.getMaxPurchaseId(9999); // 購入履歴が存在しないID
        assertEquals(0, maxId);
    }

}
