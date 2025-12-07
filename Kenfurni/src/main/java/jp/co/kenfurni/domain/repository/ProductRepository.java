/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：ProductRepository
 * 概要　　　　　　：テーブルとのデータのやり取りを行うリポジトリクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　瀬浪ゆりあ、
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.repository;

import java.sql.Date;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.domain.entity.ProductEntity;
import jp.co.kenfurni.infrastructure.mapper.ProductRowMapper;


/**
 * 商品情報に関するデータアクセス処理を担当するリポジトリクラス。
 * 
 * <p>Springの {@link JdbcTemplate} を使用し、<br>
 * 商品マスタ（m_product）テーブルからのデータ取得を提供します。</p>
 */
@Repository
public class ProductRepository {
	
	/** 商品情報の行マッピング処理を行うRowMapper */
	private RowMapper<ProductEntity> productRowMapper = new ProductRowMapper();
	
	/** JDBCによるSQL実行を行うためのテンプレート */
	private JdbcTemplate jdbcTemplate;
	
	/**
	 * ProductRepositoryのコンストラクタ。
	 * 
	 * `JdbcTemplate` を依存性注入し、リポジトリクラス内で利用可能にする。
	 * `JdbcTemplate` を使用することで、SQLクエリの実行やデータ取得を簡単に行うことができる。
	 *
	 * @param jdbcTemplate データベースアクセスを行うための `JdbcTemplate` インスタンス
	 */
	public ProductRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	
	/**
	 * 選択した大分類IDに紐づく商品情報をすべて取得するメソッド。
	 * 
	 * データベースの `m_product` テーブルから全カテゴリ情報を取得し、
	 * `RowMapper` を使用して `ProductEntity` のリストとして変換する。
	 * 取得結果は商品ID順にソートされる。
	 *
	 * @return `ProductEntity` のリスト（カテゴリ情報一覧）
	 * @throws Exception SQLの実行時にエラーが発生した場合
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
	 * 選択した中分類IDに紐づく商品情報をすべて取得するメソッド。
	 * 
	 * データベースの `m_product` テーブルから商品情報を取得し、
	 * `RowMapper` を使用して `ProductEntity` のリストとして変換する。
	 * 取得結果は商品ID順にソートされる。
	 *
	 * @return `ProductEntity` のリスト（カテゴリ情報一覧）
	 * @throws Exception SQLの実行時にエラーが発生した場合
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
	 * 入力した商品名に紐づく商品情報をすべて取得するメソッド。
	 * 
	 * データベースの `m_product` テーブルから商品情報を取得し、
	 * `RowMapper` を使用して `ProductEntity` のリストとして変換する。
	 * 取得結果は商品ID順にソートされる。
	 *
	 * @return `ProductEntity` のリスト（カテゴリ情報一覧）
	 * @throws Exception SQLの実行時にエラーが発生した場合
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
	 * 入力した商品IDに紐づく商品情報をすべて取得するメソッド。
	 * 
	 * データベースの `m_product` テーブルから商品情報を取得し、
	 * `RowMapper` を使用して `ProductEntity` のリストとして変換する。
	 * 取得結果は商品ID順にソートされる。
	 *
	 * @return `ProductEntity` のリスト（カテゴリ情報一覧）
	 * @throws Exception SQLの実行時にエラーが発生した場合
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
	

}
