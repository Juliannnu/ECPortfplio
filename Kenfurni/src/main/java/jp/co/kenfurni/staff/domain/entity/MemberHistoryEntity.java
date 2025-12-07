/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：MemberHistoryEntity
 * 概要　　　　　　：会員情報を保持するエンティティ
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.domain.entity;

import java.sql.Date;

import lombok.Data;
/**	
 * @author 
 * @version 1.0.0	
 *	
 */	

@Data
public class MemberHistoryEntity {
	
	/** <<購入ID>> */	
	private int purchaseId;
	
	/** <<会員ID>> */	
	private int memberId;
	
	/** <<使用ポイント>> */	
	private int usedPoint;
	
	/** <<合計金額>> */	
	private int totalAmount;
	
	/** <<ポイント使用後合計金額>> */	
	private int usedPointTotalAmount;
	
	/** <<購入/キャンセルフラグ>> */	
	private int cancelFlag;
	
	/** <<購入年月日>> */	
	private Date purchaseDay;
	
	/** <<発送年月日>> */	
	private Date sentDay;
	
	/** <<キャンセル年月日>> */	
	private Date cancelDay;
	
	/** <<有効/無効フラグ>> */	
	private int validFlag ;
}
