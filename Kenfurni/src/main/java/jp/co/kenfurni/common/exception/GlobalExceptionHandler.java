/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<PurchaseCommitController>>
 * 概要　　　　　　：すべての予期しない例外を処理する
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/26>> <<瀬浪　ゆりあ>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.common.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	/**
     * すべての予期しない例外を処理する
     */
    @ExceptionHandler(Exception.class)
    public String handleException(Exception e, Model model) {
        model.addAttribute("errorMessage", "500システムエラーが発生しました。管理者に連絡してください。");
        // ログも出しておくと安心
        System.err.println("[ERROR] " + e.getMessage());
        return "error/500";  // Thymeleafのパス（error/500.html）
    }
}
