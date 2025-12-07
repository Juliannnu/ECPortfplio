package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;

@SpringBootTest
class PurchaseConfirmServiceTest extends PurchaseConfirmService {

	private final PurchaseConfirmService service = new PurchaseConfirmService();

    // 正常系テスト：ポイント再計算（使用ポイントが有効範囲内）
    @Test
    void testRecalculatePoints_1() {
        // モックのセッションとログインセッションを作成
        HttpSession session = Mockito.mock(HttpSession.class);
        LoginSession loginSession = new LoginSession();
        loginSession.setMemberPoint(10); // 所持ポイント：10

        // カートに2商品追加（数量2 * 単価500, 数量1 * 単価1000）
        List<CartForm> cartList = new ArrayList<>();

        CartForm item1 = new CartForm();
        item1.setProductId("A001");
        item1.setProductQuantity("2");
        item1.setProductDiscountPrice("500");
        cartList.add(item1);

        CartForm item2 = new CartForm();
        item2.setProductId("A002");
        item2.setProductQuantity("1");
        item2.setProductDiscountPrice("1000");
        cartList.add(item2);

        // モックのセッションに戻り値を指定
        Mockito.when(session.getAttribute("loginSession")).thenReturn(loginSession);
        Mockito.when(session.getAttribute("cartFormList")).thenReturn(cartList);

        // 使用ポイント5を指定して再計算実行
        service.recalculatePoints(session, 5);

        // 結果検証（合計 2000円、500pt → -50000円 → 割引後 1500円）
        assertEquals(2000, loginSession.getTotalPrice());
        assertEquals(5, loginSession.getUsePoint());
        assertEquals(1500, loginSession.getPointUseTotalPrice());
    }

    // 異常系テスト：cartFormList が null の場合
    @Test
    void testRecalculatePoints_2() {
        HttpSession session = Mockito.mock(HttpSession.class);
        LoginSession loginSession = new LoginSession();
        loginSession.setMemberPoint(10);

        Mockito.when(session.getAttribute("loginSession")).thenReturn(loginSession);
        Mockito.when(session.getAttribute("cartFormList")).thenReturn(null); // カートが null

        service.recalculatePoints(session, 5);

        // 値がセットされないこと（初期値のまま）
        assertEquals(0, loginSession.getTotalPrice());
        assertEquals(0, loginSession.getUsePoint());
        assertEquals(0, loginSession.getPointUseTotalPrice());
    }

    // 異常系テスト：loginSession が null の場合
    @Test
    void testRecalculatePoints_3() {
        HttpSession session = Mockito.mock(HttpSession.class);

        Mockito.when(session.getAttribute("loginSession")).thenReturn(null); // セッション null
        Mockito.when(session.getAttribute("cartFormList")).thenReturn(new ArrayList<>());

        // 例外が出ずに return されること（落ちない）
        assertDoesNotThrow(() -> service.recalculatePoints(session, 5));
    }

    // 異常系テスト：商品価格や数量に不正な値が入っている場合
    @Test
    void testRecalculatePoints_4() {
        HttpSession session = Mockito.mock(HttpSession.class);
        LoginSession loginSession = new LoginSession();
        loginSession.setMemberPoint(10);

        CartForm invalidItem = new CartForm();
        invalidItem.setProductId("ERR001");
        invalidItem.setProductQuantity("x"); // 数値に変換できない
        invalidItem.setProductDiscountPrice("y"); // 数値に変換できない

        List<CartForm> cartList = new ArrayList<>();
        cartList.add(invalidItem);

        Mockito.when(session.getAttribute("loginSession")).thenReturn(loginSession);
        Mockito.when(session.getAttribute("cartFormList")).thenReturn(cartList);

        service.recalculatePoints(session, 5);

        // 計算は失敗するが、0として扱われる
        assertEquals(0, loginSession.getTotalPrice());
        assertEquals(5, loginSession.getUsePoint());
        assertEquals(0, loginSession.getPointUseTotalPrice());
    }

}
