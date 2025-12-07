/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop（スタッフ管理機能）
 * プログラム名　　：StaffListDetailController
 * 概要　　　　　　：スタッフ詳細の表示・更新処理を行うコントローラー
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.presentation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.staff.application.service.StaffListService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroupOrder;
import jp.co.kenfurni.staff.presentation.form.StaffForm;

/**
 * スタッフ詳細画面の表示と更新処理を行うコントローラー。
 * 管理者のみアクセス可能。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Controller
@SessionAttributes("staffLoginSession")
public class StaffListDetailController {
	/** スタッフ操作サービス */
	StaffListService staffListService;
	
	/**
     * コンストラクタインジェクション
     * 
     * @param staffListService スタッフ情報操作サービス
     */
	public StaffListDetailController(StaffListService staffListService) {
		this.staffListService = staffListService;
	}
	
	/**
     * スタッフ詳細画面の表示処理
     * 
     * @param staffId 対象スタッフID（パラメータ）
     * @param session セッション情報
     * @param model ビューに渡すモデル
     * @return スタッフ詳細画面 or 権限なしの場合はメニュー画面へリダイレクト
     */
	@GetMapping(value = "/staffListDetail")
	public String showStaffDetail(@RequestParam String staffId,HttpSession session , Model model) {
		//セッション情報を確認し、権限がなければメニュー画面に飛ばします
		StaffLoginSession staffLoginSession = (StaffLoginSession)session.getAttribute("staffLoginSession");
    	String authorityFlag = String.valueOf(staffLoginSession.getStaffAuthorityFlag());
        
    	if (!"0".equals(authorityFlag)) {
        	return "redirect:/staffMenu";
        }
		StaffForm staffForm = new StaffForm();
		staffForm.setStaffId(staffId);
		
		staffForm = staffListService.getStaffDetail(staffForm);
		model.addAttribute("staffForm",staffForm);
		
		return"staff/staffListDetail";
	}
	
	/**
     * スタッフ情報の更新処理
     * 
     * @param staffForm 入力されたスタッフ情報フォーム
     * @param result バリデーション結果
     * @param model ビューに渡すモデル
     * @return エラーがあれば再表示、正常なら更新後の画面
     */
	@PostMapping(value = "/staffListDetail")
	public String staffInformationUpdates(@Validated(ValidGroupOrder.class) @ModelAttribute StaffForm staffForm, 
			BindingResult result,
			Model model) {

	 // エラーがあったら、元の入力画面に戻す
	    if (result.hasErrors()) {
	        return "staff/staffListDetail";
	    }
	    
	    // 無効年月日が空文字の場合は null に置き換え（MySQLのDATE型に適合させる）
	    if (staffForm.getStaffRetirementday() == null || staffForm.getStaffRetirementday().trim().isEmpty()) {
	        staffForm.setStaffRetirementday(null);
	    }

	    // パスワードも空欄なら更新しない処理が必要ならここで null に。要検討
	    if (staffForm.getStaffPassword() == null || staffForm.getStaffPassword().trim().isEmpty()) {
	        staffForm.setStaffPassword(null);
	    }

	    // DB更新
	    staffListService.updateStaff(staffForm);

	    // 編集画面を再表示（更新済み内容で）
	    model.addAttribute("staffForm", staffForm);
	    model.addAttribute("message", "会員情報を更新しました");
	    return "staff/staffListDetail";
	}
}
