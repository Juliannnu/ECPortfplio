package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.domain.repository.PurchaseCommitHistoryRepository;
import jp.co.kenfurni.domain.repository.PurchaseCommitProductRepository;
import jp.co.kenfurni.domain.repository.PurchaseCommitRepository;
import jp.co.kenfurni.domain.repository.PurchaseCommitSendRepository;
import jp.co.kenfurni.domain.repository.PurchaseCommitStockRepository;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.MemberForm;
import jp.co.kenfurni.presentation.form.ProductSendForm;
@SpringBootTest
class PurchaseCommitFlowServiceTest extends PurchaseCommitFlowService {
	
	@Autowired
	public PurchaseCommitFlowServiceTest(PurchaseCommitHistoryRepository historyRepository,
			PurchaseCommitStockRepository stockRepository, PurchaseCommitSendRepository sendRepository,
			PurchaseCommitProductRepository productRepository, PurchaseCommitRepository commitRepository) {
		super(historyRepository, stockRepository, sendRepository, productRepository, commitRepository);
		// TODO 自動生成されたコンストラクター・スタブ
	}
	//異常系_存在しない商品ID
	@Test
	void testExecutePurchase_1() {
        // テスト用データ（不正商品IDを含む）
        int memberId = 9999;

        CartForm item = new CartForm();
        item.setProductId("INVALID_ID"); // 存在しない商品ID
        item.setProductQuantity("1");
        List<CartForm> cartFormList = List.of(item);

        MemberForm memberForm = new MemberForm();
        memberForm.setMemberPayment("1");
        memberForm.setMemberPoint("10");

        ProductSendForm sendForm = new ProductSendForm();
        sendForm.setDesignation("1");
        sendForm.setSendScheduleDay(null);

        // 実行 ⇒ NullPointerException 等が発生することを期待
        Exception exception = assertThrows(Exception.class, () -> {
            executePurchase(
                memberId,
                cartFormList,
                sendForm,
                memberForm,
                1000,
                1,
                0
            );
        });

        System.out.println("発生した例外: " + exception.getClass().getSimpleName());
    }
}
