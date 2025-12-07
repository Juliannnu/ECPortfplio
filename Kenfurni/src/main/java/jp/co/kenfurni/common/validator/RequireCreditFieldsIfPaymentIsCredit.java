/**
 * -----------------------------------------------------------------------------
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<RequireCreditFieldsIfPaymentIsCredit>>
 * 概要　　　　　　：支払方法が「クレジット」の場合に、クレジットカード情報の
 * 　　　　　　　　入力を必須とするバリデーションアノテーション。
 *
 * 　　　　　　　　本アノテーションは {@link jp.co.kenfurni.presentation.form.MemberForm}
 * 　　　　　　　　などのフォームクラスに付与され、バリデータークラス
 * 　　　　　　　　{@link CreditFieldsValidator} によって処理されます。
 *
 * 　　　　　　　　クレジット支払時に以下のフィールドが入力されているかを検証します：
 * 　　　　　　　　- クレジットカード種類（creditType）
 * 　　　　　　　　- クレジットカード番号（creditNumber）
 * 　　　　　　　　- クレジットカード名義（creditName）
 * 　　　　　　　　- セキュリティ番号（creditSecurityNumber）
 *
 * 　　　　　　　　一方、現金支払時にはこれらの項目が未入力であることを検証します。
 * 
 * <変更履歴>
 * 変更日・変更者　：2025/06/26 
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.common.validator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

/**
 * @author 
 * @version 1.0.0
 * 支払方法が「クレジット」の場合に、関連するクレジットカード情報の入力を必須とするバリデーションアノテーションです。
 *
 * <p>このアノテーションはクラス単位（例：フォームクラス）に付与し、{@link CreditFieldsValidator}
 * によって検証されます。</p>
 *
 * <p>以下のようなルールで動作します：</p>
 * <ul>
 *   <li>支払方法が「クレジット（値が "1"）」の場合：
 *     <ul>
 *       <li>クレジットカード種類（creditType）が必須</li>
 *       <li>クレジットカード番号（creditNumber）が10桁の半角数字であること</li>
 *       <li>名義（creditName）が大文字ローマ字と半角スペースのみであること</li>
 *       <li>セキュリティ番号（creditSecurityNumber）が3〜5桁の半角数字であること</li>
 *     </ul>
 *   </li>
 *   <li>支払方法が「現金（値が "1" 以外）」の場合：
 *     <ul>
 *       <li>上記クレジット情報がすべて未入力であること</li>
 *     </ul>
 *   </li>
 * </ul>
 *
 * <p>バリデーションに失敗した場合は、指定されたメッセージが表示されます。</p>
 *
 * @see CreditFieldsValidator
 */
@Documented
@Constraint(validatedBy = CreditFieldsValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface RequireCreditFieldsIfPaymentIsCredit {
	
	/**
     * バリデーションエラー時に表示されるデフォルトのメッセージを定義します。
     *
     * <p>このメッセージは、アノテーション使用側でカスタマイズしない限り、
     * バリデーション違反が発生したときに表示されます。</p>
     *
     * @return バリデーションエラーメッセージ（デフォルトは "クレジット情報をすべて入力してください"）
     */
    String message() default "クレジット情報をすべて入力してください";
    
    /**
     * バリデーショングループを指定します。
     *
     * <p>この要素は、バリデーション処理をグループ単位で制御する際に使用されます。
     * 通常はデフォルトグループが使用されますが、必要に応じて特定のグループに
     * この制約を適用することができます。</p>
     *
     * @return 適用対象のバリデーショングループ（デフォルトは空配列）
     */
    Class<?>[] groups() default {};
    
    /**
     * バリデーションのメタ情報を保持するために使用されるペイロードクラスを指定します。
     *
     * <p>この要素は通常のアプリケーション開発では使用されませんが、
     * バリデーションに関する追加情報をカスタムで付加したい場合に利用されます。</p>
     *
     * @return この制約に関連付けられるペイロードのクラス（デフォルトは空配列）
     */
    Class<? extends Payload>[] payload() default {};

}
