package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * PurchaseCommitHistoryRepositoryの単体テストクラス。
 * 主にt_member_historyとt_member_history_product_listテーブルへのINSERT処理の正常系・異常系を検証する。
 */
@SpringBootTest
class PurchaseCommitHistoryRepositoryTest extends PurchaseCommitHistoryRepository {
	
	/**
     * SpringからJdbcTemplateを注入し、親クラス（PurchaseCommitHistoryRepository）のコンストラクタに渡す。
     */
	@Autowired
	public PurchaseCommitHistoryRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}	
	
	/**
     * 正常な会員ID・金額・ポイント情報を渡してヘッダ登録が成功し、採番された購入IDが返されることを確認。
     */
	@Test
    void testInsertHistoryHeader_1() {
        int memberId = 1000;
        int totalAmount = 10000;
        int usedPoint = 500;
        int finalAmount = 9500;

        int purchaseId = insertHistoryHeader(memberId, totalAmount, usedPoint, finalAmount);

        assertTrue(purchaseId > 0, "採番された購入IDが返されること");
        System.out.println("生成されたpurchase_id: " + purchaseId);
    }
	
	/**
     * ヘッダ登録後に明細1件を登録し、例外が発生せずにINSERTできることを検証。
     * ※事前に存在する商品ID「0201-000001」を使用していることに注意。
     */
    @Test
    void testInsertHistoryDetail_1() {
        int memberId = 1001;
        int purchaseId = insertHistoryHeader(memberId, 20000, 0, 20000);

        assertDoesNotThrow(() -> {
            insertHistoryDetail(purchaseId, 1, "0201-000001", 41900, 1);
        });
    }
    
    /**
     * 存在しないmemberId（例: -1）を使用してヘッダ登録を試み、外部キー制約違反により例外が発生することを確認。
     */
    @Test
    void testInsertHistoryHeader_2() {
        // 存在しないmemberIdを使って外部キー制約違反を誘発（想定している制約があれば）
        int invalidMemberId = -1;
        Exception exception = assertThrows(Exception.class, () -> {
            insertHistoryHeader(invalidMemberId, 10000, 100, 9900);
        });
        System.out.println("例外発生: " + exception.getMessage());
    }

}
