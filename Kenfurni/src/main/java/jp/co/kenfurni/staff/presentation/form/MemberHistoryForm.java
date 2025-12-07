package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import lombok.Data;

@Data
public class MemberHistoryForm implements Serializable {
	
	/** <<購入ID>> */
	private String purchaseId;
	
	/** <<会員ID>> */
	private String memberId;
	
	/** <<使用ポイント>> */
	private String usedPoint;
	
	/** <<合計金額 >> */
	private String totalAmount;
	
	/** <<ポイント使用後合計金額>> */
	private String usedPointTotalAmount;
	
	/** <<購入/キャンセルフラグ>> */
	private String cancelFlag;
	
	/** <<購入年月日>> */
	private String purchaseDay;
	
	/** <<発送年月日>> */
	private String sentDay;
	
	/** <<キャンセル年月日>> */
	private String cancelDay;
	
	/** <<有効/無効フラグ>> */
	private String validFlag;
	
}
