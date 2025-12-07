/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductRepository																			
 * 概要　　　　　　：商品一覧の取得、検索、詳細取得、発売日でのフィルタリング										
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/25 作成者　									
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.domain.repository;

import java.sql.Date;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.ProductEntity;
import jp.co.kenfurni.staff.infrastructure.mapper.ProductRowMapper;

/**
 * 商品に関するデータベース操作を行うリポジトリクラス。
 * <p>
 * 商品一覧の取得、検索、詳細取得、発売日でのフィルタリングなどの機能を提供する。
 * </p>
 */
@Repository
public class StaffProductRepository {
	
	/** 商品エンティティ用のRowMapper */
	private RowMapper<ProductEntity> productRowMapper = new ProductRowMapper();
	
	/** SpringのJdbcTemplateを使用してDB操作を実行 */
	private JdbcTemplate jdbcTemplate;
	
    /**
     * コンストラクタ。
     *
     * @param jdbcTemplate データベースアクセスを行うための JdbcTemplate インスタンス
     */
	public StaffProductRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	
    /**
     * 指定された大分類カテゴリIDに紐づく商品情報を取得する。
     *
     * @param categoryId 大分類カテゴリID
     * @return 商品情報のリスト（ProductEntity）
     * @throws Exception SQLの実行エラーなどが発生した場合
     */
	public List<ProductEntity> getProductListByCategoryId(String categoryId) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_product WHERE category_id = ?");
		sb.append(" ORDER BY");
		sb.append(" product_id");
		String sql = sb.toString();

		List<ProductEntity> productEntityList = jdbcTemplate.query(sql, productRowMapper, categoryId);

		return productEntityList;
	}
	
    /**
     * 指定された大分類・中分類カテゴリIDに紐づく商品情報を取得する。
     *
     * @param categoryId    大分類カテゴリID
     * @param subcategoryId 中分類カテゴリID
     * @return 商品情報のリスト（ProductEntity）
     * @throws Exception SQLの実行エラーなどが発生した場合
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
	
    /**
     * 商品名の部分一致による商品情報の検索を行う。
     *
     * @param productName 検索対象の商品名（部分一致検索）
     * @return 商品情報のリスト（ProductEntity）
     * @throws Exception SQLの実行エラーなどが発生した場合
     */
	public List<ProductEntity> getProductListByPuroductName(String productName) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_product WHERE product_name LIKE ?");
		sb.append(" ORDER BY");
		sb.append(" product_id");
		String sql = sb.toString();
		
		productName = "%" + productName + "%";

		List<ProductEntity> productEntityList = jdbcTemplate.query(sql, productRowMapper, productName);

		return productEntityList;
	}
	
	/**
	 * 設定した年月日の商品情報を日付順に上位5件取得するメソッド。
	 * 
	 * データベースの `m_product` テーブルから商品情報を取得し、
	 * `RowMapper` を使用して `ProductEntity` のリストとして変換する。
	 * 取得結果は日付順にソートされる。
	 *
	 * @return `ProductEntity` のリスト（カテゴリ情報一覧）
	 * @throws Exception SQLの実行時にエラーが発生した場合
	 */
	public List<ProductEntity> getReleaseProductList(Date month1, Date month2) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_product WHERE product_sale_startday BETWEEN ?");
		sb.append(" AND ?");
		sb.append(" ORDER BY");
		sb.append(" product_sale_startday LIMIT 5");
		String sql = sb.toString();


		List<ProductEntity> productEntityList = jdbcTemplate.query(sql, productRowMapper, month1, month2);

		return productEntityList;
	}
	
    /**
     * 指定した期間内に発売された商品を5件まで取得する。
     *
     * @param month1 開始日（YYYY-MM-DD形式）
     * @param month2 終了日（YYYY-MM-DD形式）
     * @return 発売日順に最大5件のProductEntityリスト
     * @throws Exception SQLの実行エラーなどが発生した場合
     */
	public ProductEntity getProductDetail(String productId) throws Exception{
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_product");
		sb.append(" WHERE");
		sb.append(" product_id = ?");
		String sql = sb.toString();
		
		ProductEntity productEntity = jdbcTemplate.queryForObject(sql, productRowMapper, productId);
		
		return productEntity;
	}
	
    /**
     * 全ての商品情報を取得する。
     *
     * @return 商品情報のリスト（ProductEntity）
     * @throws Exception SQLの実行エラーなどが発生した場合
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
}
