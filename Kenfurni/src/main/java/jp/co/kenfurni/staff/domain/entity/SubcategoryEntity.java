/**
 * ------------------------------------------------------------------------------ 
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<SubcategoryEntity>>
 * 概要　　　　　　：中分類（サブカテゴリ）情報を保持するエンティティクラス。
 *                    大分類ID、中分類ID、サブカテゴリ名、有効フラグを管理する。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------ 
 */
package jp.co.kenfurni.staff.domain.entity;

import lombok.Data;

/**
 * @author <<作成者 瀬浪ゆりあ>>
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
