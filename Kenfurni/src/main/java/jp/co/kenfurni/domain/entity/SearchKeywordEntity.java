/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：SearchKeywordEntity
 * 概要　　　　　　：検索キーワードを保持するエンティティ
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.entity;


/**	
 * @author 
 * @version 1.0.0	
 *	
 */	

import java.sql.Timestamp;

import lombok.Data;

@Data
public class SearchKeywordEntity {
	
	/** <<会員ID>> */
	private int memberId;
	
	/** <<検索年月日>> */
	private Timestamp searchDay;
	
	/** <<フリーキーワード>> */
	private String keyword;
	
}
