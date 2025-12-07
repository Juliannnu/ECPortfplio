package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jp.co.kenfurni.common.validator.groups.ValidGroup1;
import jp.co.kenfurni.common.validator.groups.ValidGroup2;
import lombok.Data;

@Data
public class MemberForm implements Serializable {

	/** <<会員ID>> */
	private String memberId;

	/** <<メールアドレス>> */
	@NotEmpty(message = "メールアドレスを入力してください。", groups = ValidGroup1.class)
	@Email(message = "メールアドレスではありません", groups = ValidGroup2.class)
	private String memberMail;

	/** <<名前>> */
	@NotEmpty(message = "名前を入力してください。", groups = ValidGroup1.class)
	private String memberName;

	/** <<名前(カナ) >> */
	@NotEmpty(message = "フリガナを入力してください。", groups = ValidGroup1.class)
	private String memberKana;

	/** <<郵便番号>> */
	//@NotEmpty(message = "郵便番号はハイフンなしで入力してください。", groups = ValidGroup1.class)
	//@Pattern(regexp = "^[0-9]{7}}$", message = "郵便番号はハイフンなしで入力してください" + "", groups = ValidGroup2.class)
	private String memberPost;

	/** <<住所>> */
	@NotEmpty(message = "住所を入力してください。", groups = ValidGroup1.class)
	private String memberAddress;

	/** <<電話番号>> */
	@NotEmpty(message = "電話番号はハイフンなしで入力してください。", groups = ValidGroup1.class)
	private String memberPhone;

	/** <<生年月日>> */
	@NotEmpty(message = "生年月日をyyyy/mm/dd形式で入力してください。", groups = ValidGroup1.class)
	private String memberBirthday;

	/** <<支払方法>> */
	private String memberPayment;

	/** <<クレジットカード種類>> */
	private String creditType;

	/** <<クレジットカード番号>> */
	@NotEmpty(message = "半角数値で入力してください。", groups = ValidGroup1.class)
	private String creditNumber;

	/** <<クレジットカードサイン名>> */
	@NotEmpty(message = "カードに表示されている名前を入力してください。", groups = ValidGroup1.class)
	private String creditName;

	/** <<セキュリティー番号>> */
	@NotEmpty(message = "カード裏面のセキュリティー番号を入力してください。", groups = ValidGroup1.class)
	private String creditSecurityNumber;

	/** <<パスワード>> */
	private String memberPassword;

	/** <<ポイント>> */
	private String memberPoint;

	/** <<入会年月日>> */
	private String signupDay;

	/** <<退会年月日>> */
	private String withdrawalDay;

	/** <<コメント>> */
	private String comment;

	/** <<有効/無効フラグ>> */
	private String validFlag;

		
		//新規で作成（）
		/** <<確認パスワード>> */
	
	private String confirmMemberPassword ;
	
	/**
		*パスワードと確認パスワードが一致しているか確認
		*//*
			
			@AssertTrue(message = "パスワードが一致しません")
			private boolean isPasswordMatch(){
			
			return memberPassword != null && memberPassword.equals(memberPassword);
			
			}*/

}
