/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<RequireRetirementDayIfInvalid>>
 * 概要　　　　　　：「有効フラグ（validFlag）」が "9"（無効）の場合に
 * 　　　　　　    　「無効年月日（staffRetirementday）」の入力を必須とする
 * 　　　　　　    　クラスレベルのカスタムバリデーションアノテーション。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者：瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */
package jp.co.kenfurni.staff.common.validator.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jp.co.kenfurni.staff.common.validator.logic.RequireRetirementDayIfInvalidValidator;

/**
 * 【カスタムバリデーションアノテーション】
 * 
 * 本アノテーションは、クラスレベルで使用され、<br>
 * 「validFlag」が "9"（＝無効）に設定されている場合に、<br>
 * 「staffRetirementday」（退職日）の入力が必須であることを検証します。<br>
 *
 * 対象クラスには {@code @RequireRetirementDayIfInvalid} を付与し、<br>
 * 対応するバリデーションクラス {@link RequireRetirementDayIfInvalidValidator}<br>
 * にて詳細なロジックを実装します。
 *
 * 使用例：
 * <pre>
 * {@code
 * @RequireRetirementDayIfInvalid
 * public class StaffForm {
 *     private String validFlag;
 *     private String staffRetirementday;
 *     ...
 * }
 * }
 * </pre>
 */
@Documented
@Constraint(validatedBy = RequireRetirementDayIfInvalidValidator.class)
@Target({ ElementType.TYPE })  // クラスに付与
@Retention(RetentionPolicy.RUNTIME)
public @interface RequireRetirementDayIfInvalid {
    String message() default "無効が選択されている場合、無効年月日を入力してください。";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
