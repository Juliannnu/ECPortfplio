/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：StaffEntity
 * 概要　　　　　　：スタッフ情報を保持するエンティティ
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
public class StaffEntity {
	
	/** <<スタッフID>> */
	private String staffId;

	/** <<スタッフ氏名>> */
	private String staffName;

	/** <<スタッフ氏名(カナ)>> */
	private String staffKana;

	/** <<パスワード>> */
	private String staffPassword;
	
	/** <<権限フラグ>> */
	private int staffAuthorityFlag;
	
	/** <<登録年月日>> */
	private Date staffRegistday;
	
	/** <<無効年月日>> */
	private Date staffRetirementday;
	
	/** <<有効/無効フラグ>> */
	private int validFlag;

}
