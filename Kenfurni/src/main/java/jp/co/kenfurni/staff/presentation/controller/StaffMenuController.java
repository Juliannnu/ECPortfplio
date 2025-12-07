/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop（スタッフ管理）
 * プログラム名　　：StaffMenuController
 * 概要　　　　　　：スタッフ用メニュー画面の表示処理を行うコントローラー
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.presentation.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;

@Controller
@SessionAttributes("staffLoginSession")
public class StaffMenuController {

	/**
     * スタッフメニュー画面を表示する
     * 
     * @param session HttpSession（スタッフログインセッション）
     * @param model Thymeleafに渡すモデル
     * @return スタッフメニュー画面 or ログイン画面へのリダイレクト
     */
    @GetMapping("/staffMenu")
    public String showStaffMenu(HttpSession session, Model model) {

        // セッションからスタッフIDと権限を取得（初回アクセス時にnullの場合は仮データをセット）
    	StaffLoginSession staffLoginSession = (StaffLoginSession)session.getAttribute("staffLoginSession");
    	if(staffLoginSession==null) {
    		return"redirect:/staffLogin";
    	}
    	String authorityFlag = String.valueOf(staffLoginSession.getStaffAuthorityFlag());
    	String staffId = String.valueOf(staffLoginSession.getStaffId());
        
        // Modelに渡す
        model.addAttribute("staffId", staffId);
        model.addAttribute("staffAuthorityFlag", authorityFlag);

        // 権限リストをModelに渡す（Thymeleafで制御用）
        model.addAttribute("authorityList0to2", List.of("0", "1", "2"));
        model.addAttribute("authorityList0to1", List.of("0", "1"));

        return "staff/staffMenu";
    }
}
