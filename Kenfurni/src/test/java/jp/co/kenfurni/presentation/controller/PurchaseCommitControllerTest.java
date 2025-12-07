package jp.co.kenfurni.presentation.controller;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import jp.co.kenfurni.application.service.PurchaseCommitFlowService;
import jp.co.kenfurni.application.service.PurchaseCommitProductService;
import jp.co.kenfurni.application.service.PurchaseCommitSearchService;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.MemberForm;

@SpringBootTest
class PurchaseCommitControllerTest {

    @Autowired
    PurchaseCommitSearchService purchaseCommitSearchService;

    @Autowired
    PurchaseCommitProductService purchaseCommitProductService;

    @Autowired
    PurchaseCommitFlowService purchaseCommitFlowService;

    PurchaseCommitController controller;
    Model model;

    @BeforeEach
    void setUp() {
        model = new ConcurrentModel();
        controller = new PurchaseCommitController(purchaseCommitSearchService, purchaseCommitProductService, purchaseCommitFlowService);
    }

    /** 正常系：ログイン済・カートあり */
    @Test
    void testToPurchaseConfirm_success() throws Exception {
        MockHttpSession session = new MockHttpSession();
        LoginSession loginSession = new LoginSession();
        loginSession.setMemberId(1);

        List<CartForm> cartList = new ArrayList<>();
        CartForm cart = new CartForm();
        cart.setProductId("P001");
        cart.setProductName("商品名");
        cart.setProductQuantity("2");
        cart.setProductPrice("1000");
        cart.setProductDiscountPrice("800");
        cartList.add(cart);

        session.setAttribute("loginSession", loginSession);
        session.setAttribute("cartFormList", cartList);

        // 🔽 このServiceだけは Mockitoでモックする必要があるので、MockBeanにした方が良い
        MemberForm memberForm = new MemberForm();
        memberForm.setMemberId("1");

        // ここをMockBeanで定義した場合のみ使える
        // when(purchaseCommitSearchService.getPaymentInfo(1)).thenReturn(memberForm);

        // ここではテスト時に確実な返却値を用意する必要がある
        // モックがない場合、事前にDBに会員ID=1のデータが必要

        String view = controller.toPurchaseConfirm(model, session);

        assertEquals("user/purchaseCommit", view);
        assertTrue(model.containsAttribute("purchaseWrapperForm"));
        assertTrue(model.containsAttribute("loginSession"));
    }

    /** 異常系：ログインセッションなし */
    @Test
    void testToPurchaseConfirm_noLogin() throws Exception {
        MockHttpSession session = new MockHttpSession();
        // ログインセッションは入れない（＝null想定）
        String view = controller.toPurchaseConfirm(model, session);
        assertEquals("redirect:/login", view);
    }

    /** 異常系：カートが空 */
    @Test
    void testToPurchaseConfirm_emptyCart() throws Exception {
        MockHttpSession session = new MockHttpSession();

        LoginSession loginSession = new LoginSession();
        loginSession.setMemberId(1);

        session.setAttribute("loginSession", loginSession);
        session.setAttribute("cartFormList", new ArrayList<CartForm>()); // 空カート

        String view = controller.toPurchaseConfirm(model, session);
        assertEquals("redirect:/top", view);
    }
}
