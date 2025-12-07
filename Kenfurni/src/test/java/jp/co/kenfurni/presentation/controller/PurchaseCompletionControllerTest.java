package jp.co.kenfurni.presentation.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import jp.co.kenfurni.application.service.PurchaseCompletionService;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.MemberForm;

@SpringBootTest
class PurchaseCompletionControllerTest extends PurchaseCompletionController {

	@Autowired
	public PurchaseCompletionControllerTest(PurchaseCompletionService purchaseCompletionService) {
		super(purchaseCompletionService);
		// TODO 自動生成されたコンストラクター・スタブ
	}
	private PurchaseCompletionController controller;
    private Model model;
    @BeforeEach
    void setUp() {
        purchaseCompletionService = mock(PurchaseCompletionService.class);
        controller = new PurchaseCompletionController(purchaseCompletionService);
        model = new ConcurrentModel();
    }

    /** 正常系：すべてのセッション情報が揃っている場合 */
    @Test
    void testShowThanksPage_success() {
        MockHttpSession session = new MockHttpSession();

        // セッション設定
        LoginSession loginSession = new LoginSession();
        loginSession.setMemberId(1);
        loginSession.setMemberPoint(50);
        session.setAttribute("loginSession", loginSession);

        List<CartForm> cartList = new ArrayList<>();
        CartForm item = new CartForm();
        item.setProductId("001");
        item.setProductName("商品A");
        item.setProductQuantity("2");
        item.setProductPrice("1000");
        item.setProductDiscountPrice("900");
        cartList.add(item);
        session.setAttribute("cartFormList", cartList);

        session.setAttribute("addPoint", 10);
        session.setAttribute("totalAmount", 1800);
        session.setAttribute("purchaseId", 999);

        // サービスの戻り値モック
        when(purchaseCompletionService.getMaxPurchaseId(1)).thenReturn(999);
        MemberForm refreshed = new MemberForm();
        refreshed.setMemberPoint("100");
        when(purchaseCompletionService.getMemberFormById(1)).thenReturn(refreshed);

        String view = controller.showThanksPage(model, session);

        assertEquals("user/purchaseCompletion", view);
        assertEquals("999", model.getAttribute("purchaseId").toString());
        assertEquals("10", model.getAttribute("addPoint"));
        assertEquals("1800", model.getAttribute("totalAmount"));
        assertNotNull(model.getAttribute("cartFormList"));

        // cartFormListがセッションから削除されていることを確認
        assertNull(session.getAttribute("cartFormList"));
    }

    /** 異常系：loginSession が null の場合 */
    @Test
    void testShowThanksPage_noLoginSession() {
        MockHttpSession session = new MockHttpSession();
        String view = controller.showThanksPage(model, session);
        assertEquals("user/purchaseCompletion", view);
        assertNull(model.getAttribute("purchaseId"));  // purchaseId など未設定であること
    }

    /** 異常系：cartFormList が null の場合 */
    @Test
    void testShowThanksPage_cartFormListNull() {
        MockHttpSession session = new MockHttpSession();
        LoginSession loginSession = new LoginSession();
        loginSession.setMemberId(2);
        session.setAttribute("loginSession", loginSession);

        // cartFormList なし
        when(purchaseCompletionService.getMaxPurchaseId(2)).thenReturn(999);
        MemberForm refreshed = new MemberForm();
        refreshed.setMemberPoint("200");
        when(purchaseCompletionService.getMemberFormById(2)).thenReturn(refreshed);

        String view = controller.showThanksPage(model, session);

        assertEquals("user/purchaseCompletion", view);
        assertEquals("購入情報が見つかりませんでした。", model.getAttribute("message"));
    }

}
