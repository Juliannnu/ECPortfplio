/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　：kenfurni
 * プログラム和名：KEN Interior Shop
 * プログラム名　：CategoryForm
 * 概要　　　　　：大分類・中分類カテゴリ情報のフォームクラス。
 * 　　　　　　　：カテゴリ登録・編集画面におけるフォーム入力項目を保持し、
 * 　　　　　　　：画面からの入力データの受け渡しやバリデーションに使用される。
 * 　　　　　　　：バリデーショングループに応じて項目の必須チェックを制御。
 *
 * <変更履歴>
 * 変更日　　　　：2025/06/17
 * 変更者　　　　：瀬浪ゆりあ 
 * 変更内容　　　：初版作成
 * ----------------------------------------------------------------------------
 */
package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup1;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup2;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup3;
import lombok.Data;

/**
 * @author <<作成者　瀬浪ゆりあ >>
 * @version 1.0.0
 *
 */
@Data
public class CategoryForm implements Serializable {
	@NotBlank(message="大分類が選択されていません。", groups=ValidGroup3.class)
	/** <<大分類ID>> */
	private String categoryId;
	
	@NotBlank(message="大分類名は必須です。", groups= ValidGroup1.class)	
	/** <<カテゴリー名>> */
	private String categoryName;
	
	/** <<中分類ID>> */
	private String subcategoryId;
	
	@NotBlank(message="中分類名は必須です。", groups= {ValidGroup2.class, ValidGroup3.class})
	/** <<中分類名>> */
	private String subcategoryName;
	
	/** <<有効/無効フラグ>> */
	private String validFlag;
	
	/** <<有効/無効フラグ(大分類)>> */
	private String cValidFlag;
	
	/** <<有効/無効フラグ(中分類)>> */
	private String sValidFlag;
	
}
