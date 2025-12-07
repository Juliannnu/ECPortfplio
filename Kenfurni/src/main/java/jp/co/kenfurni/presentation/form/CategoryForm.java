/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：CategoryForm
 * 概要　　　　　　：カテゴリ情報を保持するフォームクラス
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
public class CategoryForm implements Serializable {
	
	/** <<大分類ID>> */
	private String categoryId;
	
	/** <<カテゴリー名>> */
	private String categoryName;
	
	/** <<有効/無効フラグ>> */
	private String validFlag;
	
}
