/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseConfirmForm
 * 概要　　　　　　：購入確認に使用する情報を保持するフォームクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/11 チームC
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
public class PurchaseConfirmForm implements Serializable {
	
	/** <<商品ID>> */
	private String productId;
	
	/** <<商品名>> */
	private String productName;
	
	/** <<画像ファイル名>> */
	private String productImage;
	
	/** <<数量>> */
	private String productQuantity;
	
	/** <<価格>> */
	private String productPrice;
	
	/** <<割引価格>> */
	private String productDiscountPrice;

	// 表示用：小計（数量 × 割引価格）
	private String productSubtotal;
}
