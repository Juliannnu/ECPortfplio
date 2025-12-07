/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCommitRepository
 * 概要　　　　　　：購入確定処理における、会員ポイント更新リポジトリ
 *                 ・使用ポイントの減算と加算ポイントの反映を行う
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * 会員ポイントの更新処理を担当するリポジトリクラス。
 * 使用ポイントの減算および購入による加算ポイントの更新を行う。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Repository
public class PurchaseCommitRepository {
    JdbcTemplate jdbcTemplate;

    public PurchaseCommitRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 使用ポイントを減算し、加算ポイントを追加する
     * @param memberId 会員ID
     * @param usedPoint 使用ポイント
     * @param addPoint 加算ポイント
     */
	    public void updateMemberPointWithUse(int memberId, int usedPoint, int addPoint) {
	    String sql = """
	        UPDATE t_member
	        SET member_point = member_point - ? + ?
	        WHERE member_id = ?
	    """;
	    jdbcTemplate.update(sql, usedPoint, addPoint, memberId);
	}
    
}
