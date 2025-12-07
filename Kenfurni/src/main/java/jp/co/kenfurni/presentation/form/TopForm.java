/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<TopForm>>
 * 概要　　　　　　：トップ画面で扱うデータを管理するフォームクラス。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者 瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.presentation.form;

import java.io.Serializable;

import lombok.Data;

/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Data
public class TopForm implements Serializable {
	/** <<大分類ID>> */
	private String categoryId;
	/** <<大分類名 >> */
	private String categoryName;
	/** <<中分類ＩＤ>> */
	private String subcategoryId;
	/** <<中分類名>> */
	private String subcategoryName;
	/** <<商品ID>> */
	private String productId;
	/** <<商品名>> */
	private String productName;
	/** <<商品価格>> */
	private String productPrice;
	/** <<割引商品価格>> */
	private String productDiscountPrice;
	/** <<商品画像ファイル名>> */
	private String productImage;

	
	
}
