/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：MemberHistoryProductListEntity
 * 概要　　　　　　：購入履歴を保持するエンティティ
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.domain.entity;

import lombok.Data;

/**	
 * @author 
 * @version 1.0.0	
 *	
 */	

@Data
public class MemberHistoryProductListEntity {
	
	/** <<購入ID>> */	
	private int purchaseId;
	
	/** <<明細番号>> */	
	private int purchaseIdNumber;
	
	/** <<商品ID>> */	
	private String productId;
	
	/** <<購入価格>> */	
	private int productPurchasePrice;
	
	/** <<購入数量>> */	
	private int purchaseQuantity;
}
