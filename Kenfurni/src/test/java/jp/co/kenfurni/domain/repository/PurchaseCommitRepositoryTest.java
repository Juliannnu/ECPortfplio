package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
class PurchaseCommitRepositoryTest extends PurchaseCommitRepository {
	@Autowired
	public PurchaseCommitRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}
	
	/**
     * 正常系：ポイントの使用と加算が正しく行われるかを確認
     */
    @Test
    void testUpdateMemberPointWithUse_success() {
        int memberId = 1;
        int usedPoint = 200;
        int addPoint = 50;

        // 1. 事前のポイント取得
        Integer beforePoint = jdbcTemplate.queryForObject(
                "SELECT member_point FROM t_member WHERE member_id = ?", Integer.class, memberId);
        assertNotNull(beforePoint, "事前ポイントが取得できていること");

        // 2. ポイント更新処理を実行
        updateMemberPointWithUse(memberId, usedPoint, addPoint);

        // 3. 更新後のポイント取得
        Integer afterPoint = jdbcTemplate.queryForObject(
                "SELECT member_point FROM t_member WHERE member_id = ?", Integer.class, memberId);
        assertNotNull(afterPoint, "更新後ポイントが取得できていること");

        // 4. 差分検証：after = before - used + add
        int expected = beforePoint - usedPoint + addPoint;
        assertEquals(expected, afterPoint, "ポイントが正しく更新されていること");

        System.out.println("Before: " + beforePoint + ", After: " + afterPoint);
    }

}
