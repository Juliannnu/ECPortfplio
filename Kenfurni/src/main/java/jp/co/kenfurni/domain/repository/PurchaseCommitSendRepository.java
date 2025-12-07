/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCommitSendRepository
 * 概要　　　　　　：購入処理における発送情報の登録を行うリポジトリクラス。
 *                 ・t_product_send テーブルへの登録処理
 *                 ・購入ID・商品ID・会員ID・希望発送日などを記録
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
/**
 * 発送情報を管理するリポジトリクラス。
 * 商品ごとの発送指定・日付などを含むデータを `t_product_send` に登録する。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Repository
public class PurchaseCommitSendRepository {
	/** JDBC操作用インスタンス */
    JdbcTemplate jdbcTemplate;
    
    /**
     * コンストラクタ（JDBCテンプレートをDI）
     * 
     * @param jdbcTemplate SpringのJdbcTemplate
     */
    public PurchaseCommitSendRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 発送情報を1件登録する
     * @param purchaseId 購入ID
     * @param index 明細番号
     * @param memberId 会員ID
     * @param productId 商品ID
     * @param quantity 購入数量
     * @param payment 支払方法（1:カード / 9:現金）
     * @param designation 発送指定（1:通常 / 2:期日指定）
     * @param scheduleDay 希望発送日（NULL可）
     * @param today 登録日（通常は LocalDate.now()）
     */
    public void insertSendInfo(
            int purchaseId,
            int index,
            int memberId,
            String productId,
            int quantity,
            String payment,
            String designation,
            String scheduleDay,
            java.time.LocalDate today
    ) {
        String sql = """
            INSERT INTO t_product_send (
                purchase_id,
                purchase_id_number,
                member_id,
                purchase_day,
                product_id,
                purchase_product_quantity,
                member_payment,
                designation,
                send_schedule_day,
                sent_day
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NULL)
        """;

        jdbcTemplate.update(
            sql,
            purchaseId,
            index,
            memberId,
            today,
            productId,
            quantity,
            payment,
            designation,
            scheduleDay
        );
    }
}
