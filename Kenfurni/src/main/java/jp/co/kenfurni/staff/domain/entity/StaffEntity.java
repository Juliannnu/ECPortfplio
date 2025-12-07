package jp.co.kenfurni.staff.domain.entity;

import java.sql.Date;

import lombok.Data;

@Data
public class StaffEntity {
	
	/** <<スタッフID>> */
	private String staffId;

	/** <<スタッフ氏名>> */
	private String staffName;

	/** <<スタッフ氏名(カナ)>> */
	private String staffKana;

	/** <<パスワード>> */
	private String staffPassword;
	
	/** <<権限フラグ>> */
	private int staffAuthorityFlag;
	
	/** <<登録年月日>> */
	private Date staffRegistday;
	
	/** <<無効年月日>> */
	private Date staffRetirementday;
	
	/** <<有効/無効フラグ>> */
	private int validFlag;

}
