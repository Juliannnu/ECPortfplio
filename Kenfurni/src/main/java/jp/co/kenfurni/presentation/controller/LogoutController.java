/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<LoginController>>
 * 概要　　　　　　：ログインアウトの処理を行うコントローラー。
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/09>> <<作成者 >>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.presentation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;

/**
 * @author <<作成者　>>
 * @version 1.0.0
 *
 */
@Controller
public class LogoutController {

	/**
     * セッションを無効化してログアウト処理を行い、トップ画面へリダイレクトする。
     *
     * @param <<session>><<現在のユーザーセッション>>
     * @return <<"redirect:/top">><<トップ画面へのリダイレクトパス>>
     */
    @PostMapping("/logout")
    public String logout(HttpSession session) {
    	// セッション情報を無効化（ログアウト）
        session.invalidate();
        // トップ画面にリダイレクト
        return "redirect:/top";
    }
}