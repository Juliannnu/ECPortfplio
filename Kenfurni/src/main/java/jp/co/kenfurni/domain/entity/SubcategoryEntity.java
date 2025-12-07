/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：SubcategoryEntity
 * 概要　　　　　　：サブカテゴリを保持するエンティティ
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.domain.entity;

import lombok.Data;

/**	
 * @author 
 * @version 1.0.0	
 *	
 */	

@Data
public class SubcategoryEntity {
	
	/** <<大分類ID>> */	
	private String categoryId;
	
	/** <<中分類ID>> */	
	private String subcategoryId;
	
	/** <<カテゴリー名>> */	
	private String subcategoryName;
	
	/** <<有効/無効フラグ>> */	
	private int validFlag;
}
