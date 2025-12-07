package jp.co.kenfurni.presentation.form;

import java.io.Serializable;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jp.co.kenfurni.common.annotation.PasswordMatchCheck;
import jp.co.kenfurni.common.util.MessageList;
import jp.co.kenfurni.common.validator.RequireCreditFieldsIfPaymentIsCredit;
import jp.co.kenfurni.common.validator.groups.ValidGroup1;
import jp.co.kenfurni.common.validator.groups.ValidGroup2;
import jp.co.kenfurni.common.validator.groups.ValidGroup5;
import jp.co.kenfurni.common.validator.groups.ValidGroupForMenberModify1;
import jp.co.kenfurni.common.validator.groups.ValidGroupForMenberModify2;
import jp.co.kenfurni.common.validator.groups.ValidGroupForMenberModify3;
import jp.co.kenfurni.common.validator.groups.ValidGroupForMenberModify4;
import lombok.Data;

@Data
@RequireCreditFieldsIfPaymentIsCredit(groups = {ValidGroup2.class,ValidGroupForMenberModify3.class})
@PasswordMatchCheck(message = MessageList.MSG_ERR_021, groups = {ValidGroup2.class, ValidGroupForMenberModify2.class})
public class MemberForm implements Serializable {

	/** <<会員ID>> */
	private String memberId;

	/** <<メールアドレス>> */
	@NotEmpty(message = MessageList.MSG_ERR_017, groups = {ValidGroup1.class, ValidGroupForMenberModify3.class})
	@Email(message = MessageList.MSG_ERR_038, groups = ValidGroup2.class)
	private String memberMail;

	/** <<名前>> */
	@NotEmpty(message = MessageList.MSG_ERR_008, groups = {ValidGroup1.class, ValidGroupForMenberModify3.class})
	private String memberName;

	/** <<名前(カナ) >> */
	@NotEmpty(message = MessageList.MSG_ERR_009, groups = {ValidGroup1.class, ValidGroupForMenberModify3.class})
	private String memberKana;

	/** <<郵便番号>> */
	@NotEmpty(message = MessageList.MSG_ERR_010, groups = {ValidGroup1.class, ValidGroupForMenberModify3.class})
	@Pattern(regexp = "^[0-9]{7}$", message = MessageList.MSG_ERR_011, groups = {ValidGroup2.class, ValidGroupForMenberModify4.class})
	private String memberPost;

	/** <<住所>> */
	@NotEmpty(message = MessageList.MSG_ERR_012, groups = {ValidGroup1.class, ValidGroupForMenberModify3.class})
	private String memberAddress;

	/** <<電話番号>> */
	@NotEmpty(message = MessageList.MSG_ERR_013, groups = {ValidGroup1.class, ValidGroupForMenberModify3.class})
	@Pattern(regexp = "^[0-9]{10,11}$", message = MessageList.MSG_ERR_014, groups = {ValidGroup2.class, ValidGroupForMenberModify4.class})
	private String memberPhone;

	/** <<生年月日>> */
	@NotEmpty(message = MessageList.MSG_ERR_015, groups = {ValidGroup1.class, ValidGroupForMenberModify3.class})
	@Pattern(regexp = "^[0-9]{8}$", message = MessageList.MSG_ERR_016, groups = {ValidGroup2.class, ValidGroupForMenberModify4.class})
	private String memberBirthday;

	/** <<支払方法>> */
	@NotEmpty(message = MessageList.MSG_ERR_040, groups = {ValidGroup1.class, ValidGroupForMenberModify3.class})
	private String memberPayment;
	
	/** <<クレジットカード種類>> */
	private String creditType;

	/** <<クレジットカード番号>> */
	//@NotEmpty(message = MessageList.MSG_ERR_023, groups = ValidGroup1.class)
	private String creditNumber;

	/** <<クレジットカードサイン名>> */
	//@NotEmpty(message = MessageList.MSG_ERR_024, groups = ValidGroup1.class)
	private String creditName;

	/** <<セキュリティー番号>> */
	@NotEmpty(message = MessageList.MSG_ERR_025, groups = {ValidGroup5.class})
	private String creditSecurityNumber;

	/** <<パスワード>> */
	@NotEmpty(message = MessageList.MSG_ERR_019, groups = {ValidGroup1.class, ValidGroupForMenberModify1.class})
    @Size(min = 10, message = MessageList.MSG_ERR_020,groups = {ValidGroup2.class, ValidGroupForMenberModify2.class})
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

	private String confirmMemberPassword;

	/**
	*パスワードと確認パスワードが一致しているか確認
	*/
	
	public boolean isPasswordMatch() {

		return memberPassword != null && memberPassword.equals(confirmMemberPassword);

	}

}
