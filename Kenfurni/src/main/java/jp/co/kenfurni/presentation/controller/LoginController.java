/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<LoginController>>
 * 概要　　　　　　：トップ画面の処理を行うコントローラー。ユーザーのリクエストに応じてカテゴリ情報を取得し、画面表示を行う。
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/09>> <<作成者 >>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.presentation.controller;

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
import jp.co.kenfurni.application.service.LoginService;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.common.validator.groups.ValidGroup1;
import jp.co.kenfurni.presentation.form.LoginForm;

/**
 * @author <<作成者　>>
 * @version 1.0.0
 *
 */
@Controller
@RequestMapping(value = "/login")
@SessionAttributes({ "loginForm" })
public class LoginController {
	
	/** <<LoginServiceを使うためのフィールド宣言>> */
	private final LoginService loginService;
	
	/**													
     * <<LoginControllerのコンストラクタ>>													
     * <<LoginServiceを受け取り、コントローラー内で使用できるように保持する>>											
     * @param <<loginService>>
     * 　　　　<<ログイン処理を行うサービスクラス>>												
     */		
	public LoginController(LoginService loginService) {
		//コンストラクタの引数として受け取ったloginServiceを、this.loginServiceに代入する
		this.loginService = loginService;
	}
	
	/**													
	 * <<ログインフォームの初期化処理。
	 * モデルに空のLoginFormを追加し、画面描画時に使用できるようにする。>>													
	 *													
	 * @return <<LoginForm>>													
	 *            <<空のログインフォームオブジェクト>>																									
	 */						
	//メソッドの戻り値をモデル属性として追加
	@ModelAttribute("loginForm")
	public LoginForm setupLoginForm() {
		//空のLoginFormを返す
		return new LoginForm();
	}
	
	/**														
	 * <<ログイン画面を表示する。
	 * 空のログインフォームをモデルに追加し、ビューで利用できるようにする。>>														
	 *														
	 * @param <<model>>														
	 *            <<loginFormをセッションに格納するためのモデル>>														
	 * @return <<"user/login">>														
	 *            <<ログイン画面のビュー名>>																
	 */		
	@GetMapping
	public String toLogin(Model model) {
		//LoginFormを初期化
		LoginForm loginForm = new LoginForm();
		//モデルに追加
		model.addAttribute("loginForm", loginForm);
		//ログイン画面へ遷移
		return "user/login";
	}
	
	/**														
	 * <<ログイン処理をする。
	 * 入力内容にエラーがなければトップ画面へリダイレクト。
	 * エラーや認証失敗時はログイン画面に戻り、エラーメッセージを表示する。>>														
	 *														
	 * @param <<loginForm>><<入力されたログイン情報(バリデーション対象)>>														
	 * @param <<result>><<バリデーション結果>>														
	 * @param <<model>><<入力されたログイン情報(バリデーション対象)>>														
	 * @param <<session>><<入力されたログイン情報(バリデーション対象)>>														
	 * @return <<エラーがあれば"user/login"、なければ"redirect:/top">>																
	 * @throws <<Exception>><<認証処理中に発生した例外>>
	 */		
	@PostMapping
	public String toTop(@Validated(ValidGroup1.class) @ModelAttribute("loginForm") LoginForm loginForm,
			BindingResult result, Model model, HttpSession session) throws Exception {
		 //バリデーションエラーがあればログイン画面に戻る
		if (result.hasErrors()) {
			return "user/login";
		}
		LoginSession authenticated = loginService.authenticate(loginForm);
		//ユーザー情報が存在するか確認
		if (authenticated != null) {
			//ユーザー情報があればsessionとmodelに格納
			session.setAttribute("loginSession", authenticated);
			model.addAttribute("loginSession", authenticated);
			return "redirect:/top";
		} else {
			//入力された認証情報が間違っている場合メッセージを表示
			model.addAttribute("loginError", "認証できませんでした。入力内容を確認して再度ログインしてください。");
			return "user/login";
		}

	}

}
