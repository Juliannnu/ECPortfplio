package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import lombok.Data;

@Data
public class ProductSendForm implements Serializable {
	
	/**<<購入ID>> */
	private String purchaseId;
	
	/** <<明細番号>> */
	private String purchaseIdNumber;
	
	/** <<会員ID>> */
	private String memberId;
	
	/** <<購入年月日>> */
	private String purchaseDay;
	
	/** <<商品ID>> */
	private String productId;
	
	/** <<購入数量>> */
	private String purchaseProductQuantity;
	
	/** <<支払方法>> */
	private String memberPayment;
	
	/** <<発送指定>> */
	private String designation;
	
	/** <<発送予定年月日>> */
	private String sendScheduleDay;
	
	/** <<発送済年月日>> */
	private String sentDay;
}
