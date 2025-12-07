package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jp.co.kenfurni.common.util.MessageList;
import jp.co.kenfurni.staff.common.validator.annotation.RequireRetirementDayIfInvalid;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup1;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup2;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup3;
import lombok.Data;

@Data
/** <<無効チェックバリデーション>> */
@RequireRetirementDayIfInvalid(groups = ValidGroup3.class)
public class StaffForm implements Serializable {

	/** <<スタッフID>> */
	@NotEmpty(message = MessageList.MSG_ERR_501 ,groups=ValidGroup1.class) // 社員ID、パスワードは必須入力です。
	private String staffId;

	/** <<スタッフ氏名>> */
	@NotEmpty(message = MessageList.MSG_ERR_545,groups=ValidGroup2.class) // 社員名は必須入力です。
	private String staffName;

	/** <<スタッフ氏名(カナ)>> */
	@NotEmpty(message = MessageList.MSG_ERR_546,groups=ValidGroup2.class) // 社員名(カナ)は必須入力です。
	@Pattern(regexp = "^[\\u30A0-\\u30FF]+$", message = "カタカナで入力してください",groups=ValidGroup3.class) // 全角カタカナ
	private String staffKana;

	/** <<パスワード>> */
	@NotEmpty(message = MessageList.MSG_ERR_523,groups= {ValidGroup1.class,ValidGroup2.class}) // パスワードは必須入力です。
	@Size(min = 10, message = MessageList.MSG_ERR_525,groups=ValidGroup3.class) // 10文字以上
	private String staffPassword;

	/** <<権限フラグ>> */
	@NotEmpty(message = "権限は必須入力です",groups=ValidGroup2.class) // MessageList に未登録なら直接記述
	private String staffAuthorityFlag;

	/** <<登録年月日>> */
	@NotEmpty(message = MessageList.MSG_ERR_552,groups=ValidGroup2.class) // 登録年月日は必須入力です。
	@Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = MessageList.MSG_ERR_549,groups=ValidGroup3.class) // yyyy-MM-dd形式
	private String staffRegistday;

	/** <<無効年月日>> */
	private String staffRetirementday;

	/** <<有効/無効フラグ>> */
	private String validFlag;
	
}
