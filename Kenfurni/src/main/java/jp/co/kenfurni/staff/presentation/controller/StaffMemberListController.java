/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffMemberListController>>
 * 概要　　　　　　：管理側の会員情報取得ためのコントローラクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/26>> <<>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.presentation.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.staff.application.service.StaffMemberListService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.presentation.form.MemberForm;
/**
 * @author <<>>
 * @version 1.0.0
 *
 */
@Controller
@SessionAttributes("staffLoginSession")
public class StaffMemberListController {
	/**クラスのインスタンスを変数として宣言
	 *@param　staffMemberListService
	 */
	 private StaffMemberListService staffMemberListService;
	 
	 /**
	  *MemberRegistControllerのコンストラクタ。<br>
	　*@param　staffMemberListService
	　*/
	    public StaffMemberListController(StaffMemberListService staffMemberListService) {
	        this.staffMemberListService = staffMemberListService;
	    }
	 
	
	/**検索画面を表示可能なら初期化済みのフォームを渡す。<br>
	 * それ以外はメニューへリダイレクトする
	 * @param session
	 * @param model
	 * @return redirect:/staffMenu OR staff/staffMemberList
	 */
	@GetMapping("/staffMemberList")
	public String tostaffMemberListSearch(HttpSession session,Model model) {

		MemberForm memberForm = new MemberForm();
		memberForm.setValidFlag("0"); 
		StaffLoginSession staffLoginSession = (StaffLoginSession)session.getAttribute("staffLoginSession");
    	String authorityFlag = String.valueOf(staffLoginSession.getStaffAuthorityFlag());
		
    	
        
        if (authorityFlag == "5" || authorityFlag == "9") {
        	return "redirect:/staffMenu";
        }
        
        model.addAttribute("memberForm", memberForm);
        
        return "staff/staffMemberList"; 
	}
	
	
	/**
	 * スタッフが入力した検索条件をもとに、会員の一覧を取得し、検索結果を画面に表示する処理
	 * @param memberForm
	 * @param model
	 * @param session
	 * @return staff/staffMemberList
	 * @throws Exception
	 */
	@PostMapping("/staffMemberList")
	public String StaffSerch(@ModelAttribute("memberForm") MemberForm memberForm,
	       Model model, HttpSession session) throws Exception {

		List<MemberForm> getMemberList = staffMemberListService.getMemberList(memberForm);

		if (getMemberList != null && !getMemberList.isEmpty()) {
			model.addAttribute("getMemberList", getMemberList);
		} else {
			model.addAttribute("errors", "該当データはありません");
		}
			
		
			return "staff/staffMemberList";
		
	}
	

}
