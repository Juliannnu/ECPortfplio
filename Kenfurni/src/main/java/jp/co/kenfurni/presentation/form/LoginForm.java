/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：LoginForm
 * 概要　　　　　　：ログイン情報を保持するフォームクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/11 チームC
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.presentation.form;

import java.io.Serializable;

import jakarta.validation.constraints.NotEmpty;
import jp.co.kenfurni.common.validator.groups.ValidGroup1;
import lombok.Data;

/**	
 * @author 
 * @version 1.0.0	
 *	
 */	

@Data
public class LoginForm implements Serializable {
	
	/** <<会員ID、もしくはメールアドレス>> */
	@NotEmpty(message = "会員ID、もしくはメールアドレス、パスワードは必須入力です。", groups = ValidGroup1.class)
	private String loginId;
	
	/** <<パスワード>> */
	@NotEmpty(message = "会員ID、もしくはメールアドレス、パスワードは必須入力です。", groups = ValidGroup1.class)
	private String password;
	
}
