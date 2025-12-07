/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCommitStockRepository
 * 概要　　　　　　：購入確定時の商品在庫数を更新するリポジトリクラス。
 *                 ・m_product_stock テーブルの在庫数を減算
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * 商品在庫数の更新処理を行うリポジトリクラス。
 * 主に購入確定処理にて、在庫数の減算を行う。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Repository
public class PurchaseCommitStockRepository {
	/** JDBCテンプレートによるSQL実行用オブジェクト */
	private final JdbcTemplate jdbcTemplate;

    public PurchaseCommitStockRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 商品在庫数を減算
     */
    public void decreaseStock(String productId, int quantity) {
        String sql = """
            UPDATE m_product_stock
            SET product_stock = product_stock - ?
            WHERE product_id = ?
        """;
        jdbcTemplate.update(sql, quantity, productId);
    }
}
