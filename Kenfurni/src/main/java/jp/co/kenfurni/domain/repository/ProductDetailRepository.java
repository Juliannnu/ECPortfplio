/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：ProductDetailRepository																			
 * 概要　　　　　　：カテゴリ・サブカテゴリを扱うリポジトリ																				
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/13 作成者　											
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.domain.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.domain.entity.CategoryEntity;
import jp.co.kenfurni.domain.entity.SubcategoryEntity;
import jp.co.kenfurni.infrastructure.mapper.CategoryRowMapper;
import jp.co.kenfurni.infrastructure.mapper.SubcategoryRowMapper;

/**
 * 商品詳細画面に関連するカテゴリ・サブカテゴリ情報をデータベースから取得するリポジトリクラス。
 * 
 * <p>
 * JDBCを使用して、カテゴリおよびサブカテゴリのマスタ情報を取得します。
 * </p>
 * 
 * @author <<作成者(PCアカウント名)>>
 * @version 1.0.0
 */
@Repository
public class ProductDetailRepository {

	/** カテゴリ用のRowMapper */
	private RowMapper<CategoryEntity> categoryRowMapper = new CategoryRowMapper();

	/** サブカテゴリ用のRowMapper */
	private RowMapper<SubcategoryEntity> subcategoryRowMapper = new SubcategoryRowMapper();

	/** Spring JDBCのテンプレート */
	private JdbcTemplate jdbcTemplate;

	/**
	 * コンストラクタ
	 * 
	 * @param jdbcTemplate JDBC操作を行うためのJdbcTemplate
	 */
	public ProductDetailRepository(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	/**
	 * カテゴリマスタの一覧を取得する。
	 * 
	 * @return カテゴリエンティティのリスト
	 * @throws Exception SQL実行時にエラーが発生した場合
	 */	
	public List<CategoryEntity> getCategoryList() throws Exception {

		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_category");
		sb.append(" ORDER BY");
		sb.append(" category_id");
		String sql = sb.toString();

		List<CategoryEntity> categoryEntityList = jdbcTemplate.query(sql, categoryRowMapper);

		return categoryEntityList;
	}


	/**
	 * サブカテゴリマスタの一覧を取得する。
	 * 
	 * @return サブカテゴリエンティティのリスト
	 * @throws Exception SQL実行時にエラーが発生した場合
	 */
	public List<SubcategoryEntity> getSubcategoryList() throws Exception {

		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_subcategory");
		sb.append(" ORDER BY");
		sb.append(" subcategory_id");
		String sql = sb.toString();

		List<SubcategoryEntity> subcategoryEntityList = jdbcTemplate.query(sql, subcategoryRowMapper);

		return subcategoryEntityList;
	}

}
