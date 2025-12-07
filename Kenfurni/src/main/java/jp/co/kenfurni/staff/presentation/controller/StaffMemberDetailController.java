/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffMemberDetailController>>
 * 概要　　　　　　：管理側の会員詳細を表示するためのコントローラクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/26>> <<>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.presentation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.common.util.MessageList;
import jp.co.kenfurni.staff.application.service.StaffMemberDetailService;
import jp.co.kenfurni.staff.presentation.form.MemberForm;
/**
 * @author <<>>
 * @version 1.0.0
 *
 */
@Controller
@SessionAttributes("staffLoginSession")
public class StaffMemberDetailController {
	/**クラスのインスタンスを変数として宣言
	 *@param　staffMemberDetailService
	 */
	private final StaffMemberDetailService staffMemberDetailService;
	
	/**
	 *MemberRegistControllerのコンストラクタ。<br>
	 *@param　staffMemberDetailService
	 */
	public StaffMemberDetailController(StaffMemberDetailService staffMemberDetailService){
		this.staffMemberDetailService = staffMemberDetailService;
	}

	/**
	 * スタッフ用の会員詳細画面を表示するための初期処理<br>
	 * (対象の会員情報を取得,モデルに会員情報を格納,- 詳細画面のビュー名を返却
)
	 * 
	 * 
	 * @param memberId
	 * @param model
	 * @param session
	 * @return　/staff/staffMemberDetail OR redirect:/staffMemberDetail?memberId=" + memberForm.getMemberId()
	 * @throws Exception
	 */
	@GetMapping(value = "/staffMemberDetail")
	public String toStaffMemberDetail(@RequestParam String memberId,Model model, HttpSession session) throws Exception {
		MemberForm memberForm = staffMemberDetailService.getStaffMemberFormById(memberId);

		model.addAttribute("memberForm", memberForm); 

		//ログイン情報を持ったセッションオブジェクトの取得
		LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
		
		return "/staff/staffMemberDetail";
		
	}
	
	/**会員情報の詳細画面で「更新」かそれ以外かを判断し、必要に応じて更新処理を行い,<br>
	 * 結果を画面に反映またはリダイレクトする
	 * @param action
	 * @param memberForm
	 * @param model
	 * @return staff/staffMemberDetail OR redirect:/staffMemberDetail?memberId=" + memberForm.getMemberId()
	 * @throws Exception
	 */
	@PostMapping("/staffMemberDetail")
	public String updateMember(@RequestParam String action, @ModelAttribute MemberForm memberForm, Model model) throws Exception {
	    if(action.equals("更新")) {
	    	// コメントを更新する処理（サービス経由）
	    	MemberForm memberDetail = staffMemberDetailService.modifyStaffMemberAndGetMemberData(memberForm);
	    	
	    	if(memberDetail != null) {
	    		model.addAttribute("message",MessageList.MSG_513);
	    		model.addAttribute("memberForm", memberDetail); 
	    	}
	    	
	    
	    	return "staff/staffMemberDetail" ;

	    }else{
	    
	    	// 更新後、詳細画面にリダイレクト（再表示）
	    	return "redirect:/staffMemberDetail?memberId=" + memberForm.getMemberId();
	    }
	}

	
	
}
