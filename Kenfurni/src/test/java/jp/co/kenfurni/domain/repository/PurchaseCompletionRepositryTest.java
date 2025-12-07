package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import jp.co.kenfurni.domain.entity.MemberEntity;
@SpringBootTest
class PurchaseCompletionRepositryTest extends PurchaseCompletionRepositry {
	
	@Autowired
	public PurchaseCompletionRepositryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	/**
     * 正常系テスト：存在する会員IDで最大購入IDを取得
     */
    @Test
    void testFindMaxPurchaseIdByMemberId_1() {
        int memberId = 1;
        int result = findMaxPurchaseIdByMemberId(memberId);

        System.out.println("取得した最大購入ID: " + result);
        assertTrue(result >= 0); // 0または正のID
    }

    /**
     * 異常系テスト：存在しない会員IDで最大購入IDを取得（0を返すこと）
     */
    @Test
    void testFindMaxPurchaseIdByMemberId_2() {
        int invalidMemberId = -1;
        int result = findMaxPurchaseIdByMemberId(invalidMemberId);

        assertEquals(0, result, "存在しない会員IDでは0を返すこと");
    }

    /**
     * 正常系テスト：存在する会員IDで会員情報を取得
     */
    @Test
    void testFindMemberById_1() {
        int memberId = 1;
        MemberEntity member = findMemberById(memberId);

        assertNotNull(member, "会員情報が取得できること");
        System.out.println("会員名: " + member.getMemberName());
    }

    /**
     * 異常系テスト：存在しない会員IDでnullが返ること
     */
    @Test
    void testFindMemberById_2() {
        int invalidId = -1;
        MemberEntity member = findMemberById(invalidId);

        assertNull(member, "存在しない会員IDではnullを返すこと");
    }
}
