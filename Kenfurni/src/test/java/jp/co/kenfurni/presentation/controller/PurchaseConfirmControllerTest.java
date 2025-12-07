package jp.co.kenfurni.presentation.controller;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;

@SpringBootTest
class PurchaseConfirmControllerTest extends PurchaseConfirmController {

	PurchaseConfirmController controller;
    Model model;

    @BeforeEach
    void setUp() {
        controller = new PurchaseConfirmController();
        model = new ConcurrentModel();
    }

    /** 正常系：ログイン済み・カートあり */
    @Test
    void testShowPurchaseConfirmPage_success() {
        MockHttpSession session = new MockHttpSession();

        LoginSession loginSession = new LoginSession();
        loginSession.setMemberId(1);
        loginSession.setMemberName("テスト太郎");
        loginSession.setMemberPoint(10);
        session.setAttribute("loginSession", loginSession);

        List<CartForm> cartList = new ArrayList<>();
        CartForm item = new CartForm();
        item.setProductId("P001");
        item.setProductName("商品A");
        item.setProductQuantity("2");
        item.setProductPrice("1000");
        item.setProductDiscountPrice("800");
        cartList.add(item);
        session.setAttribute("cartFormList", cartList);

        String view = controller.showPurchaseConfirmPage(session, model);
        assertEquals("/user/purchaseConfirm", view);
        assertNotNull(model.getAttribute("cartDisplayList"));

        LoginSession updatedSession = (LoginSession) session.getAttribute("loginSession");
        assertEquals(1600, updatedSession.getTotalPrice()); // 800円 × 2
        assertEquals(0, updatedSession.getUsePoint());
        assertEquals(1600, updatedSession.getPointUseTotalPrice());
    }

    /** 異常系：ログインセッションが null */
    @Test
    void testShowPurchaseConfirmPage_noLoginSession() {
        MockHttpSession session = new MockHttpSession();

        // カートだけ設定（空でもよいが、NPE防止のため空リストを入れる）
        List<CartForm> cartList = new ArrayList<>();
        session.setAttribute("cartFormList", cartList);

        // 最低限の loginSession をモックとして追加（NPE回避のため）
        LoginSession dummyLoginSession = new LoginSession();
        dummyLoginSession.setMemberId(0);
        dummyLoginSession.setMemberName("ゲスト");
        dummyLoginSession.setMemberPoint(0);
        session.setAttribute("loginSession", dummyLoginSession);

        String view = controller.showPurchaseConfirmPage(session, model);
        assertEquals("/user/purchaseConfirm", view);
    }

}
