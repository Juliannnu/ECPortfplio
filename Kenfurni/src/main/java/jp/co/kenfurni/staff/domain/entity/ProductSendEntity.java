package jp.co.kenfurni.staff.domain.entity;

import java.sql.Date;

import lombok.Data;

@Data
public class ProductSendEntity {
	
	/**<<購入ID>> */
	private int purchaseId;
	
	/** <<明細番号>> */
	private int purchaseIdNumber;
	
	/** <<会員ID>> */
	private int memberId;
	
	/** <<購入年月日>> */
	private Date purchaseDay;
	
	/** <<商品ID>> */
	private String productId;
	
	/** <<購入数量>> */
	private int purchaseProductQuantity;
	
	/** <<支払方法>> */
	private int memberPayment;
	
	/** <<発送指定>> */
	private int designation;
	
	/** <<発送予定年月日>> */
	private Date sendScheduleDay;
	
	/** <<発送済年月日>> */
	private Date sentDay;
	
}
