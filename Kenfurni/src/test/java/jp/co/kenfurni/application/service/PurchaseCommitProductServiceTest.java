package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.presentation.form.CartForm;

@SpringBootTest
class PurchaseCommitProductServiceTest extends PurchaseCommitProductService {
	
    /**
     * 正常系：割引価格が設定されている商品の合計を正しく計算できる
     */
    @Test
    void testCalculateTotalAmount_1() {
        List<CartForm> cartList = new ArrayList<>();
        CartForm item = new CartForm();
        item.setProductId("A001");
        item.setProductQuantity("2");
        item.setProductDiscountPrice("100");
        item.setProductPrice("200");
        cartList.add(item);

        int result = calculateTotalAmount(cartList);
        assertEquals(200, result); // 2 × 100
    }

    /**
     * 正常系：割引価格が設定されていない場合、通常価格を使用して計算される
     */
    @Test
    void testCalculateTotalAmount_2() {
        List<CartForm> cartList = new ArrayList<>();
        CartForm item = new CartForm();
        item.setProductId("A002");
        item.setProductQuantity("3");
        item.setProductDiscountPrice(null);
        item.setProductPrice("150");
        cartList.add(item);

        int result = calculateTotalAmount(cartList);
        assertEquals(450, result); // 3 × 150
    }

    /**
     * 異常系：数量が数字でない場合、スキップされる
     */
    @Test
    void testCalculateTotalAmount_3() {
        List<CartForm> cartList = new ArrayList<>();
        CartForm item = new CartForm();
        item.setProductId("A003");
        item.setProductQuantity("abc"); // 不正な数値
        item.setProductDiscountPrice("100");
        item.setProductPrice("150");
        cartList.add(item);

        int result = calculateTotalAmount(cartList);
        assertEquals(0, result); // スキップされるため合計は0
    }

    /**
     * 異常系：割引価格が数値でない場合、スキップされる
     */
    @Test
    void testCalculateTotalAmount_4() {
        List<CartForm> cartList = new ArrayList<>();
        CartForm item = new CartForm();
        item.setProductId("A004");
        item.setProductQuantity("2");
        item.setProductDiscountPrice("abc"); // 不正
        item.setProductPrice("150");
        cartList.add(item);

        int result = calculateTotalAmount(cartList);
        assertEquals(0, result); // スキップされる
    }

    /**
     * 異常系：通常価格が数値でない場合、スキップされる
     */
    @Test
    void testCalculateTotalAmount_5() {
        List<CartForm> cartList = new ArrayList<>();
        CartForm item = new CartForm();
        item.setProductId("A005");
        item.setProductQuantity("1");
        item.setProductDiscountPrice("0"); // 割引なし
        item.setProductPrice("xyz"); // 不正な価格
        cartList.add(item);

        int result = calculateTotalAmount(cartList);
        assertEquals(0, result);
    }
    
}
