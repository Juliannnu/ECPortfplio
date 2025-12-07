/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：MemberHistoryProductListForm
 * 概要　　　　　　：会員情報を保持するフォームクラス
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
