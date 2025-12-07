package jp.co.kenfurni.staff.domain.entity;

import lombok.Data;

@Data
public class PurchaseItem {
	
	/** <<商品名>> */
	private String productName;
 
	/** <<数量>> */
	private int purchaseProductQuantity;
	
	/** <<商品価格>> */
	private int productPrice;
}
