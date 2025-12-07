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
 * 変更日・変更者　：2025/06/26 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.staff.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.SubcategoryEntity;


/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
public class SubcategoryRowMapper implements RowMapper<SubcategoryEntity>{
	/**
	 * ResultSetから情報を抽出し、Entityにマッピングするメソッド。
	 * 
	 * `RowMapper<SubcategoryEntity>` を実装し、データベースの `m_subcategory` テーブルから取得した
	 * `ResultSet` を `SubcategoryEntity` に変換する。
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理している行の番号（通常は無視される）
	 * @return `SubcategoryEntity` のインスタンス（抽出したカテゴリ情報を格納）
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
