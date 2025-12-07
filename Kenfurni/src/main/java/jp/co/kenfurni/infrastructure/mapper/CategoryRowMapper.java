/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<CategoryRowMapper>>
 * 概要　　　　　　：カテゴリテーブルの情報をカテゴリエンティティにマッピングするクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.domain.entity.CategoryEntity;

/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
public class CategoryRowMapper implements RowMapper<CategoryEntity>{
	/**
	 * {@link ResultSet} からカテゴリ情報を抽出し、{@link CategoryEntity} にマッピングします。
	 *
	 * <p>このメソッドは {@code RowMapper<CategoryEntity>} インターフェースの実装であり、
	 * データベースの {@code m_category} テーブルから取得した {@code ResultSet} の各行を
	 * {@code CategoryEntity} に変換します。</p>
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理対象の行番号（通常は使用しません）
	 * @return 抽出したカテゴリ情報を格納した {@link CategoryEntity} のインスタンス
	 * @throws SQLException SQL処理中にエラーが発生した場合
	 */
	@Override
	public CategoryEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
		CategoryEntity categoryEntity = new CategoryEntity();
		
		categoryEntity.setCategoryId(rs.getString("category_id"));
		categoryEntity.setCategoryName(rs.getString("category_name"));
		categoryEntity.setValidFlag(rs.getInt("valid_flag"));
		
		return categoryEntity;
	}

}
