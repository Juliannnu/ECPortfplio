/**----------------------------------------------------------------------------	
 *	
 * システム名　　　：kenfurni	
 * プログラム和名　：KEN Interior Shop	
 * プログラム名　　：<<PasswordValidator>>	
 * 概要　　　　　　：パスワード判定のバリデーション
 *	
 * <変更履歴>	
 * 変更日・変更者　：<<2025/06/26>> 	
 * 変更内容　　　　：初版作成	
 ------------------------------------------------------------------------------*/package jp.co.kenfurni.common.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jp.co.kenfurni.common.annotation.PasswordMatchCheck;
import jp.co.kenfurni.presentation.form.MemberForm;
/**
 * @author 
 * @version 1.0.0
 *
 */

/**パスワード判定のバリデーション
 *@param password
 *@param confirm
 */
public class PasswordValidator implements ConstraintValidator<PasswordMatchCheck, MemberForm> {

	@Override
	public boolean isValid(MemberForm memberForm, ConstraintValidatorContext context) {

		String password = memberForm.getMemberPassword();
		String confirm = memberForm.getConfirmMemberPassword();

		if (password == null || confirm == null || !password.equals(confirm)) {
			context.disableDefaultConstraintViolation();
			context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
					.addPropertyNode("confirmMemberPassword")
					.addConstraintViolation();
			return false;
		} else {
			// 一致している場合の処理（例：登録処理を続ける）
			System.out.println("パスワードが一致しました");
			return true;
		}
	}
}