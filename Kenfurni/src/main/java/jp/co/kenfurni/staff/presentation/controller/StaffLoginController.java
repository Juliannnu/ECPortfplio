/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<MemberRegistController>>
 * 概要　　　　　　：管理側のログインするためのコントローラクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/26>> <<>>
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
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.common.util.MessageList;
import jp.co.kenfurni.staff.application.service.StaffLoginService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup1;
import jp.co.kenfurni.staff.presentation.form.StaffForm;
/**
* @author <<>>
* @version 1.0.0
*
*/
@Controller
@SessionAttributes("staffLoginSession")
public class StaffLoginController {
	/**クラスのインスタンスを変数として宣言
	 *@param　staffMemberListService
	 */
	private final StaffLoginService staffMemberListService;
	public StaffLoginController(StaffLoginService staffMemberListService){
		this.staffMemberListService = staffMemberListService;
	}
	
	
	
	/**スタッフ用ログインページに遷移
	 * @param model
	 * @return staff/staffLogin
	 */
	@GetMapping("/staffLogin")
	public String toStaffLogin(Model model) {
		StaffForm staffForm = new StaffForm();
		model.addAttribute("staffForm", staffForm);
		return "staff/staffLogin";
	}
	
	
	/**ログインフォームの内容を検証し、正しいスタッフ情報があれば<br>
	 * セッションに保存してメニュー画面へリダイレクトする
	 * @param staffForm
	 * @param result
	 * @param model
	 * @param session
	 * @return staff/staffLogin OR edirect:/staffMenu
	 * @throws Exception
	 */
	@PostMapping("/staffLogin")
	public String toStaffLogin(@Validated(ValidGroup1.class) @ModelAttribute("staffForm") StaffForm staffForm,
	                           BindingResult result, Model model, HttpSession session) throws Exception {
		
	    // バリデーションエラーがあればログイン画面に戻る
	    if (result.hasErrors()) {
	        return "staff/staffLogin";
	    }
	    
	    // データベースから社員情報を取得
	    StaffForm serchStaffForm = staffMemberListService.getSearchStaff(staffForm.getStaffId(), staffForm.getStaffPassword());
	    model.addAttribute("staffForm", staffForm);
	    
	    if(serchStaffForm != null) {
	    	// 認証チェック 入力された値と合致するデータがＤＢにあるか確認してあったらデータを持ってきているためnull判定をしている
	    	// ログイン成功 → セッションを作成してメニュー画面へ遷移
	    	StaffLoginSession staffLoginSession = new StaffLoginSession();
	    	staffLoginSession.setStaffId(Integer.parseInt(serchStaffForm.getStaffId()));
	    	staffLoginSession.setStaffAuthorityFlag(Integer.parseInt(serchStaffForm.getStaffAuthorityFlag()));
	    	staffLoginSession.setStaffName(serchStaffForm.getStaffName());
	    	session.setAttribute("staffLoginSession", staffLoginSession);
	    	
	    	
	    	return  "redirect:/staffMenu";// staffMenuにリダイレクト
	    	
	    } else {//ログインできない⇒再ログインを促すエラーを表示
	    	model.addAttribute("loginError",MessageList.MSG_ERR_030);
	    	return "staff/staffLogin";
	    }
	    
	    }
}
