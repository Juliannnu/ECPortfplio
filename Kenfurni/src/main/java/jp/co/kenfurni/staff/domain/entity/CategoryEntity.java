/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<CategoryEntity>>
 * 概要　　　　　　：カテゴリ情報（大分類）を保持するエンティティ
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.domain.entity;

import lombok.Data;

/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Data
public class CategoryEntity {
	/** <<大分類ID>> */	
	private String categoryId;
	
	/** <<カテゴリー名>> */	
	private String categoryName;
	
	/** <<有効/無効フラグ>> */	
	private int validFlag;
}
