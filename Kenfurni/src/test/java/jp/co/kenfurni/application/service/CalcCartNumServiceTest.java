package jp.co.kenfurni.application.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jp.co.kenfurni.presentation.form.CartForm;

class CalcCartNumServiceTest {
	
	List<CartForm> cartList = new ArrayList<CartForm>();
	
	@BeforeEach
	void setUp() throws Exception {
		
		CartForm cart = new CartForm();
		cart.setProductId("0101-000001");
		cart.setProductName("シングルベッドフレーム(ジオ チェスト40J WW)");
		cart.setProductPrice("39900");
		cart.setProductDiscountPrice("3990");
		cart.setProductImage("203922001.jpg");
		cart.setProductQuantity("4");
		
		cartList.add(cart);
		
		cart = new CartForm();
		cart.setProductId("0101-000002");
		cart.setProductName("シングルベッドフレーム(ヴァイン 浅型/WH)");
		cart.setProductPrice("34900");
		cart.setProductDiscountPrice("3490");
		cart.setProductImage("201787001.jpg");
		cart.setProductQuantity("3");
		
		cartList.add(cart);
		
		

	}

	@Test
	void testCalcCartNum() {
	    CalcCartNumService service = new CalcCartNumService();
	    int result = service.calcCartNum(cartList);
	    assertEquals(7, result); // 4 + 3 を期待
	}


}
