/**
 * ------------------------------------------------------------------------------
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<CreditFieldsValidator>>
 * 概要　　　　　　：会員登録・更新フォームの支払方法に応じた
 * 　　　　　　　　クレジットカード情報の入力チェックを行うバリデータクラス。
 *
 * 　　　　　　　　支払方法が「クレジット」の場合、以下の項目の必須チェックおよび
 * 　　　　　　　　形式チェックを行います：
 * 　　　　　　　　・クレジットカード種類（必須）
 * 　　　　　　　　・クレジットカード番号（10桁の半角数字）
 * 　　　　　　　　・名義（大文字ローマ字と半角スペースのみ）
 * 　　　　　　　　・セキュリティ番号（3～5桁の半角数字）
 *
 * 　　　　　　　　一方、支払方法が「現金」の場合は、上記項目が未入力であることを確認します。
 *
 * 　　　　　　　　バリデーションエラーがある場合は、該当項目に対してメッセージを追加します。
 * 
 * <変更履歴>
 * 変更日・変更者　：2025/06/26 作成者
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */
package jp.co.kenfurni.common.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jp.co.kenfurni.presentation.form.MemberForm;

/**
 * @author <<作成者>>
 * @version 1.0.0
 *
 */
public class CreditFieldsValidator implements ConstraintValidator<RequireCreditFieldsIfPaymentIsCredit, MemberForm> {

	/**
	 * 会員フォームの支払方法に応じて、クレジットカード情報のバリデーションを実行します。
	 *
	 * <p>支払方法が「クレジット（値が '1'）」の場合は、以下の項目に対して必須チェックおよび形式チェックを行います：
	 * <ul>
	 *   <li>creditType（未選択不可）</li>
	 *   <li>creditNumber（10桁の半角数字）</li>
	 *   <li>creditName（大文字アルファベットと半角スペースのみ）</li>
	 *   <li>creditSecurityNumber（3～5桁の半角数字）</li>
	 * </ul>
	 *
	 * <p>支払方法が「現金（値が '1' 以外）」の場合は、上記のクレジット関連項目が未入力であることをチェックします。
	 *
	 * @param form    対象の {@link MemberForm} 入力フォーム
	 * @param context バリデーションコンテキスト（エラーメッセージ構築用）
	 * @return バリデーションが成功した場合は {@code true}、失敗した場合は {@code false}
	 */
	@Override
	public boolean isValid(MemberForm form, ConstraintValidatorContext context) {
		System.out.println("CreditFieldsValidator is executing..."); // デバッグ用
		String payment = form.getMemberPayment();
		boolean valid = true;

		context.disableDefaultConstraintViolation();

		if ("1".equals(payment)) {
			System.out.println("creditType is クレジット");

			if (isBlank(form.getCreditType())) {
				System.out.println("creditType is missing");

				buildViolation(context, "creditType", "クレジットカード種類を選択してください");
				valid = false;
			}
			if (isBlank(form.getCreditNumber())) {
				buildViolation(context, "creditNumber", "クレジットカード番号を入力してください");
				valid = false;
			}
			if (!isBlank(form.getCreditNumber()) && !form.getCreditNumber().matches("^[0-9]{10}$")) {
				buildViolation(context, "creditNumber", "クレジットカード番号は10桁の数字を入力してください");
				valid = false;
			}
			if (isBlank(form.getCreditName())) {
				buildViolation(context, "creditName", "クレジットカード名義を入力してください");
				valid = false;
			}
			if (!isBlank(form.getCreditName()) && !form.getCreditName().matches("^[A-Z ]+$")) {
				buildViolation(context, "creditName", "クレジットカード名義は大文字のローマ字と半角スペース以外入力しないでください");
				valid = false;
			}
			if (isBlank(form.getCreditSecurityNumber())) {
				buildViolation(context, "creditSecurityNumber", "セキュリティー番号を入力してください");
				valid = false;
			}
			if (!isBlank(form.getCreditSecurityNumber()) && !form.getCreditSecurityNumber().matches("^[0-9]{3,5}$")) {
				buildViolation(context, "creditSecurityNumber", "セキュリティー番号は3～5桁の数字を入力してください");
				valid = false;
			}
		} else {
			if (isNotBlank(form.getCreditType())) {
				buildViolation(context, "creditType", "支払方法が現金の場合はクレジットカード種類を選択しないでください");
				valid = false;
			}
			if (isNotBlank(form.getCreditNumber())) {
				buildViolation(context, "creditNumber", "支払方法が現金の場合はクレジットカード番号を入力しないでください");
				valid = false;
			}
			if (isNotBlank(form.getCreditName())) {
				buildViolation(context, "creditName", "支払方法が現金の場合はクレジットカード名義を入力しないでください");
				valid = false;
			}
			if (isNotBlank(form.getCreditSecurityNumber())) {
				buildViolation(context, "creditSecurityNumber", "支払方法が現金の場合はセキュリティー番号を入力しないでください");
				valid = false;
			}
		}
		System.out.println("isValidメソッド" + valid); // デバッグ用
		return valid;
	}
	
	/**
	 * 指定された文字列が null または空文字（前後空白含む）であるかを判定します。
	 *
	 * @param s チェック対象の文字列
	 * @return 空または null の場合は {@code true}、それ以外は {@code false}
	 */
	private boolean isBlank(String s) {
		return s == null || s.trim().isEmpty();
	}

	/**
	 * 指定された文字列が null でも空文字でもないかを判定します。
	 *
	 * @param s チェック対象の文字列
	 * @return 非 null かつ空でない場合は {@code true}、それ以外は {@code false}
	 */
	private boolean isNotBlank(String s) {
		return !isBlank(s);
	}

	/**
	 * 指定されたプロパティに対して、カスタムバリデーションメッセージを構築します。
	 *
	 * @param context バリデーションコンテキスト
	 * @param field   バリデーションエラーを関連付けるフィールド名
	 * @param message 表示するエラーメッセージ
	 */
	private void buildViolation(ConstraintValidatorContext context, String field, String message) {
		context.buildConstraintViolationWithTemplate(message)
				.addPropertyNode(field)
				.addConstraintViolation();
	}
}
