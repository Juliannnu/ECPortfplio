/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop（スタッフ管理）
 * プログラム名　　：StaffRegistController
 * 概要　　　　　　：スタッフの新規登録処理を行うコントローラー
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.common.util.MessageList;
import jp.co.kenfurni.staff.application.service.StaffRegistService;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroupOrder2;
import jp.co.kenfurni.staff.presentation.form.StaffRegistWrapperForm;

/**
 * スタッフ登録画面の表示および登録処理を行うコントローラークラス
 * 
 * @author 瀬浪 ゆりあ
 */
@Controller
@RequestMapping("/staffRegist")
@SessionAttributes("staffLoginSession")
public class StaffRegistController {
	
	StaffRegistService staffRegistService;
	public StaffRegistController(StaffRegistService staffRegistService) {
		this.staffRegistService = staffRegistService;
	}
	
	/**
	 * スタッフ登録画面の初期表示処理
	 *
	 * @param session セッション
	 * @param model モデル
	 * @return スタッフ登録画面のパス
	 */
	@GetMapping
	public String showStaffRegist(HttpSession session, Model model) {
		
		StaffRegistWrapperForm staffRegistWrapperForm = new StaffRegistWrapperForm();
		model.addAttribute("staffRegistWrapperForm",staffRegistWrapperForm);
		return "staff/staffRegist";
	}
	
	/**
	 * スタッフの登録処理
	 *
	 * @param staffRegistWrapperForm 入力フォーム（パスワード確認付き）
	 * @param result バリデーション結果
	 * @param model モデル
	 * @return 登録後の画面遷移先（常に登録画面を再表示）
	 * @throws Exception 例外（サービス層で発生する可能性あり）
	 */
	@PostMapping
	public String staffRegist(@Validated({ValidGroupOrder2.class}) @ModelAttribute StaffRegistWrapperForm staffRegistWrapperForm
			, BindingResult result 
			,Model model)throws Exception{
		
		
		if (result.hasErrors()) {
			model.addAttribute("message","入力項目が不足しています");
		}else if(!passcheck(staffRegistWrapperForm)){
			 model.addAttribute("message", MessageList.MSG_ERR_551);
		}else {
			
			int numberOfRow = staffRegistService.staffRegist(staffRegistWrapperForm.getStaffForm());
			
			if(numberOfRow == 0) {
				model.addAttribute("message","登録に失敗しました");
				
			}else {
			model.addAttribute("message",MessageList.MSG_001);
			}
		}
		return "staff/staffRegist";
	}
	
	/**
	 * パスワードと再入力パスワードが一致するかチェックする
	 *
	 * @param form スタッフ登録フォーム
	 * @return 一致すればtrue、一致しなければfalse
	 */
	private boolean passcheck(StaffRegistWrapperForm form) {
	    String password = form.getStaffForm().getStaffPassword();
	    String second = form.getSecondStaffPassword();

	    // どちらかが null の場合は false（空白チェックのあとに呼ばれる想定でも安全に）
	    if (password == null || second == null) {
	        return false;
	    }
	    return password.equals(second);
	}
}
