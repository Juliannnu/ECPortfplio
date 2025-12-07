/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：SearchKeywordForm
 * 概要　　　　　　：キーワード情報を保持するフォームクラス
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
public class SearchKeywordForm implements Serializable {
	
	/** <<会員ID>> */
	private String memberId;
	
	/** <<検索年月日>> */
	private String searchDay;
	
	/** <<フリーキーワード>> */
	private String keyword;
	
}
