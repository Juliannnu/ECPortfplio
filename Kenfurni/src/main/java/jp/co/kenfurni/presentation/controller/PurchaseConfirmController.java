/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseConfirmController
 * 概要　　　　　　：購入確認画面（ポイント使用確認）の制御を行うコントローラー。
 *                 ・購入確認画面（/purchaseConfirm）の表示処理
 *                 ・使用ポイントの再計算処理
 *                 ・購入確定画面への遷移処理（POST時のリダイレクト処理）
 *                 ・合計金額・割引金額の計算メソッドを内包
 * 
 *                 セッション属性に格納された loginSession, cartFormList を利用して
 *                 ユーザーのポイント使用情報を画面に反映・計算する。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.presentation.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.PurchaseConfirmWrapperForm;
import jp.co.kenfurni.presentation.form.PurchaseWrapperForm;
/**
 * 購入確認画面の制御を行うコントローラー。<br>
 * ログイン情報・カート情報を基に、画面表示・ポイント再計算・次画面遷移を制御する。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Controller
@RequestMapping(value = "/purchaseConfirm")
@SessionAttributes("loginSession")
public class PurchaseConfirmController {

	/**
     * 購入確認画面の初期表示。<br>
     * セッションに保持されているログイン情報・カート情報を基に合計金額を計算し、<br>
     * モデルに表示用リストを追加する。<br>
     *
     * @param session
     *            HTTPセッション（loginSession, cartFormListを保持）
     * @param model
     *            Thymeleaf描画用モデル
     * @return String
     *            表示先の購入確認画面ビュー
     */
    @GetMapping
    public String showPurchaseConfirmPage(HttpSession session, Model model) {
    	//HttpSession からセッションスコープの loginSession会員情報＋ポイント等とカート内商品のリストを取得
        LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
        @SuppressWarnings("unchecked")
        List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
        
        //カート内容から合計金額を計算し、セッションに反映
        int totalPrice = calculateTotal(cartFormList);
        loginSession.setTotalPrice(totalPrice);
        loginSession.setUsePoint(0);
        loginSession.setPointUseTotalPrice(totalPrice);
        session.setAttribute("loginSession", loginSession);
        model.addAttribute("cartDisplayList", PurchaseConfirmWrapperForm.convert(cartFormList));

        return "/user/purchaseConfirm";
    }

    /**
     * 使用ポイントの再計算を行うPOST処理。<br>
     * 合計金額からポイントによる割引を反映した金額を算出し、セッションに反映する。
     *
     * @param usedPoint
     *            ユーザーが入力した使用ポイント
     * @param session
     *            HTTPセッション
     * @param model
     *            モデル（再表示用）
     * @return String
     *            再表示先のビュー
     */
    @PostMapping
    public String recalculateUsedPoint(@RequestParam("usedPoint") int usedPoint, HttpSession session, Model model) {
        LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
        @SuppressWarnings("unchecked")
        List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");

        if (loginSession == null || cartFormList == null) {
            return "redirect:/login";
        }
        
        int totalPrice = calculateTotal(cartFormList);
        int availablePoint = loginSession.getMemberPoint();
        usedPoint = Math.max(0, Math.min(usedPoint, availablePoint));

        int discount = usedPoint * 100;
        int finalPrice = Math.max(totalPrice - discount, 0);

        loginSession.setTotalPrice(totalPrice);
        loginSession.setUsePoint(usedPoint);
        loginSession.setPointUseTotalPrice(finalPrice);

        model.addAttribute("cartDisplayList", PurchaseConfirmWrapperForm.convert(cartFormList));

        return "/user/purchaseConfirm";
    }
    
    /**
     * 購入確定画面へ遷移する処理（POST）。<br>
     * フォーム情報をFlashAttributeにセットし、リダイレクトで次画面へ渡す。
     *
     * @param form
     *            購入ラッパーフォーム（PurchaseWrapperForm）
     * @param redirectAttributes
     *            リダイレクト属性にformをセット
     * @return String
     *            リダイレクト先URL（/purchaseCommit）
     */
    @PostMapping("/next")
    public String goToCommit(
        @ModelAttribute("purchaseWrapperForm") PurchaseWrapperForm form,
        RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addFlashAttribute("purchaseWrapperForm", form);
        return "redirect:/purchaseCommit";
    }
    
    /**
     * カートの合計金額を算出する内部メソッド。<br>
     * 割引価格が設定されていればそれを、なければ通常価格を用いる。
     *
     * @param cartFormList
     *            カートの商品リスト
     * @return int
     *            合計金額
     */
    private int calculateTotal(List<CartForm> cartFormList) {
        int total = 0;

        for (CartForm item : cartFormList) {
            try {
                int qty = Integer.parseInt(item.getProductQuantity());

                String discountStr = item.getProductDiscountPrice();
                String basePriceStr = item.getProductPrice();

                // null・空文字・0 の場合は商品価格を使う
                int price;
                if (discountStr == null || discountStr.trim().isEmpty() || "0".equals(discountStr.trim())) {
                    price = Integer.parseInt(basePriceStr);
                } else {
                    price = Integer.parseInt(discountStr);
                }

                total += qty * price;

            } catch (NumberFormatException e) {
                // 不正なデータはスキップ
                System.out.println("価格または数量の形式に誤りがあります：" + item);
            }
        }
        return total;
    }

}
