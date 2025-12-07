package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import lombok.Data;

@Data
public class MemberHistoryProductListForm implements Serializable {
	
	/** <<購入ID>> */
	private String purchaseId;
	
	/** <<明細番号>> */
	private String purchaseIdNumber;
	
	/** <<商品ID>> */
	private String productId;
	
	/** <<購入価格 >> */
	private String productPurchasePrice;
	
	/** <<購入数量>> */
	private String purchaseQuantity;
	
}
