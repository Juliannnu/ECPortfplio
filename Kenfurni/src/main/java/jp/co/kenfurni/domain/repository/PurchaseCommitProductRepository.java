/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCommitProductRepository
 * 概要　　　　　　：購入確定処理において、商品価格・割引価格を取得するためのリポジトリクラス。
 *                 ・商品IDから1件の商品情報（m_product）を取得
 *                 ・割引価格の有無を含めた価格判定に利用される
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.domain.entity.ProductEntity;
import jp.co.kenfurni.infrastructure.mapper.ProductRowMapper;

/**
 * 商品情報を取得するリポジトリクラス。
 * 商品IDを元に、商品価格・割引価格などを取得し、購入処理での金額判定に使用する。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Repository
public class PurchaseCommitProductRepository {
	/** JDBCテンプレート操作用 */
    private final JdbcTemplate jdbcTemplate;
    /** 商品情報マッピング用RowMapper */
    private final RowMapper<ProductEntity> productMapper = new ProductRowMapper();
    
    /**
     * コンストラクタ（JDBCテンプレートをDI）
     *
     * @param jdbcTemplate Spring JDBCテンプレート
     */
    public PurchaseCommitProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 商品IDをもとに、1件の商品情報を取得する。
     * 
     * @param productId 商品ID（主キー）
     * @return ProductEntity 該当する商品エンティティ
     * @throws org.springframework.dao.EmptyResultDataAccessException 該当商品が存在しない場合
     */
    public ProductEntity findById(String productId) {
        String sql = """
            SELECT
                product_id,
                product_name,
                category_id,
                subcategory_id,
                product_price,
                product_discount_price,
                product_image,
                product_size,
                product_color,
                product_material,
                product_weight,
                product_packingsize,
                product_manufacture,
                product_sale_startday,
                product_sale_stopday,
                comment,
                valid_flag
            FROM m_product
            WHERE product_id = ?
        """;

        return jdbcTemplate.queryForObject(sql, productMapper, productId);
    }
}
