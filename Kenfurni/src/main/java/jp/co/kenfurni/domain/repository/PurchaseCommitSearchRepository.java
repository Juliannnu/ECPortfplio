/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCommitSearchRepository
 * 概要　　　　　　：購入確定処理において、会員情報を取得するリポジトリクラス
 *                 ・クレジット情報、支払方法などを含む会員情報の取得に使用
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.infrastructure.mapper.MemberRowMapper;

/**
 * 会員情報を取得するためのリポジトリクラス。
 * 支払方法やクレジットカード情報などを含む詳細情報を返す。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Repository
public class PurchaseCommitSearchRepository {
	private final JdbcTemplate jdbcTemplate;
    private final RowMapper<MemberEntity> memberMapper = new MemberRowMapper();

    public PurchaseCommitSearchRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 会員IDをもとに、支払方法・クレジット情報などを含む会員情報を取得する
     * @param memberId 会員ID
     * @return MemberEntity（該当なしなら null）
     */
    public MemberEntity findMemberById(int memberId) {
        String sql = """
            SELECT
                member_id,
                member_payment,
                member_mail,
                member_name,
                member_kana,
                member_post,
                member_address,
                member_phone,
                member_birthday,
                credit_type,
                credit_number,
                credit_name,
                credit_security_number,
                member_password,
                member_point,
                signup_day,
                withdrawal_day,
                comment,
                valid_flag
            FROM t_member
            WHERE member_id = ?
        """;

        try {
            return jdbcTemplate.queryForObject(sql, memberMapper, memberId);
        } catch (Exception e) {
            // 見つからなかった場合などに null を返す（ログに出してもOK）
        	System.out.println("[WARN] 会員情報の取得に失敗しました: " + e.getMessage());
            return null;
        }
    }
}
