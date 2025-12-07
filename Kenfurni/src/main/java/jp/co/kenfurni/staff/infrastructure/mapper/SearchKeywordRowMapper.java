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
 * 変更日・変更者　：2025/06/09 
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */
package jp.co.kenfurni.staff.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.SearchKeywordEntity;

public class SearchKeywordRowMapper implements RowMapper<SearchKeywordEntity>{
	/**
	 * ResultSetからカテゴリ情報を抽出し、SearchKeywordEntityにマッピングするメソッド。
	 * 
	 * `RowMapper<SearchKeywordEntity>` を実装し、データベースの `t_search_keyward` テーブルから取得した
	 * `ResultSet` を `SearchKeywordEntity` に変換する。
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理している行の番号
	 * @return `SearchKeywordEntity` のインスタンス
	 * @throws SQLException SQL処理中にエラーが発生した場合
	 */
	@Override
	public SearchKeywordEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
		SearchKeywordEntity searchKeywordEntity = new SearchKeywordEntity();
		
		searchKeywordEntity.setMemberId(rs.getInt("member_id"));
		searchKeywordEntity.setSearchDay(rs.getTimestamp("search_day"));
		searchKeywordEntity.setKeyword(rs.getString("keyword"));
		
		return searchKeywordEntity;
	}

}
