package jp.co.kenfurni.staff.domain.entity;

import java.sql.Date;

import lombok.Data;

@Data
public class ProductEntity {
	
	/** <<商品ID>> */
	private String productId;
 
	/** <<商品名>> */
	private String productName;
 
	/** <<大分類ID>> */
	private String categoryId;
 
	/** <<中分類ID>> */
	private String subcategoryId;
 
	/** <<価格>> */
	private int productPrice;
 
	/** <<割引価格>> */
	private int productDiscountPrice;
 
	/** <<画像ファイル名>> */
	private String productImage;
 
	/** <<サイズ>> */
	private String productSize;
 
	/** <<色>> */
	private String productColor;
 
	/** <<素材>> */
	private String productMaterial;
 
	/** <<重量>> */
	private String productWeight;
 
	/** <<梱包サイズ>> */
	private String productPackingsize;
 
	/** <<製造国>> */
	private String productManufacture;
 
	/** <<販売開始年月日>> */
	private Date productSaleStartday;
 
	/** <<販売停止年月日>> */
	private Date productSaleStopday;
 
	/** <<コメント>> */
	private String comment;
 
	/** <<有効/無効フラグ>> */
	private int validFlag;

}
