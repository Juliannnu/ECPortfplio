/**----------------------------------------------------------------------------	
 * システム名　　　：kenfurni	
 * プログラム和名　：KEN Interior Shop	
 * プログラム名　　：<<PasswordMatchCheck>>	
 * 概要　　　　　　：パスワード判定のアノテーション
 *	
 * <変更履歴>	
 * 変更日・変更者　：<<2025/06/26>>
 * 変更内容　　　　：初版作成	
 ------------------------------------------------------------------------------*/	

package jp.co.kenfurni.common.annotation;

import static java.lang.annotation.RetentionPolicy.*;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jp.co.kenfurni.common.validator.PasswordValidator;


@Retention(RUNTIME)
@Target({ ElementType.TYPE })
@Constraint(validatedBy = PasswordValidator.class)
public @interface PasswordMatchCheck {
	
	Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

	
	String message();


}
