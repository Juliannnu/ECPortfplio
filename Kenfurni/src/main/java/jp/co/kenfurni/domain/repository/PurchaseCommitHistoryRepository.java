/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCommitHistoryRepository
 * 概要　　　　　　：購入履歴情報の登録を行うリポジトリクラス。
 *                 ・t_member_history（購入履歴ヘッダー）の登録
 *                 ・t_member_history_product_list（購入明細）の登録
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
/**
 * 購入履歴テーブルの登録処理を担うリポジトリ。
 * 購入完了時に履歴情報（ヘッダーおよび明細）をDBへ保存する。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Repository
public class PurchaseCommitHistoryRepository {
	/** JDBC操作用テンプレート */
    private final JdbcTemplate jdbcTemplate;
    /**
     * コンストラクタ（JdbcTemplateのDI）
     *
     * @param jdbcTemplate SpringのJDBCテンプレート
     */
    public PurchaseCommitHistoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 購入履歴ヘッダー（t_member_history）を登録する
     * @param memberId 会員ID
     * @param totalAmount 合計金額
     * @param usedPoint 使用ポイント
     * @param finalAmount 使用ポイントを差し引いた支払金額
     * @return 購入ID（自動採番）
     */
    public int insertHistoryHeader(int memberId, int totalAmount, int usedPoint, int finalAmount) {
        String sql = """
            INSERT INTO t_member_history (
                member_id,
                used_point,
                total_amount,
                used_point_total_amount,
                cancel_flag,
                purchase_day,
                valid_flag
            ) VALUES (?, ?, ?, ?, '0', CURRENT_DATE, '0')
        """;

        jdbcTemplate.update(sql, memberId, usedPoint, totalAmount, finalAmount);

        // 自動採番された購入IDを取得
        return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Integer.class);
    }

    /**
     * 購入明細（t_member_history_product_list）を登録する
     * @param purchaseId 購入ID
     * @param index 明細番号（1から）
     * @param productId 商品ID
     * @param price 購入時価格
     * @param quantity 購入数
     */
    public void insertHistoryDetail(int purchaseId, int index, String productId, int price, int quantity) {
        String sql = """
            INSERT INTO t_member_history_product_list (
                purchase_id,
                purchase_id_number,
                product_id,
                product_purchase_price,
                purchase_quantity
            ) VALUES (?, ?, ?, ?, ?)
        """;
        jdbcTemplate.update(sql, purchaseId, index, productId, price, quantity);
    }
}
