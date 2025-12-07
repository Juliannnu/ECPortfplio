/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<RequireRetirementDayIfInvalidValidator>>
 * 概要　　　　　　：スタッフが「無効（validFlag=9）」になっている場合、
 * 　　　　　　    　「無効年月日（staffRetirementday）」の入力が必須となる
 * 　　　　　　    　バリデーションロジックを定義したクラス。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者：瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */
package jp.co.kenfurni.staff.common.validator.logic;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jp.co.kenfurni.staff.common.validator.annotation.RequireRetirementDayIfInvalid;
import jp.co.kenfurni.staff.presentation.form.StaffForm;
/**
 * カスタムバリデーション：@RequireRetirementDayIfInvalid の実装クラス。
 * スタッフの「有効フラグ（validFlag）」が "9"（無効）ならば、
 * 「退職日（staffRetirementday）」が空でないことをチェックする。
 */
public class RequireRetirementDayIfInvalidValidator
implements ConstraintValidator<RequireRetirementDayIfInvalid, StaffForm> {

	/**
     * 実際のバリデーションロジックを定義するメソッド。
     *
     * @param form    バリデーション対象の StaffForm（入力フォーム全体）
     * @param context バリデーションコンテキスト（エラーメッセージの制御など）
     * @return        true = バリデーションOK / false = バリデーションNG（エラー発生）
     */
@Override
public boolean isValid(StaffForm form, ConstraintValidatorContext context) {
	if ("9".equals(form.getValidFlag())) {
        String retirementDay = form.getStaffRetirementday();
        if (retirementDay == null || retirementDay.trim().isEmpty()) {
            // デフォルトのバリデーションメッセージを staffRetirementday に紐づけ
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                   .addPropertyNode("staffRetirementday")  // ← これがないとフォームに表示されない
                   .addConstraintViolation();
            return false;
        }
    }
    return true;
}
}