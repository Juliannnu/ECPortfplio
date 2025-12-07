package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
class PurchaseCommitSendRepositoryTest extends PurchaseCommitSendRepository {
	@Autowired
	public PurchaseCommitSendRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testInsertSendInfo_fail_invalidMemberId() {
	    int invalidMemberId = -9999; // 実在しないID
	    int testPurchaseId = 9999;
	    String productId = "0201-000001"; // 存在していれば何でもOK
	    int quantity = 1;
	    String payment = "1";
	    String designation = "1";
	    String scheduleDay = null;
	    LocalDate today = LocalDate.now();

	    Exception exception = assertThrows(Exception.class, () -> {
	        insertSendInfo(
	            testPurchaseId,
	            1,
	            invalidMemberId,
	            productId,
	            quantity,
	            payment,
	            designation,
	            scheduleDay,
	            today
	        );
	    });

	    System.out.println("[失敗テスト] 期待どおりの例外: " + exception.getMessage());
	}

}
