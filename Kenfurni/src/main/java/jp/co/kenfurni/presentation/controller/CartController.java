/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：CartController
 * 概要　　　　　　：カート画面の処理を行うコントローラー。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/11  作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.presentation.controller;

import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.common.util.MessageList;
import jp.co.kenfurni.presentation.form.CartForm;

/**
 * カート画面に関する操作を担当するコントローラークラス。
 *
 * <p>ユーザーのカートへのアクセス、商品削除、数量変更などの処理を行います。</p>
 * 
 * @author <<作成者(PCアカウント名)>>
 * @version 1.0.0
 */
@Controller
@SessionAttributes({ "loginSession", "cartFormList" })
public class CartController {

	/**
	 * カート画面へ遷移するための処理。
	 *
	 * <p>セッションに保存されているログイン情報とカート情報を確認し、画面に反映します。
	 * 同一商品の数量が10個を超えている場合は、エラーとしてカートをクリアします。</p>
	 *
	 * @param model ビューに渡すデータ格納用
	 * @param session 現在のHTTPセッション
	 * @return カート画面のビュー名
	 */
	@SuppressWarnings("unchecked")
	@GetMapping(value = "/cart")
	public String toCart(Model model, HttpSession session) {
		//ログイン情報を持ったセッションオブジェクトの取得
		LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");

		//ログインセッションの確認
		if (loginSession != null && loginSession.getMemberId() != 0) {
			model.addAttribute("LoginSession", loginSession); //ログイン情報をセッションにセット
		}else {
			model.addAttribute("message", MessageList.MSG_ERR_031); //未ログインの場合
		}

		//カート情報を持ったセッションオブジェクトの取得
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");

		//カートセッションの確認
		if (cartFormList != null && !cartFormList.isEmpty()) {
			for (CartForm cartForm : cartFormList) {
				Integer productQuantity = Integer.valueOf(cartForm.getProductQuantity());
				if (productQuantity > 10) {
					//1種類の商品が10個を超えた場合は、セッションを破棄
					session.removeAttribute("cartFormList");
					model.addAttribute("cartFormList", null);
					/*
					System.out.println("cartFormListの中身" + cartFormList.size());
					for(CartForm form : cartFormList) {
						System.out.println("商品ID　"+form.getProductId() + "商品名　" + form.getProductName() + "商品画像　" + form.getProductImage() + "商品数　" + form.getProductQuantity() + "商品価格　" + form.getProductPrice() + "商品割引価格 " +  form.getProductDiscountPrice());
					}*/
					
					model.addAttribute("message2", "同じ商品は一度に10個までです。"); //カートに商品がない場合

					return "user/cart";
				}
			}
			model.addAttribute("cartFormList", cartFormList); //カート情報をセッションにセット
		} else {
			model.addAttribute("message1", MessageList.MSG_ERR_002); //カートに商品がない場合
		}

		return "user/cart";

	}

	/**
	 * カート内の商品を削除する処理。
	 *
	 * @param productId 削除対象の商品ID
	 * @param model ビューに渡すデータ格納用
	 * @param session 現在のHTTPセッション
	 * @return カート画面のビュー名
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = "/cart/remove")
	public String removeCart(
			@RequestParam("productId") String productId,
			Model model,
			HttpSession session) {

		//ログイン情報を持ったセッションオブジェクトの取得
		LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
		//カート情報を持ったセッションオブジェクトの取得
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");

		//ログインセッションの確認
		if (loginSession != null && loginSession.getMemberId() != 0) {
			model.addAttribute("LoginSession", loginSession); //ログイン情報をセッションにセット
		} else {
			model.addAttribute("message", MessageList.MSG_ERR_031); //未ログインの場合
		}

		//カートからの削除
		if (cartFormList != null) {
			Iterator<CartForm> iterator = cartFormList.iterator();
			while (iterator.hasNext()) { //次の要素が存在するかを確認（true なら次の要素がある）
				CartForm cartForm = iterator.next(); //次の要素を取得し、
				if (cartForm.getProductId().equals(productId)) { //取得した商品のIDとカートから削除したいIDを比較（true なら削除）
					iterator.remove(); //カートから安全に削除
				}
			}
		}
		model.addAttribute("cartFormList", cartFormList); //カート情報をセッションにセット

		//削除後のカート内確認
		if (cartFormList == null || cartFormList.isEmpty()) {
			model.addAttribute("message", MessageList.MSG_ERR_002); //カートに商品がない場合					
		}

		return "user/cart"; //カート画面へ遷移
	}

	/**
	 * カート内商品の数量を更新し、購入確認画面へ遷移する処理。
	 *
	 * @param productIds 商品IDのリスト
	 * @param productQuantity 各商品の数量リスト
	 * @param model ビューに渡すデータ格納用
	 * @param session 現在のHTTPセッション
	 * @return 購入確認画面へのリダイレクトパス
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = "/cart")
	public String sentCartData(
			@RequestParam List<String> productIds,
			@RequestParam List<String> productQuantity,
			Model model,
			HttpSession session) {

		//ログイン情報を持ったセッションオブジェクトの取得
		LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
		//カート情報を持ったセッションオブジェクトの取得
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");

		//ログインセッションの確認
		if (loginSession == null || loginSession.getMemberId() == 0) {
			model.addAttribute("message", MessageList.MSG_ERR_031); //未ログインの場合
			return "redirect:login";
		} else {
			model.addAttribute("LoginSession", loginSession); //ログイン情報をセッションにセット
		}

		// 数量をcartFormListに反映
		for (int i = 0; i < productIds.size(); i++) { //カートに追加された商品の種類を取得
			String targetId = productIds.get(i); //カートに追加された商品IDを取得
			String quantity = productQuantity.get(i); //カートに追加された商品の個数を取得

			for (CartForm cartForm : cartFormList) { //セッションで保持している商品分の繰り返し処理
				if (cartForm.getProductId().equals(targetId)) { ///セッションで保持している商品とカート内商品のID比較（trueなら個数を更新）
					cartForm.setProductQuantity(quantity); //商品の個数をセット
					break;
				}
			}
		}

		model.addAttribute("cartFormList", cartFormList); //カート情報をセッションにセット

		return "redirect:purchaseConfirm"; //購入確認画面へ遷移

	}

}
