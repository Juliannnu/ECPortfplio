package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import jp.co.kenfurni.domain.entity.ProductEntity;

@SpringBootTest
class PurchaseCommitProductRepositoryTest extends PurchaseCommitProductRepository {
	
	@Autowired
	public PurchaseCommitProductRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	/**
     * 正常系テスト：存在する商品IDでの取得確認
     */
    @Test
    void testFindById_success() {
        String existingProductId = "0101-000001"; // 実データに存在するID

        ProductEntity product = findById(existingProductId);

        assertNotNull(product, "商品情報がnullでないこと");
        assertEquals(existingProductId, product.getProductId(), "商品IDが一致すること");
        System.out.println("取得した商品名：" + product.getProductName());
    }

    /**
     * 異常系テスト：存在しない商品IDを指定した場合の挙動
     */
    @Test
    void testFindById_notFound() {
        String notExistProductId = "9999-999999"; // 存在しないID

        try {
            findById(notExistProductId); // 存在しないIDで呼び出し
            fail("例外が発生しない（想定されていない挙動）"); // ここに到達したらテスト失敗
        } catch (Exception e) {
            // 例外が発生したらここに来る（成功とみなす）
            System.out.println("想定通りの例外が発生しました: " + e.getMessage());
        }

    }
}
