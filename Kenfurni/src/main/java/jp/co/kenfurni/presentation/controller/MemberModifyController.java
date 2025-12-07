/**----------------------------------------------------------------------------	
 * 	
 *	
 * システム名　　　：kenfurni	
 * プログラム和名　：KEN Interior Shop	
 * プログラム名　　：<<MemberModifyController>>	
 * 概要　　　　　　：会員情報を変更するためのViewとModelの受け渡しをするコントローラー	
 *	
 * <変更履歴>	
 * 変更日・変更者　：<<2025/06/26>> <<>>	
 * 変更内容　　　　：初版作成	
 ------------------------------------------------------------------------------*/	

package jp.co.kenfurni.presentation.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import jp.co.kenfurni.application.service.MemberModifyService;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.common.util.MessageList;
import jp.co.kenfurni.common.validator.groups.ValidGroupOrderForMemberModify1;
import jp.co.kenfurni.common.validator.groups.ValidGroupOrderForMemberModify2;
import jp.co.kenfurni.presentation.form.MemberForm;
/**
 * @author <<>>
 * @version 1.0.0
 *
 */
@Controller
@SessionAttributes("memberForm")
public class MemberModifyController {
	
	/**
	 * Validator インターフェースの実装をクラスに注入する
	 *@param <<validator>>
	 */
	@Autowired
	private Validator validator;
	
	/**
	 * MemberModifyControllerのコンストラクタ。<br>
	 * @param memberModifyService 
	 * 
	 */
	private final MemberModifyService memberModifyService;
	public MemberModifyController(MemberModifyService memberModifyService){
		this.memberModifyService = memberModifyService;
	}
	
	
	/**
	 *MemberFormをオブジェクト化と初期化してビューで使えるようにする
	 * @return MemberForm
	 */
	@ModelAttribute("memberForm")
	public MemberForm memberForm() {
		return new MemberForm();

	}
	
	/**
	 * 会員情報変更画面を表示するための初期処理
	 * 
	 * @param model
	 * @param memberForm
	 * @param session
	 * @return redirect:/top OR user/memberModify
	 * @throws Exception
	 */
	@GetMapping("/memberModify")
    public String showModifyForm(Model model, MemberForm memberForm,HttpSession session) throws Exception {
		
		LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
		    // もし会員情報が null ではないなら、ログインセッションをmodelにセット
		    if (loginSession != null) {
				// ログインユーザーの情報を取得
		    	MemberForm memberDetail = memberModifyService.getMemberDetail(loginSession.getMemberId());
		    	memberDetail.setMemberPassword(null); //パスワード初期画面で表示させないためにnullにする
		    	model.addAttribute("memberForm", memberDetail);
		    	model.addAttribute("loginSession", loginSession);
		    	
		    	String whichUpdate = "1"; //初期値パスワード変更をセット
		    	model.addAttribute("whichUpdate", whichUpdate);
		    	
		    	
		    }else {
		    	//セッションがなかった場合トップ画面へ遷移
		    	model.addAttribute("loginSession", null);
		    	return "redirect:/top"; 
		    }	
        return "user/memberModify"; 
    }
	
	/**
	 * 会員IDをもとに会員情報を表示させる
	 * 
	 * @param whichUpdate
	 * @param memberForm
	 * @param model
	 * @param session
	 * @return user/memberModify OR redirect:/login
	 * @throws Exception
	 */
	@PostMapping("/memberModify")
	public String modifyMember(@RequestParam String whichUpdate, @ModelAttribute("memberForm") MemberForm memberForm,
			Model model,HttpSession session) throws Exception {
		
		model.addAttribute("whichUpdate", whichUpdate);
		
		
		Set<ConstraintViolation<MemberForm>> violations = new HashSet<>();



		 
		if(whichUpdate.equals("1")) {
			violations = validator.validate(memberForm, ValidGroupOrderForMemberModify1.class);
		}
		if(whichUpdate.equals("2")) {
			violations = validator.validate(memberForm, ValidGroupOrderForMemberModify2.class);
		}
		
		Map<String, List<String>> errorMap = new HashMap<>();
	    for (ConstraintViolation<MemberForm> v : violations) {
	        String field = v.getPropertyPath().toString();
	        String msg = v.getMessage();
	        errorMap.computeIfAbsent(field, k -> new ArrayList<>()).add(msg);
	    }

	    if (!errorMap.isEmpty()) {
	        model.addAttribute("errorMap", errorMap);
	        model.addAttribute("whichUpdate", whichUpdate);
	        return "user/memberModify";
	    }


		
		//セッションを取得
		LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
		if (loginSession != null) {
	    	//セッションがあるとき
			
			MemberForm memberDetail = memberModifyService.getMemberDetail(loginSession.getMemberId());
	    	if(whichUpdate.equals("2")){
				//個人情報変更にチェックされていた場合、memberFormのパスワードを画面に表示させないためにnullにしてあるのでDBの中にあるパスワードをセット
	    		// DBにあるログインユーザーの情報を取得
		    	
		    	String password = memberDetail.getMemberPassword();
		    	memberForm.setMemberPassword(password);
			}else {
				memberForm.setMemberName(memberDetail.getMemberName());
		    	memberForm.setMemberKana(memberDetail.getMemberKana());
		    	memberForm.setMemberMail(memberDetail.getMemberMail());
		    	memberForm.setMemberPost(memberDetail.getMemberPost());
		    	memberForm.setMemberAddress(memberDetail.getMemberAddress());
		    	memberForm.setMemberPhone(memberDetail.getMemberPhone());
		    	memberForm.setMemberBirthday(memberDetail.getMemberBirthday());
		    	memberForm.setMemberPayment(memberDetail.getMemberPayment());
		    	memberForm.setCreditType(memberDetail.getCreditType());
		    	memberForm.setCreditNumber(memberDetail.getCreditNumber());
		    	memberForm.setCreditName(memberDetail.getCreditName());
		    	memberForm.setCreditSecurityNumber(memberDetail.getCreditSecurityNumber());
			}
			
	    	//LoginSessionで持っているフィールドのMemberIdをString型に変えてmemberFormにセットしている
	    	memberForm.setMemberId(String.valueOf(loginSession.getMemberId()));
	    	MemberForm modifiedMember = memberModifyService.modifyMemberAndGetData(memberForm);
	    	
	    	modifiedMember.setMemberPassword(null); //パスワード初期画面で表示させないためにnullにする
	    	model.addAttribute("message", "更新しました。");
	    	model.addAttribute("memberForm", modifiedMember);	
	    	model.addAttribute("loginSession", loginSession);
	    	
	    	return "user/memberModify";

	    	
	    }else {//セッションがない時
	    	
	    	//エラー画面へ遷移
	    	model.addAttribute("loginSession", null);
	    	return "redirect:/login";
	    }
	}
	
	
	/**
	 * 退会するときの処理（セッション削除、エラーメッセージを渡す）
	 * 
	 * @param session
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/cancelMember")
	public String commitWithdrawal(HttpSession session, Model model) throws Exception {
	    LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");

	    if (loginSession != null) {

	        // サービス層に退会処理を依頼
	        memberModifyService.withdrawMember(loginSession.getMemberId()); 
	        

	        // セッションをクリア（ログアウト）
	        session.invalidate();

	        // エラーメッセージを渡す場合
	        model.addAttribute("message",MessageList.MSG_003);

	        return "user/cancelMember"; // 退会完了画面へ遷移
	    } else {
	        // ログインセッションがない場合はエラー画面にリダイレクト
	        return "redirect:/system_error";
	    }
	}

	
}

