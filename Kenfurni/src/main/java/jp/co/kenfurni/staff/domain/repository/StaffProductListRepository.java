/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductListRepository																			
 * 概要　　　　　　：管理者向けの商品一覧取得・変換サービス																			
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/25 作成者　									
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.domain.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.ProductEntity;
import jp.co.kenfurni.staff.infrastructure.mapper.ProductRowMapper;

/**
 * 商品一覧に関するデータアクセスを担当するリポジトリクラス。
 *
 * <p>{@link JdbcTemplate} を使用して、商品情報の取得（全件・中分類別）を行う。</p>
 */
@Repository
public class StaffProductListRepository {
	
	/** 商品情報をエンティティに変換するRowMapper */
	private ProductRowMapper productRowMapper = new ProductRowMapper();
	
	/** JDBC操作を行うためのテンプレート */
	private JdbcTemplate jdbcTemplate;

    /**
     * StaffProductListRepository のコンストラクタ。
     *
     * @param jdbcTemplate データベースアクセスに使用する {@link JdbcTemplate}
     */
	public StaffProductListRepository(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

    /**
     * 全ての商品情報を取得するメソッド。
     *
     * <p>対象テーブル：{@code m_product}<br>
     * 全商品を取得し、商品ID順で並び替える。</p>
     *
     * @return 商品情報リスト（{@link ProductEntity} のリスト）
     * @throws Exception SQL実行時の例外
     */
	public List<ProductEntity> getAllProduct() throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_product");
		sb.append(" ORDER BY");
		sb.append(" product_id");
		String sql = sb.toString();

		List<ProductEntity> productEntityList = jdbcTemplate.query(sql, productRowMapper);

		return productEntityList;
	}
	
    /**
     * 指定されたカテゴリ・サブカテゴリに紐づく商品情報を取得するメソッド。
     *
     * <p>対象テーブル：{@code m_product}<br>
     * {@code category_id} と {@code subcategory_id} を条件に商品を絞り込み、
     * 商品ID順で並び替えた結果を返却する。</p>
     *
     * @param categoryId カテゴリID（大分類）
     * @param subcategoryId サブカテゴリID（中分類）
     * @return 条件に一致する商品リスト（{@link ProductEntity} のリスト）
     * @throws Exception SQL実行時の例外
     */
	public List<ProductEntity> getProductListBySubcategoryId(String categoryId, String subcategoryId) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_product WHERE category_id = ? and subcategory_id = ?");
		sb.append(" ORDER BY");
		sb.append(" product_id");
		String sql = sb.toString();

		List<ProductEntity> productEntityList = jdbcTemplate.query(sql, productRowMapper, categoryId, subcategoryId);

		return productEntityList;
	}

}
