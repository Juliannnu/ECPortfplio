/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　：kenfurni
 * プログラム和名：KEN Interior Shop
 * プログラム名　：SubcategoryForm
 * 概要　　　　　：中分類カテゴリ情報のフォームクラス。
 * 　　　　　　　：中分類に関する登録・更新処理で使用されるフォーム項目を保持する。
 * 　　　　　　　：主に画面からの入力値バインドや、サービス層へのデータ受け渡しに使用。
 *
 * <変更履歴>
 * 変更日　　　　：2025/06/17
 * 変更者　　　　：瀬浪ゆりあ 
 * 変更内容　　　：初版作成
 * ----------------------------------------------------------------------------
 */
package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import lombok.Data;

/**
 * @author <<作成者　瀬浪ゆりあ >>
 * @version 1.0.0
 *
 */
@Data
public class SubcategoryForm implements Serializable {
	
	/** <<大分類ID>> */
	private String categoryId;
	
	/** <<中分類ID>> */
	private String subcategoryId;
	
	/** <<カテゴリー名>> */
	private String subcategoryName;
	
	/** <<有効/無効フラグ>> */
	private String validFlag;
	
}
