package jp.co.kenfurni.presentation.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;

class CartControllerTest {

    private CartController cartController;
    private HttpSession session;
    private Model model;

    @BeforeEach
    void setUp() {
        cartController = new CartController();
        session = mock(HttpSession.class);
        model = new ExtendedModelMap();
    }

	
	@Test
	void testToCart_1() {
	    // モックのLoginSessionを用意
	    LoginSession loginSession = new LoginSession();
	    loginSession.setMemberId(1);
	
	    // カートリストの作成
	    List<CartForm> cartList = new ArrayList<>();
	    CartForm cartForm = new CartForm();
	    cartForm.setProductId("001");
	    cartForm.setProductQuantity("2");
	    cartList.add(cartForm);
	
	    // sessionの振る舞いを定義
	    when(session.getAttribute("loginSession")).thenReturn(loginSession);
	    when(session.getAttribute("cartFormList")).thenReturn(cartList);
	
	    // メソッド実行
	    String viewName = cartController.toCart(model, session);
	
	    // 結果検証
	    assertEquals("user/cart", viewName);
	    assertTrue(model.containsAttribute("LoginSession"));
	    assertTrue(model.containsAttribute("cartFormList"));
	    assertNull(model.getAttribute("message"));  // エラーメッセージなし
	}
	
	    
	@Test
	void testRemoveCart_2() {
	    // モックのLoginSessionを用意（ログイン済み）
	    LoginSession loginSession = new LoginSession();
	    loginSession.setMemberId(1);
	
	    // カートリストに2つの商品を追加
	    List<CartForm> cartList = new ArrayList<>();
	    CartForm item1 = new CartForm();
	    item1.setProductId("001");
	    item1.setProductQuantity("1");
	    CartForm item2 = new CartForm();
	    item2.setProductId("002");
	    item2.setProductQuantity("2");
	    cartList.add(item1);
	    cartList.add(item2);
	
	    // セッションの振る舞いを定義
	    when(session.getAttribute("loginSession")).thenReturn(loginSession);
	    when(session.getAttribute("cartFormList")).thenReturn(cartList);
	
	    // 削除したいproductId
	    String productIdToRemove = "001";
	
	    // メソッド呼び出し
	    String viewName = cartController.removeCart(productIdToRemove, model, session);
	
	    // 期待値チェック
	    assertEquals("user/cart", viewName);
	
	    // カートからproductId "001" が削除されていること
	    List<CartForm> updatedCartList = (List<CartForm>) model.getAttribute("cartFormList");
	    assertNotNull(updatedCartList);
	    assertEquals(1, updatedCartList.size());
	    assertEquals("002", updatedCartList.get(0).getProductId());
	
	    // ログイン情報がmodelにセットされていること
	    assertTrue(model.containsAttribute("LoginSession"));
	    assertEquals(loginSession, model.getAttribute("LoginSession"));
	
	    // 削除後もメッセージがない（カートに商品が残っているため）
	    assertNull(model.getAttribute("message"));
	}
	
    
	@Test
	void testSentCartData_3() {
	    // モックのLoginSession（ログイン済み）
	    LoginSession loginSession = new LoginSession();
	    loginSession.setMemberId(1);

	    // カートリストに2つの商品を用意
	    List<CartForm> cartList = new ArrayList<>();
	    CartForm cart1 = new CartForm();
	    cart1.setProductId("001");
	    cart1.setProductQuantity("1"); // もともとは1
	    CartForm cart2 = new CartForm();
	    cart2.setProductId("002");
	    cart2.setProductQuantity("3"); // もともとは3
	    cartList.add(cart1);
	    cartList.add(cart2);

	    // セッションの振る舞いを定義
	    when(session.getAttribute("loginSession")).thenReturn(loginSession);
	    when(session.getAttribute("cartFormList")).thenReturn(cartList);

	    // 更新するproductIdsとproductQuantityのリスト
	    List<String> productIds = List.of("001", "002");
	    List<String> productQuantities = List.of("5", "7");

	    // メソッド実行
	    String viewName = cartController.sentCartData(productIds, productQuantities, model, session);

	    // ビュー名の検証
	    assertEquals("redirect:purchaseConfirm", viewName);

	    // cartFormListが更新されているかチェック
	    List<CartForm> updatedCartList = (List<CartForm>) model.getAttribute("cartFormList");
	    assertNotNull(updatedCartList);
	    assertEquals(2, updatedCartList.size());
	    assertEquals("5", updatedCartList.get(0).getProductQuantity());
	    assertEquals("7", updatedCartList.get(1).getProductQuantity());

	    // ログイン情報もモデルにセットされていること
	    assertTrue(model.containsAttribute("LoginSession"));
	    assertEquals(loginSession, model.getAttribute("LoginSession"));
	}
}

    