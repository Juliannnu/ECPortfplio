package jp.co.kenfurni.domain.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
class PurchaseCommitStockRepositoryTest extends PurchaseCommitStockRepository {
	@Autowired
	public PurchaseCommitStockRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}
	
	 /**
     * 異常系テスト：存在しない商品IDで在庫更新 → 0件更新となるが、例外は発生しない
     */
    @Test
    void testDecreaseStock_invalidProductId() {
        String notExistProductId = "INVALID-ID";
        int quantity = 1;

        try {
            decreaseStock(notExistProductId, quantity);
            System.out.println("在庫更新は完了しました（対象商品なし）。");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("エラーが発生しました: " + e.getMessage());
        }

    }

}
