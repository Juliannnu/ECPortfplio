package jp.co.kenfurni.staff.common.session;

import java.io.Serializable;

import lombok.Data;

@Data
public class StaffLoginSession implements Serializable {
	
	/** <<スタッフID>> */
	private int staffId;
	
	private String staffName;
	
	private int staffAuthorityFlag;
}
