/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseConfirmService
 * 概要　　　　　　：購入確認画面で使用ポイントの再計算を行うサービスクラス。
 *                 ・合計金額を割引後金額に更新
 *                 ・使用可能ポイント内での使用ポイント調整
 *                 ・再計算結果をセッションの loginSession に反映
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;

/**
 * 購入確認画面で使用されるポイント再計算処理を提供するサービス。<br>
 * セッションからカート情報・ログイン情報を取得し、<br>
 * 割引後の支払い金額や使用ポイントを再計算してセッションに反映する。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Service
public class PurchaseConfirmService {
	
	/**
     * 使用ポイントと割引後の合計金額を再計算し、ログインセッションに反映する。
     * <ul>
     *   <li>1pt = 100円割引として換算</li>
     *   <li>商品ごとの割引価格 × 数量で合計金額を計算</li>
     *   <li>使用可能ポイントを超える場合は自動で制限</li>
     * </ul>
     *
     * @param session HTTPセッション（loginSession, cartFormListを含む）
     * @param usedPoint 入力された使用ポイント数（整数）
     */
    public void recalculatePoints(HttpSession session, int usedPoint) {
        LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
        @SuppressWarnings("unchecked")
        List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");

        if (loginSession == null || cartFormList == null) {
            System.out.println("[WARN] loginSession または cartFormList が null です。再計算をスキップします。");
            return;
        }

        int totalPrice = 0;
        for (CartForm item : cartFormList) {
            try {
                int qty = Integer.parseInt(item.getProductQuantity());
                int price = Integer.parseInt(item.getProductDiscountPrice());
                totalPrice += qty * price;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 数値変換エラー: 商品ID = " + item.getProductId());
            }
        }

        int availablePoint = loginSession.getMemberPoint();
        usedPoint = Math.max(0, Math.min(usedPoint, availablePoint));

        int discount = usedPoint * 100;
        int finalPrice = Math.max(totalPrice - discount, 0);

        loginSession.setTotalPrice(totalPrice);
        loginSession.setUsePoint(usedPoint);
        loginSession.setPointUseTotalPrice(finalPrice);

        session.setAttribute("loginSession", loginSession);
    }
}
