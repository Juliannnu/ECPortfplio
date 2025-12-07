/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseConfirmWrapperForm
 * 概要　　　　　　：会員情報を保持するフォームクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/11 チームC
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.presentation.form;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**	
 * @author 
 * @version 1.0.0	
 *	
 */	

public class PurchaseConfirmWrapperForm implements Serializable {

    public static List<PurchaseConfirmForm> convert(List<CartForm> cartFormList) {
        List<PurchaseConfirmForm> displayList = new ArrayList<>();

        if (cartFormList == null) {
            return displayList; // null対策
        }

        for (CartForm item : cartFormList) {
            PurchaseConfirmForm disp = new PurchaseConfirmForm();
            disp.setProductId(item.getProductId());
            disp.setProductName(item.getProductName());
            disp.setProductImage(item.getProductImage());
            disp.setProductQuantity(item.getProductQuantity());
            disp.setProductPrice(item.getProductPrice());
            disp.setProductDiscountPrice(item.getProductDiscountPrice());

            try {
                int qty = Integer.parseInt(item.getProductQuantity());
                String discountStr = item.getProductDiscountPrice();
                String basePriceStr = item.getProductPrice();
             // 割引価格が null / 空 / 0 の場合は通常価格を使う
                int price;
                if (discountStr == null || discountStr.trim().isEmpty() || "0".equals(discountStr.trim())) {
                    price = Integer.parseInt(basePriceStr);
                } else {
                    price = Integer.parseInt(discountStr);
                }

                disp.setProductSubtotal(String.valueOf(qty * price));
            } catch (NumberFormatException e) {
                disp.setProductSubtotal("0");
            }

            displayList.add(disp);
        }

        return displayList;
    }
}
