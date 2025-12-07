package jp.co.kenfurni.domain.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import jp.co.kenfurni.domain.entity.MemberEntity;
@SpringBootTest
class PurchaseCommitSearchRepositoryTest extends PurchaseCommitSearchRepository {

	@Autowired
	public PurchaseCommitSearchRepositoryTest(JdbcTemplate jdbcTemplate) {
		super(jdbcTemplate);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Test
	void testFindMemberById_1() {
		int memberId = 1;
		MemberEntity member = findMemberById(memberId);
		assertNotNull(member,"会員情報の取得の成功");
		assertEquals("菅原綾",member.getMemberName());
		assertEquals("123", member.getCreditSecurityNumber());
	}
	
	@Test
	void testFindMemberById_2() {
		MemberEntity member = findMemberById(0);
		assertNull(member,"存在しない会員です");
	}

}
