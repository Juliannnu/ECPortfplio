/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：ReissueForm
 * 概要　　　　　　：会員情報を保持するフォームクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/11 チームC
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.presentation.form;

import java.io.Serializable;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jp.co.kenfurni.common.validator.groups.ValidGroup1;
import jp.co.kenfurni.common.validator.groups.ValidGroup2;
import jp.co.kenfurni.common.validator.groups.ValidGroup3;
import lombok.Data;

/**	
 * @author 
 * @version 1.0.0	
 *	
 */	

@Data
public class ReissueForm implements Serializable {
	
	/** <<会員ID、もしくはメールアドレス>> */
	@NotEmpty(message = "会員ID、もしくはメールアドレスは必須入力です。", groups = ValidGroup1.class)
	private String loginId;
	
	/** <<電話番号>> */
	@NotEmpty(message = "電話番号は必須入力です。", groups = ValidGroup1.class)
	@Pattern(regexp = "^[0-9]{10,11}",message = "電話番号はすべて10桁以上の数値のみで入力してください。", groups = ValidGroup2.class)
	private String memberPhone;
	
	/** <<新パスワード>> */
	@NotEmpty(message = "パスワードは必須入力です。", groups = ValidGroup1.class)
	@Length(min=10, message = "パスワードは10文字以上で入力してください。", groups = ValidGroup2.class)
	private String password;
	
	/** <<確認パスワード>> */
	private String confirmPassword;
	
	@AssertTrue(message = "パスワードと確認パスワードが異なります。", groups = ValidGroup3.class)
	public boolean isPasswordValid() {
		if (password == null || password.isEmpty()) {
			return true;
		}
		return password.equals(confirmPassword);
	}
}
