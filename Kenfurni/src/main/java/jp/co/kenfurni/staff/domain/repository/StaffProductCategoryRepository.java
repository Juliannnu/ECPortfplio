/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductCategoryRepository																			
 * 概要　　　　　　：管理者向けの商品カテゴリーの取得・変換サービス																			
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

import jp.co.kenfurni.staff.domain.entity.CategoryEntity;
import jp.co.kenfurni.staff.infrastructure.mapper.CategoryRowMapper;

/**
 * 商品カテゴリ（大分類）の情報にアクセスするリポジトリクラス。
 *
 * <p>Springの {@link JdbcTemplate} を使用して、<br>
 * データベースの `m_category` テーブルからカテゴリ情報を取得する。</p>
 */
@Repository
public class StaffProductCategoryRepository {
	
	/** カテゴリ情報をマッピングするためのRowMapper */
	private RowMapper<CategoryEntity> categoryRowMapper = new CategoryRowMapper();
	
	/** SQL実行用のJDBCテンプレート */
	private JdbcTemplate jdbcTemplate;
	
    /**
     * StaffProductCategoryRepositoryのコンストラクタ。
     * 
     * @param jdbcTemplate Springの {@link JdbcTemplate}（SQL実行用）
     */
	public StaffProductCategoryRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	
    /**
     * 全ての大分類カテゴリ情報を取得する。
     * 
     * <p>対象テーブル：{@code m_category}<br>
     * 結果はカテゴリID（category_id）で昇順ソートされる。</p>
     *
     * @return カテゴリエンティティのリスト
     * @throws Exception SQL実行時にエラーが発生した場合
     */
	public List<CategoryEntity> getCategoryAllList() throws Exception {

		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_category");
		sb.append(" ORDER BY");
		sb.append(" category_id");
		String sql = sb.toString();

		List<CategoryEntity> categoryEntityList = jdbcTemplate.query(sql, categoryRowMapper);

		return categoryEntityList;
	}
	
}
