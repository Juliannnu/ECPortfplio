/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<MemberRegistController>>
 * 概要　　　　　　：会員登録するためのコントローラクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/26>> <<>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.presentation.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.application.service.CalcCartNumService;
import jp.co.kenfurni.application.service.MemberService;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.common.validator.groups.ValidGroupOrder;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.MemberForm;

/**
 * @author <<>>
 * @version 1.0.0
 *
 */
@Controller
@SessionAttributes("memberForm")
public class MemberRegistController {

	/**クラスのインスタンスを変数として宣言
	 *@param　memberService
	 *@param　calcCartNumService
	 */
	private final MemberService memberService;
	private final CalcCartNumService calcCartNumService;
	

	/**
	 *MemberRegistControllerのコンストラクタ。<br>
	 *@param　memberService
	 *@param　calcCartNumService
	 */
	public MemberRegistController(MemberService memberService, CalcCartNumService calcCartNumService) {
		this.memberService = memberService;
		this.calcCartNumService = calcCartNumService;
	}

	/**
	 *MemberFormをオブジェクト化と初期化してビューで使えるようにする
	 * @return MemberForm
	 */
	@ModelAttribute("memberForm")
	public MemberForm memberForm() {
		return new MemberForm();

	}

	//memberRegistへ遷移
	/**
	 * 
	 * セッションからカートの中身を確認し、memberRegistへ遷移
	 * 
	 * @param model
	 * @param session
	 * @return　user/memberRegist
	 * @throws Exception
	 */
	@GetMapping("/memberRegist")
	public String toMemberRegist(Model model, HttpSession session) throws Exception {
		// セッションからカート情報を取得
	    @SuppressWarnings("unchecked")
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
	    //カートセッションの有無
	    if (cartFormList == null) {
	    	//セッションがなかった場合、modelのキーcartNumに0をセット
	    	model.addAttribute("cartNum", 0);
	    } else {
	    	//セッションがあった場合、calcCartNumメソッドでカートの数量を計算し、modelのキーcartNumに値をセット
	    	int cartNum = calcCartNumService.calcCartNum(cartFormList);
	    	model.addAttribute("cartNum", cartNum);
	    }
		return "user/memberRegist";

	}

	
	/**
	 * 会員登録の確定処理を行い、登録後はログイン状態にして、確認画面を表示する＜br＞
	 * 
	 * 
	 * @param memberForm
	 * @param result
	 * @param model
	 * @param session
	 * @return
	 * @throws Exception
	 */
	@PostMapping(value = "/memberRegist")
	public String registration(@Validated(ValidGroupOrder.class) @ModelAttribute("memberForm") MemberForm memberForm,
			BindingResult result, Model model, HttpSession session) throws Exception {
		
		// セッションからカート情報を取得
	    @SuppressWarnings("unchecked")
		List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
	    //カートセッションの有無
	    if (cartFormList == null) {
	    	//セッションがなかった場合、modelのキーcartNumに0をセット
	    	model.addAttribute("cartNum", 0);
	    } else {
	    	//セッションがあった場合、calcCartNumメソッドでカートの数量を計算し、modelのキーcartNumに値をセット
	    	int cartNum = calcCartNumService.calcCartNum(cartFormList);
	    	model.addAttribute("cartNum", cartNum);
	    }
	        
	    //バリデーション真偽
		if (result.hasErrors()) {

			return "user/memberRegist";

		} else {//バリデーションが成功かつ登録が成功
				//DBの検索結果が格納されている
			MemberForm registeredMember = memberService.registMemberAndGetData(memberForm);
			model.addAttribute("memberForm", registeredMember);

			LoginSession loginSession = new LoginSession();
			loginSession.setMemberId(Integer.parseInt(registeredMember.getMemberId()));
			loginSession.setMemberName(registeredMember.getMemberName());
			loginSession.setMemberPoint(Integer.parseInt(registeredMember.getMemberPoint()));

			session.setAttribute("loginSession", loginSession);

			model.addAttribute("loginSession", loginSession);

			return "user/memberRegistCommit";
		}
	}

}
