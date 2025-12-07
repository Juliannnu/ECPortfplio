/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<ReissueController>>
 * 概要　　　　　　：トップ画面の処理を行うコントローラー。ユーザーのリクエストに応じてカテゴリ情報を取得し、画面表示を行う。
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/09>> <<作成者 >>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.presentation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jp.co.kenfurni.application.service.ReissueService;
import jp.co.kenfurni.common.validator.groups.ValidGroupOrder;
import jp.co.kenfurni.presentation.form.ReissueForm;

/**
 * @author <<作成者　>>
 * @version 1.0.0
 *
 */
@Controller
@RequestMapping(value = "/reissue")
@SessionAttributes({ "loginForm", "reissueForm" })
public class ReissueController {
	
	/** <<ReissueServiceを使うためのフィールド宣言>> */
	@Autowired
	private ReissueService reissueService;

	/**													
	 * <<ReissueFormの初期化処理。
	 * モデルに空のReissueFormを追加し、画面描画時に使用できるようにする。>>													
	 *													
	 * @return <<ReissueForm>>													
	 *            <<空のReissueFormオブジェクト>>																					
	 */						
	//メソッドの戻り値をモデル属性として追加
	@ModelAttribute("reissueForm")
	public ReissueForm setupReissueForm() {
		//空のReissueFormを返す
		return new ReissueForm();
	}
	
	/**														
	 * <<パスワード再発行画面を表示する。
	 * 空のReissueFormをモデルに追加し、ビューで利用できるようにする。>>														
	 *														
	 * @param <<model>>														
	 *            <<reissueFormをセッションに格納するためのモデル>>														
	 * @return <<"user/reissue">>														
	 *            <<パスワード再発行画面のビュー名>>																
	 */		
	@GetMapping
	public String toReissue(Model model) {
		//ReissueFormを初期化
		ReissueForm reissueForm = new ReissueForm();
		//モデルに追加
		model.addAttribute("reissueForm", reissueForm);
		//パスワード再発行画面へ遷移
		return "user/reissue";
	}

	/**														
	 * <<入力された情報パをもとにスワード再発行処理を行う。
	 * 入力内容にエラーがなければ再発行処理を実行し、成功後にリダイレクトする。
	 * エラーや認証失敗時には再発行画面に戻り、エラーメッセージを表示する。>>														
	 *														
	 * @param <<reissueForm>><<入力されたログイン情報(バリデーション対象)>>														
	 * @param <<result>><<バリデーション結果を保持するオブジェクト>>														
	 * @param <<redirectAttributes>><<リダイレクト時にフラッシュスコープでメッセージを渡すためのオブジェクト>>													
	 * @return <<エラーがあれば"user/reissue"、成功時は"redirect:/reissue">>																
	 * @throws <<IllegalArgumentException>><<ユーザー認証に失敗した場合>>
	 */		
	@PostMapping
	public String toLogin(@Validated(ValidGroupOrder.class) @ModelAttribute("reissueForm") ReissueForm reissueForm,
			BindingResult result, RedirectAttributes redirectAttributes) {
		//バリデーションエラーがあればログイン画面に戻る
		if (result.hasErrors()) {
			return "user/reissue";
		} 
		
		//パスワード再発行処理の実行
		try {
			reissueService.reissuePassword(
					reissueForm.getLoginId(),
					reissueForm.getMemberPhone(),
					reissueForm.getPassword()
			);
			//成功フラグをリダイレクト先に渡す
			redirectAttributes.addFlashAttribute("reissueSuccess", true);
			return "redirect:/reissue";
			//認証に失敗した場合はエラーメッセージを表示
		} catch (IllegalArgumentException e) {
			result.rejectValue("loginId", null, e.getMessage());
			return "user/reissue";
		}

	}
}
