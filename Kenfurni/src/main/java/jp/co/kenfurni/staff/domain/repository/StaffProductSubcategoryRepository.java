/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductSubcategoryRepository																			
 * 概要　　　　　　：管理者向けの商品サブカテゴリーの取得・変換サービス																											
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/25 作成者　									
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.domain.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.SubcategoryEntity;
import jp.co.kenfurni.staff.infrastructure.mapper.SubcategoryRowMapper;

/**
 * 商品の中分類カテゴリ情報を管理・取得するリポジトリクラス。
 * <p>
 * 指定された大分類に紐づく中分類（サブカテゴリ）の一覧を取得する機能を提供。
 * </p>
 */
@Repository
public class StaffProductSubcategoryRepository {
	
	/** サブカテゴリ情報のマッピングに使用される RowMapper */
	private RowMapper<SubcategoryEntity> subcategoryRowMapper = new SubcategoryRowMapper();
	
	/** Springが提供するJDBCテンプレートを用いてDB接続 */
	private JdbcTemplate jdbcTemplate;
	
    /**
     * コンストラクタ：JdbcTemplateのインスタンスを注入。
     *
     * @param jdbcTemplate データベースアクセスに使用するJdbcTemplate
     */
	public StaffProductSubcategoryRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	
    /**
     * 指定された大分類IDに紐づく中分類カテゴリ情報をすべて取得する。
     * 
     * <p>
     * `m_subcategory` テーブルから、指定した大分類ID（category_id）に紐づく
     * サブカテゴリ情報を取得し、subcategory_id順でソートして返却する。
     * </p>
     *
     * @param categoryId 取得対象となる大分類カテゴリのID
     * @return 中分類カテゴリ情報のリスト（SubcategoryEntity）
     * @throws Exception SQLの実行時にエラーが発生した場合
     */
	public List<SubcategoryEntity> getSubcategoryList(String categoryId) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_subcategory WHERE category_id = ?");
		sb.append(" ORDER BY");
		sb.append(" subcategory_id");
		String sql = sb.toString();

		List<SubcategoryEntity> subcategoryEntityList = jdbcTemplate.query(sql, subcategoryRowMapper, categoryId);

		return subcategoryEntityList;
	}
}
