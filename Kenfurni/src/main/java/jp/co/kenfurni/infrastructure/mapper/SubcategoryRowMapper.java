/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<SubcategoryRowMapper>>
 * 概要　　　　　　：テーブルの情報をエンティティにマッピングするクラス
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

import jp.co.kenfurni.domain.entity.SubcategoryEntity;

/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
public class SubcategoryRowMapper implements RowMapper<SubcategoryEntity>{
	/**
	 * {@link ResultSet} から情報を抽出し、{@link SubcategoryEntity} にマッピングします。
	 * 
	 * <p>このメソッドは {@code RowMapper<SubcategoryEntity>} インターフェースの実装であり、
	 * データベースの {@code m_subcategory} テーブルから取得した {@code ResultSet} の各行を
	 * {@code SubcategoryEntity} に変換します。</p>
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理対象の行番号（通常は使用しません）
	 * @return 抽出したカテゴリ情報を格納した {@link SubcategoryEntity} のインスタンス
	 * @throws SQLException SQL処理中にエラーが発生した場合
	 */
	@Override
	public SubcategoryEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
		SubcategoryEntity subcategoryEntity = new SubcategoryEntity();
		
		subcategoryEntity.setCategoryId(rs.getString("category_id"));
		subcategoryEntity.setSubcategoryId(rs.getString("subcategory_id"));
		subcategoryEntity.setSubcategoryName(rs.getString("subcategory_name"));
		subcategoryEntity.setValidFlag(rs.getInt("valid_flag"));
		
		return subcategoryEntity;
	}

}
