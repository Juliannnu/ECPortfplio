/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCommitProductService
 * 概要　　　　　　：カート商品に関する金額計算処理を行うサービスクラス。
 *                 ・割引価格を考慮した商品単価の算出
 *                 ・数量との積による合計金額計算
 *
 *                 商品情報はCartFormに格納されており、画面から渡された情報を元に算出する。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.kenfurni.presentation.form.CartForm;

/**
 * 商品に関するサービスクラス（購入処理で使用）<br>
 * 商品の合計金額計算などのロジックを担う<br>
 * 商品購入処理（PurchaseCommit）などで金額計算の責務を分離するためのユーティリティ的クラス。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Service
public class PurchaseCommitProductService {

    /**
     * カート内商品の合計金額（割引価格を優先）を計算する
     * 
     * @param cartFormList カート商品リスト
     * @return 合計金額
     */
    public int calculateTotalAmount(List<CartForm> cartFormList) {
        int total = 0;

        for (CartForm item : cartFormList) {
            try {
                int quantity = Integer.parseInt(item.getProductQuantity());
                int price = 0;

                // 割引価格が設定されていればそちらを使う
                
                String discount = item.getProductDiscountPrice();
                if (discount != null && !discount.isEmpty() && !discount.equals("0")) {
                    price = Integer.parseInt(discount);
                } else {
                    price = Integer.parseInt(item.getProductPrice());
                }

                total += quantity * price;
            } catch (NumberFormatException e) {
                // 数値変換に失敗した場合はその商品をスキップ
                System.out.println("[WARN] 商品の金額計算に失敗: " + item.getProductId());
            }
        }
        return total;
    }
}
