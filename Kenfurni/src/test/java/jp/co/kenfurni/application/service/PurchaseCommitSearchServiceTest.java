package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.domain.repository.PurchaseCommitSearchRepository;
import jp.co.kenfurni.presentation.form.MemberForm;

@SpringBootTest
class PurchaseCommitSearchServiceTest extends PurchaseCommitSearchService {

	@Autowired
	public PurchaseCommitSearchServiceTest(PurchaseCommitSearchRepository purchaseCommitSearchRepository,
			ModelMapper modelMapper) {
		super(purchaseCommitSearchRepository, modelMapper);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	/**
     * 正常系テスト：会員情報が取得できることを確認
     */
    @Test
    void testGetPaymentInfo_1() {
        PurchaseCommitSearchService service = new PurchaseCommitSearchService(purchaseCommitSearchRepository, modelMapper);

        MemberForm form = service.getPaymentInfo(1);

        assertNotNull(form);
        assertEquals("1", form.getMemberId());
        assertEquals("1", form.getMemberPayment()); // クレジットカード
        assertEquals("1", form.getCreditType());
        assertEquals("1234567890", form.getCreditNumber());
        assertEquals("AYA SUGAWARA", form.getCreditName());
        assertEquals("", form.getCreditSecurityNumber()); 
    }

    /**
     * 異常系テスト：存在しない会員IDを指定した場合、nullが返る
     */
    @Test
    void testGetPaymentInfo_2() {
        PurchaseCommitSearchService service = new PurchaseCommitSearchService(purchaseCommitSearchRepository, modelMapper);

        MemberForm form = service.getPaymentInfo(9999); // 存在しないID
        assertNull(form);
    }

    /**
     * 正常系テスト：セキュリティ番号が一致する場合、trueが返る
     */
    @Test
    void testVerifySecurityNumber_1() {
        PurchaseCommitSearchService service = new PurchaseCommitSearchService(purchaseCommitSearchRepository, modelMapper);

        boolean result = service.verifySecurityNumber(1, "123"); // 事前にDBに登録されている想定
        assertTrue(result);
    }

    /**
     * 異常系テスト：セキュリティ番号が一致しない場合、falseが返る
     */
    @Test
    void testVerifySecurityNumber_2() {
        PurchaseCommitSearchService service = new PurchaseCommitSearchService(purchaseCommitSearchRepository, modelMapper);

        boolean result = service.verifySecurityNumber(1, "000");
        assertFalse(result);
    }

    /**
     * 異常系テスト：nullを渡した場合、falseが返る
     */
    @Test
    void testVerifySecurityNumber_3() {
        PurchaseCommitSearchService service = new PurchaseCommitSearchService(purchaseCommitSearchRepository, modelMapper);

        boolean result = service.verifySecurityNumber(1, null);
        assertFalse(result);
    }

    /**
     * 異常系テスト：会員IDが存在しない場合、falseが返る
     */
    @Test
    void testVerifySecurityNumber_4() {
        PurchaseCommitSearchService service = new PurchaseCommitSearchService(purchaseCommitSearchRepository, modelMapper);

        boolean result = service.verifySecurityNumber(9999, "999");
        assertFalse(result);
    }
}
