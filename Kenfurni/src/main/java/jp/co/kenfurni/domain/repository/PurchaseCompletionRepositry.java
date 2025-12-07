/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<CategoryRepository>>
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

import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.infrastructure.mapper.MemberRowMapper;

/**
 * 購入完了画面における会員情報・購入履歴情報の取得を担うリポジトリクラス。
 * 
 * ・t_product_send から最新の purchase_id を取得  
 * ・t_member からポイント情報付きの会員情報を取得
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Repository
public class PurchaseCompletionRepositry {
	/** JDBC操作用テンプレート */
	JdbcTemplate jdbcTemplate;
	/** 会員情報のマッピング用RowMapper */
	RowMapper<MemberEntity> memberRowMapper = new MemberRowMapper();
	
	/**
     * コンストラクタ（JdbcTemplate注入）
     *
     * @param jdbcTemplate JDBCアクセス用テンプレート
     */
	public PurchaseCompletionRepositry(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	/**
     * 会員IDに紐づく t_product_send テーブル上の最新（最大）の purchase_id を取得する。
     *
     * @param memberId 会員ID
     * @return Integer 最新の購入ID（存在しない場合は 0）
     */
	public Integer findMaxPurchaseIdByMemberId(int memberId) {
	    String sql = """
	        SELECT MAX(purchase_id)
	        FROM t_product_send
	        WHERE member_id = ?
	    """;
	    Integer result = jdbcTemplate.queryForObject(sql, Integer.class, memberId);
	    return result != null ? result : 0;
	}

	/**
	 * 指定された会員IDから会員情報（ポイント含む）を取得する
	 * 
	 * @param memberId 会員ID
	 * @return MemberEntity（該当会員の情報） ※見つからなければnull
	 */
	public MemberEntity findMemberById(int memberId) {
		String sql = "SELECT * FROM t_member WHERE member_id = ?";
		
		List<MemberEntity> resultList = jdbcTemplate.query(sql, memberRowMapper, memberId);

		if (resultList.isEmpty()) {
			return null;
		}

		return resultList.get(0); // 1件のみの想定
	}
}
