/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<CategoryRepository>>
 * 概要　　　　　　：カテゴリテーブルとのデータのやり取りを行うリポジトリクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.domain.entity.CategoryEntity;
import jp.co.kenfurni.infrastructure.mapper.CategoryRowMapper;


/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Repository
public class CategoryRepository {
	
	private RowMapper<CategoryEntity> categoryRowMapper = new CategoryRowMapper();
	private JdbcTemplate jdbcTemplate;
	
	/**
	 * {@code CategoryRepository} のコンストラクタ。
	 *
	 * <p>{@link JdbcTemplate} を依存性注入により受け取り、リポジトリ内で利用可能にします。
	 * これにより、SQL クエリの実行やデータの取得を効率的に行うことができます。</p>
	 *
	 * @param jdbcTemplate データベースアクセスを行うための {@code JdbcTemplate} インスタンス
	 */
	public CategoryRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	
	/**
	 * カテゴリ情報（大分類）をすべて取得します。
	 *
	 * <p>データベースの {@code m_category} テーブルから全カテゴリ情報を取得し、
	 * {@code RowMapper} を用いて {@link CategoryEntity} のリストにマッピングします。
	 * 取得結果はカテゴリID（{@code category_id}）の昇順でソートされます。</p>
	 *
	 * @return {@link CategoryEntity} のリスト（カテゴリ情報一覧）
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
