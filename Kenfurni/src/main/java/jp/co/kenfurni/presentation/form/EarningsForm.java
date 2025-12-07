/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：EarningsForm
 * 概要　　　　　　：売上情報を保持するフォームクラス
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
public class EarningsForm implements Serializable {
	
	/**<<西暦年>> */
	private String year;
	
	/** <<大分類ID>> */
	private String categoryId;
	
	/** <<中分類ID>> */
	private String subcategoryId;
	
	/** <<商品ID>> */
	private String productId;
	
	/** <<売上個数(1月)>> */
	private String salesCount01;
	
	/** <<売上金額(1月)>> */
	private String salesAmount01;
	
	/** <<売上個数(2月)>> */
	private String salesCount02;
	
	/** <<売上金額(2月)>> */
	private String salesAmount02;
	
	/** <<売上個数(3月)>> */
	private String salesCount03;
	
	/** <<売上金額(3月)>> */
	private String salesAmount03;
	
	/** <<売上個数(4月)>> */
	private String salesCount04;
	
	/** <<売上金額(4月)>> */
	private String salesAmount04;
	
	/** <<売上個数(5月)>> */
	private String salesCount05;
	
	/** <<売上金額(5月)>> */
	private String salesAmount05;
	
	/** <<売上個数(6月)>> */
	private String salesCount06;
	
	/** <<売上金額(6月)>> */
	private String salesAmount06;
	
	/** <<売上個数(7月)>> */
	private String salesCount07;
	
	/** <<売上金額(7月)>> */
	private String salesAmount07;
	
	/** <<売上個数(8月)>> */
	private String salesCount08;
	
	/** <<売上金額(8月)>> */
	private String salesAmount08;
	
	/** <<売上個数(9月)>> */
	private String salesCount09;
	
	/** <<売上金額(9月)>> */
	private String salesAmount09;
	
	/** <<売上個数(10月)>> */
	private String salesCount10;
	
	/** <<売上金額(10月)>> */
	private String salesAmount10;
	
	/** <<売上個数(11月)>> */
	private String salesCount11;
	
	/** <<売上金額(11月)>> */
	private String salesAmount11;
	
	/** <<売上個数(12月)>> */
	private String salesCount12;
	
	/** <<売上金額(12月)>> */
	private String salesAmount12;
	
}
