package jp.co.kenfurni.staff.domain.entity;

import lombok.Data;

@Data
public class ProductStockEntity {
	
	/** <<商品ID>> */
	private String productId;
	
	/** <<在庫数>> */
	private int productStock;

}
