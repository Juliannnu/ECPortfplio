package jp.co.kenfurni.presentation.controller;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.TopForm;



@SpringBootTest
@AutoConfigureMockMvc
class TopControllerTest {

    @Autowired
    private MockMvc mockMvc;
    



    @Test
    void testToTop_withLoginSessionAndCart() throws Exception {
        LoginSession loginSession = new LoginSession();
        List<CartForm> cartFormList = new ArrayList<>();
        CartForm cartForm = new CartForm();
        cartForm.setProductId("0001");
        cartForm.setProductName("ダミー商品");
        cartForm.setProductQuantity("1"); 
        cartFormList.add(cartForm);

        MockHttpSession mockSession = new MockHttpSession();
        mockSession.setAttribute("loginSession", loginSession);
        mockSession.setAttribute("cartFormList", cartFormList);

        mockMvc.perform(get("/top").session(mockSession))
               .andExpect(status().isOk())
               .andExpect(view().name("user/top"))
               .andExpect(model().attribute("loginSession", loginSession))
               .andExpect(model().attribute("cartFormList", cartFormList))
               .andExpect(model().attribute("selectedCategoryId", nullValue()))
               .andExpect(model().attribute("selectedSubcategoryId", nullValue()))
               .andExpect(model().attributeExists(
                   "cartNum", "nextMonthProducts",
                    "categoryList", "topForm"
               ));
    }

    @Test
    void testToTop_withoutLoginSessionOrCart() throws Exception {
        MockHttpSession mockSession = new MockHttpSession(); // 空のセッション

        mockMvc.perform(get("/top").session(mockSession))
               .andExpect(status().isOk())
               .andExpect(view().name("user/top"))
               .andExpect(model().attribute("loginSession", nullValue()))
               .andExpect(model().attribute("cartFormList", nullValue()))
               .andExpect(model().attribute("selectedCategoryId", nullValue()))
               .andExpect(model().attribute("selectedSubcategoryId", nullValue()))
               .andExpect(model().attribute("cartNum", 0))
               .andExpect(model().attributeExists(
                   "nextMonthProducts", "categoryList", "topForm"
               ));
    }
    
    @Test
    void getSubcategories_正常系_空でないリストが返ること() throws Exception {
        mockMvc.perform(post("/getSubcategories")
                .param("categoryId", "01"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").isNotEmpty());
    }
    
    @Test
    void searchByCategory_カテゴリ選択時に商品リストが表示されること() throws Exception {
		MvcResult result = mockMvc.perform(post("/top/searchByCategory")
				.param("categoryId", "01")
				.param("subcategoryId", "01"))
				.andExpect(status().isOk())
				.andExpect(view().name("user/top"))
				.andExpect(model().attribute("selectedCategoryId", "01"))
				.andExpect(model().attribute("selectedSubcategoryId", "01"))
				.andExpect(model().attributeExists(
						"nextMonthProducts", "categoryList", "topForm", "productList"))
				.andReturn();

        @SuppressWarnings("unchecked")
        List<TopForm> productList = (List<TopForm>) result.getModelAndView().getModel().get("productList");

        assertEquals(3, productList.size()); // 件数を検証！
    }
    
    @Test
    void searchByCategory_カテゴリ未選択なら検索結果なしで返ること() throws Exception {
        mockMvc.perform(post("/top/searchByCategory")
                .param("categoryId", "選択してください")
        )
        .andExpect(status().isOk())
        .andExpect(view().name("user/top"))
        .andExpect(model().attribute("selectedCategoryId", nullValue()))
        .andExpect(model().attribute("selectedSubcategoryId", nullValue()))
        .andExpect(model().attribute("productList", nullValue())); 
    }
    
    @Test
    void searchByProductName_商品名指定で商品がヒットする場合() throws Exception {
    	MvcResult result = mockMvc.perform(post("/top/searchByProductName")
                .param("inputProductName", "ゲーミング"))
            .andExpect(status().isOk())
            .andExpect(view().name("user/top"))
            .andExpect(model().attribute("inputProductName", "ゲーミング"))
            .andExpect(model().attributeExists(
                "nextMonthProducts", "categoryList", "topForm", "productList"))
            .andReturn();
    	
    	@SuppressWarnings("unchecked")
      List<TopForm> productList = (List<TopForm>) result.getModelAndView().getModel().get("productList");

      assertEquals(3, productList.size()); // 件数を検証！
    }
    
    @Test
    void searchByProductName_商品が見つからない場合はメッセージが表示される() throws Exception {
    	MvcResult result = mockMvc.perform(post("/top/searchByProductName")
                .param("inputProductName", "存在しない商品名"))
            .andExpect(status().isOk())
            .andExpect(view().name("user/top"))
            .andExpect(model().attribute("message", "該当する商品がありません。"))
            .andReturn();
    	
    	@SuppressWarnings("unchecked")
        List<TopForm> productList = (List<TopForm>)
            result.getModelAndView().getModel().get("productList");

        assertNotNull(productList);              // null ではないこと
        assertTrue(productList.isEmpty());       // リストが空であるこ
    }
    
    @Test
    void addItemToCart_商品が新規にカート追加されること() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/top/addItemToCart")
                .session(session)
                .param("productId", "0203-000003")
                .param("productName", "ゲーミングデスク(ウィン 118 BK/RE)")
                .param("productImage", "620188801.jpg")
                .param("productPrice", "14900")
                .param("productDiscountPrice", "0")
                .param("inputProductName", "")
                .param("selectedCategoryId", "02")
                .param("selectedSubcategoryId", "03"))
            .andExpect(status().isOk())
            .andExpect(view().name("user/top"))
            .andExpect(model().attributeExists(
                "productList", "cartNum", "nextMonthProducts",
                "categoryList", "topForm", "selectedCategoryId", "selectedSubcategoryId"
            ));

        @SuppressWarnings("unchecked")
        List<CartForm> cartList = (List<CartForm>) session.getAttribute("cartFormList");
        assertNotNull(cartList);
        assertEquals(1, cartList.size());
        assertEquals("ゲーミングデスク(ウィン 118 BK/RE)", cartList.get(0).getProductName());
        assertEquals("1", cartList.get(0).getProductQuantity());
    }
    
    @Test
    void addItemToCart_既存商品があれば数量が加算される() throws Exception {
        // 初期カート状態：商品が1つ
        CartForm existing = new CartForm();
        existing.setProductId("0203-000003");
        existing.setProductName("ゲーミングデスク(ウィン 118 BK/RE)");
        existing.setProductImage("620188801.jpg");
        existing.setProductPrice("14900");
        existing.setProductDiscountPrice("0");
        existing.setProductQuantity("2");

        List<CartForm> cartList = new ArrayList<>();
        cartList.add(existing);

        MockHttpSession session = new MockHttpSession();
        session.setAttribute("cartFormList", cartList); // 既存カートを事前にセット

        // 同じ商品を再度追加
        mockMvc.perform(post("/top/addItemToCart")
                .session(session)
                .param("productId", "0203-000003")
                .param("productName", "ゲーミングデスク(ウィン 118 BK/RE)")
                .param("productImage", "620188801.jpg")
                .param("productPrice", "14900")
                .param("productDiscountPrice", "0")
                .param("inputProductName", "")
                .param("selectedCategoryId", "02")
                .param("selectedSubcategoryId", "03"))
            .andExpect(status().isOk())
            .andExpect(view().name("user/top"))
            .andExpect(model().attributeExists(
                "productList", "cartNum", "nextMonthProducts",
                "categoryList", "topForm", "selectedCategoryId", "selectedSubcategoryId"
            ));

        @SuppressWarnings("unchecked")
        List<CartForm> updatedCart = (List<CartForm>) session.getAttribute("cartFormList");

        assertNotNull(updatedCart);
        assertEquals(1, updatedCart.size()); // 同一商品なのでサイズは変わらない
        assertEquals("3", updatedCart.get(0).getProductQuantity()); // 数量が 2→3 に更新
    }
}