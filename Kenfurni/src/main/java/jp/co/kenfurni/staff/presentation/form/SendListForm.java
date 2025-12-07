package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import lombok.Data;

@Data
public class SendListForm implements Serializable {
	
	/** <<発送予定年月日>> */
	private String sendScheduleDay;
	
	/** <<郵便番号>> */
	private String memberPost;
 
	/** <<住所>> */
	private String memberAddress;
 
	/** <<電話番号>> */
	private String memberPhone;
 
	/** <<氏名>> */
	private String memberName;
 
	/** <<購入ID>> */
	private String purchaseId;
 
	/** <<購入日>> */
	private String purchaseDay;
 
	/** <<支払方法>> */
	private String memberPayment;
 
	/** <<請求金額>> */
	private String usedPointTotalAmount;
 
	/** <<商品名>> */
	private String productName;
 
	/** <<数量>> */
	private String purchaseQuantity;
 
	/** <<購入価格>> */
	private String productPurchasePrice;

}
