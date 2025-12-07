/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：StaffForm
 * 概要　　　　　　：スタッフ情報を保持するフォームクラス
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
public class StaffForm implements Serializable {

	/** <<スタッフID>> */
	private String staffId;

	/** <<スタッフ氏名>> */
	private String staffName;

	/** <<スタッフ氏名(カナ)>> */
	private String staffKana;

	/** <<パスワード>> */
	private String staffPassword;
	
	/** <<権限フラグ>> */
	private String staffAuthorityFlag;
	
	/** <<登録年月日>> */
	private String staffRegistday;
	
	/** <<無効年月日>> */
	private String staffRetirementday;
	
	/** <<有効/無効フラグ>> */
	private String validFlag;
	
}
