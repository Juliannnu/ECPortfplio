package jp.co.kenfurni.staff.domain.entity;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class SendListEntity {
	
	/** <<発送予定年月日>> */
	private Date sendScheduleDay;
	
	/** <<郵便番号>> */
	private String memberPost;
 
	/** <<住所>> */
	private String memberAddress;
 
	/** <<電話番号>> */
	private String memberPhone;
 
	/** <<氏名>> */
	private String memberName;
 
	/** <<購入ID>> */
	private int purchaseId;
 
	/** <<購入日>> */
	private Date purchaseDay;
 
	/** <<支払方法>> */
	private int memberPayment;
 
	/** <<請求金額>> */
	private int usedPointTotalAmount;
 
	/** <<商品名>> */
	private String productName;
 
	/** <<数量>> */
	private int purchaseQuantity;
 
	/** <<購入価格>> */
	private int productPurchasePrice;
	
	/** <<リスト>> */
	private List<PurchaseItem> items = new ArrayList<>();
	
}


