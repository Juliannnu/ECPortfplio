/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：EarningsEntity
 * 概要　　　　　　：売上個数、金額を保持するエンティティ
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.domain.entity;

import lombok.Data;

/**	
 * @author 
 * @version 1.0.0	
 *	
 */	
@Data
public class EarningsEntity {
	
	/**<<西暦年>> */
	private int year;
	
	/** <<大分類ID>> */
	private int categoryId;
	
	/** <<中分類ID>> */
	private int subcategoryId;
	
	/** <<商品ID>> */
	private String productId;
	
	/** <<売上個数(1月)>> */
	private int salesCount01;
	
	/** <<売上金額(1月)>> */
	private int salesAmount01;
	
	/** <<売上個数(2月)>> */
	private int salesCount02;
	
	/** <<売上金額(2月)>> */
	private int salesAmount02;
	
	/** <<売上個数(3月)>> */
	private int salesCount03;
	
	/** <<売上金額(3月)>> */
	private int salesAmount03;
	
	/** <<売上個数(4月)>> */
	private int salesCount04;
	
	/** <<売上金額(4月)>> */
	private int salesAmount04;
	
	/** <<売上個数(5月)>> */
	private int salesCount05;
	
	/** <<売上金額(5月)>> */
	private int salesAmount05;
	
	/** <<売上個数(6月)>> */
	private int salesCount06;
	
	/** <<売上金額(6月)>> */
	private int salesAmount06;
	
	/** <<売上個数(7月)>> */
	private int salesCount07;
	
	/** <<売上金額(7月)>> */
	private int salesAmount07;
	
	/** <<売上個数(8月)>> */
	private int salesCount08;
	
	/** <<売上金額(8月)>> */
	private int salesAmount08;
	
	/** <<売上個数(9月)>> */
	private int salesCount09;
	
	/** <<売上金額(9月)>> */
	private int salesAmount09;
	
	/** <<売上個数(10月)>> */
	private int salesCount10;
	
	/** <<売上金額(10月)>> */
	private int salesAmount10;
	
	/** <<売上個数(11月)>> */
	private int salesCount11;
	
	/** <<売上金額(11月)>> */
	private int salesAmount11;
	
	/** <<売上個数(12月)>> */
	private int salesCount12;
	
	/** <<売上金額(12月)>> */
	private int salesAmount12;
	
}
