/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<SubcategoryRepository>>
 * 概要　　　　　　：テーブルとのデータのやり取りを行うリポジトリクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.domain.entity.SubcategoryEntity;
import jp.co.kenfurni.infrastructure.mapper.SubcategoryRowMapper;


/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Repository
public class SubcategoryRepository {
	
	private RowMapper<SubcategoryEntity> subcategoryRowMapper = new SubcategoryRowMapper();
	private JdbcTemplate jdbcTemplate;
	
	/**
	 * {@code SubcategoryRepository} のコンストラクタ。
	 *
	 * <p>{@link JdbcTemplate} を依存性注入により受け取り、
	 * リポジトリ内でのデータベース操作に利用可能にします。
	 * これにより、SQLクエリの実行やデータ取得を効率的に行えます。</p>
	 *
	 * @param jdbcTemplate データベースアクセス用の {@code JdbcTemplate} インスタンス
	 */
	public SubcategoryRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	
	/**
	 * 指定した大分類IDに紐づく中分類のカテゴリ情報をすべて取得します。
	 *
	 * <p>データベースの {@code m_subcategory} テーブルから該当する中分類情報を取得し、
	 * {@code RowMapper} を使用して {@link SubcategoryEntity} のリストにマッピングします。
	 * 取得結果は中分類ID（{@code subcategory_id}）の昇順でソートされます。</p>
	 *
	 * @param categoryId 大分類のカテゴリID
	 * @return {@link SubcategoryEntity} のリスト（中分類カテゴリ情報一覧）
	 * @throws Exception SQL実行時にエラーが発生した場合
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
