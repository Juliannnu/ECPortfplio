/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop（スタッフ管理機能）
 * プログラム名　　：StaffListController
 * 概要　　　　　　：スタッフ一覧画面を表示するコントローラー
 *                 ・スタッフの一覧取得
 *                 ・権限チェック（管理者以外はメニューにリダイレクト）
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
import jp.co.kenfurni.staff.application.service.StaffListService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.presentation.form.StaffForm;

/**
 * スタッフ一覧画面の表示を制御するコントローラー。
 * 管理者権限を持つユーザーのみがアクセス可能。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Controller
@SessionAttributes("staffLoginSession")
public class StaffListController {
	/** スタッフ情報取得サービス */
	private StaffListService staffListService;

	/**
     * コンストラクタ（DI）
     * 
     * @param staffListService スタッフ情報取得用のサービスクラス
     */
    public StaffListController(StaffListService staffListService) {
        this.staffListService = staffListService;
    }
    
    /**
     * スタッフ一覧画面を表示する。
     * 管理者権限（staffAuthorityFlag = "0"）のみアクセス可能。
     * 
     * @param session セッション情報（スタッフID・権限など）
     * @param model Thymeleafに渡すデータ格納用モデル
     * @return 遷移先テンプレートパス（staff/staffList）またはリダイレクト（staffMenu）
     */
    @GetMapping(value = "/staffList")
    public String showStaffList(HttpSession session,Model model) {
    	// セッションからスタッフIDと権限を取得（初回アクセス時にnullの場合は仮データをセット）
    	StaffLoginSession staffLoginSession = (StaffLoginSession)session.getAttribute("staffLoginSession");
    	String authorityFlag = String.valueOf(staffLoginSession.getStaffAuthorityFlag());
        
        if (!"0".equals(authorityFlag)) {
        	return "redirect:/staffMenu";
        }
        // 社員一覧を取得
        List<StaffForm> staffList = staffListService.staffSerachAll();

        // モデルに詰めて画面へ渡す
        model.addAttribute("staffList", staffList);

        return "staff/staffList"; 
    }
}
