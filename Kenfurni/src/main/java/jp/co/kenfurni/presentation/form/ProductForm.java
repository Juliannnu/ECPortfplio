/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：ProductForm
 * 概要　　　　　　：商品情報を保持するフォームクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/11 
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.presentation.form;

import java.io.Serializable;

import lombok.Data;

/**	
 * @author 
 * @version 1.0.0	
 *	
 */	

@Data
public class ProductForm implements Serializable {
	
	/** <<商品ID>> */
	private String productId;
 
	/** <<商品名>> */
	private String productName;
 
	/** <<大分類ID>> */
	private String categoryId;
 
	/** <<中分類ID>> */
	private String subcategoryId;
 
	/** <<価格>> */
	private String productPrice;
 
	/** <<割引価格>> */
	private String productDiscountPrice;
 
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
	private String productSaleStartday;
 
	/** <<販売停止年月日>> */
	private String productSaleStopday;
 
	/** <<コメント>> */
	private String comment;
 
	/** <<有効/無効フラグ>> */
	private String validFlag;

}
