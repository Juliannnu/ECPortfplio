/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<MemberHistoryProductListRowMapper>>
 * 概要　　　　　　：テーブルの情報をエンティティにマッピングするクラス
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

import jp.co.kenfurni.staff.domain.entity.MemberHistoryProductListEntity;

public class MemberHistoryProductListRowMapper implements RowMapper<MemberHistoryProductListEntity> {
	
	/**
	 * ResultSetからカテゴリ情報を抽出し、MemberHistoryProductListEntityにマッピングするメソッド。
	 * 
	 * `RowMapper<MemberHistoryProductListEntity>` を実装し、データベースの `t_member_history_product_list` テーブルから取得した
	 * `ResultSet` を `MemberHistoryProductListEntity` に変換する。
	 *
	 * @param rs データベースクエリの結果セット
	 * @param rowNum 処理している行の番号
	 * @return `MemberHistoryProductListEntity` のインスタンス
	 * @throws SQLException SQL処理中にエラーが発生した場合
	 */
	
	@Override
	public MemberHistoryProductListEntity mapRow(ResultSet rs, int rowNum) throws SQLException{
		
		MemberHistoryProductListEntity memberHistoryProductListEntity = new MemberHistoryProductListEntity();
		
		memberHistoryProductListEntity.setPurchaseId(rs.getInt("purchase_id"));
		memberHistoryProductListEntity.setPurchaseIdNumber(rs.getInt("purchase_id_number"));
		memberHistoryProductListEntity.setProductId(rs.getString("product_id"));
		memberHistoryProductListEntity.setProductPurchasePrice(rs.getInt("product_purchase_price"));
		memberHistoryProductListEntity.setPurchaseQuantity(rs.getInt("purchase_quantity"));
		
		return memberHistoryProductListEntity;
	}
}
