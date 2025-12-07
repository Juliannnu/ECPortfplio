/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<EarningsRowMapper>>
 * 概要　　　　　　：テーブルの情報をエンティティにマッピングするクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　瀬浪　ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.staff.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.EarningsEntity;

public class EarningsRowMapper implements RowMapper<EarningsEntity> {
	
	@Override
	
	/**
	 * ResultSetからカテゴリ情報を抽出し、EarningsEntityにマッピングするメソッド。
	 * 
	 * `RowMapper<EarningsEntity>` を実装し、データベースの `t_earnings` テーブルから取得した
	 * `ResultSet` を `EarningsEntity` に変換する。
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理している行の番号
	 * @return `EarningsEntity` のインスタンス
	 * @throws SQLException SQL処理中にエラーが発生した場合
	 */
	
	public EarningsEntity mapRow(ResultSet rs,int rowNum)throws SQLException{
		
		EarningsEntity earningsEntity = new EarningsEntity();
		
		earningsEntity.setYear(rs.getInt("year"));
		earningsEntity.setCategoryId(rs.getInt("category_id"));
		earningsEntity.setSubcategoryId(rs.getInt("subcategory_id"));
		earningsEntity.setProductId(rs.getString("product_id"));

		earningsEntity.setSalesCount01(rs.getInt("sales_count_01"));
		earningsEntity.setSalesAmount01(rs.getInt("sales_amount_01"));
		earningsEntity.setSalesCount02(rs.getInt("sales_count_02"));
		earningsEntity.setSalesAmount02(rs.getInt("sales_amount_02"));
		earningsEntity.setSalesCount03(rs.getInt("sales_count_03"));
		earningsEntity.setSalesAmount03(rs.getInt("sales_amount_03"));
		earningsEntity.setSalesCount04(rs.getInt("sales_count_04"));
		earningsEntity.setSalesAmount04(rs.getInt("sales_amount_04"));
		earningsEntity.setSalesCount05(rs.getInt("sales_count_05"));
		earningsEntity.setSalesAmount05(rs.getInt("sales_amount_05"));
		earningsEntity.setSalesCount06(rs.getInt("sales_count_06"));
		earningsEntity.setSalesAmount06(rs.getInt("sales_amount_06"));
		earningsEntity.setSalesCount07(rs.getInt("sales_count_07"));
		earningsEntity.setSalesAmount07(rs.getInt("sales_amount_07"));
		earningsEntity.setSalesCount08(rs.getInt("sales_count_08"));
		earningsEntity.setSalesAmount08(rs.getInt("sales_amount_08"));
		earningsEntity.setSalesCount09(rs.getInt("sales_count_09"));
		earningsEntity.setSalesAmount09(rs.getInt("sales_amount_09"));
		earningsEntity.setSalesCount10(rs.getInt("sales_count_10"));
		earningsEntity.setSalesAmount10(rs.getInt("sales_amount_10"));
		earningsEntity.setSalesCount11(rs.getInt("sales_count_11"));
		earningsEntity.setSalesAmount11(rs.getInt("sales_amount_11"));
		earningsEntity.setSalesCount12(rs.getInt("sales_count_12"));
		earningsEntity.setSalesAmount12(rs.getInt("sales_amount_12"));
		
		return earningsEntity;
	}
}
