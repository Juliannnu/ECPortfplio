package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import lombok.Data;

@Data
public class ProductStockForm implements Serializable {
	
	/** <<商品ID>> */
	private String productId;
	
	/** <<在庫数>> */
	private String productStock;

}
