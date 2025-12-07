/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：ProductSendEntity
 * 概要　　　　　　：購入情報を保持するエンティティ
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.entity;

import java.sql.Date;

import lombok.Data;

/**	
 * @author 
 * @version 1.0.0	
 *	
 */	

@Data
public class ProductSendEntity {
	
	/**<<購入ID>> */
	private int purchaseId;
	
	/** <<明細番号>> */
	private int purchaseIdNumber;
	
	/** <<会員ID>> */
	private int memberId;
	
	/** <<購入年月日>> */
	private Date purchaseDay;
	
	/** <<商品ID>> */
	private String productId;
	
	/** <<購入数量>> */
	private int purchaseProductQuantity;
	
	/** <<支払方法>> */
	private int memberPayment;
	
	/** <<発送指定>> */
	private int designation;
	
	/** <<発送予定年月日>> */
	private Date sendScheduleDay;
	
	/** <<発送済年月日>> */
	private Date sentDay;
	
}
