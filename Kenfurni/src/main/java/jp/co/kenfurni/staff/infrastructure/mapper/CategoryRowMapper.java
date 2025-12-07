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
 * 変更日・変更者　：2025/06/26 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.staff.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.CategoryEntity;

/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
public class CategoryRowMapper implements RowMapper<CategoryEntity>{
	/**
	 * ResultSetの1行分のデータをCategoryEntityにマッピングする。
	 * 
	 * データベースの `m_category` テーブルから取得した結果セットの各行を、
	 * カテゴリエンティティに変換するための `RowMapper<CategoryEntity>` 実装。
	 *
	 * @param rs 結果セット（ResultSet）オブジェクト
	 * @param rowNum 現在処理中の行番号（通常は使用しない）
	 * @return 結果セットの行データをマッピングしたCategoryEntityオブジェクト
	 * @throws SQLException 結果セットの取得時にエラーが発生した場合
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
