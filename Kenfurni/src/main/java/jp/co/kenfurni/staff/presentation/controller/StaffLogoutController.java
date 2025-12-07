/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop（スタッフ管理機能）
 * プログラム名　　：StaffLogoutController
 * 概要　　　　　　：スタッフログアウト処理を行うコントローラー
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.presentation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;

/**
 * スタッフのログアウト処理を行うコントローラー。
 * セッションからログイン情報を削除し、ログイン画面へリダイレクトする。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Controller
public class StaffLogoutController {
	
	/**
     * スタッフログアウト処理。
     * セッションから「staffLoginSession」を削除し、ログイン画面に遷移する。
     *
     * @param session HTTPセッション
     * @return スタッフログイン画面へのリダイレクト
     */
	@GetMapping(value = "/staffLogout")
	public String staffLogout(HttpSession session) {
		session.removeAttribute("staffLoginSession");
		return "redirect:/staffLogin";
	}
}
