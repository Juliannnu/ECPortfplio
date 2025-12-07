/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<CalcCartNumService>>
 * 概要　　　　　　：カートの中の商品件数を計算する専用のサービス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.kenfurni.presentation.form.CartForm;

/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Service
public class CalcCartNumService {
	
	/**
	 * カート内商品の合計数量を計算するメソッド
	 *
	 * @param cartForm ユーザーのカートに入っている商品の情報リスト
	 * @return 商品数量の合計値（int型）
	 *
	 * 各CartFormオブジェクトから商品数量を取得し、
	 * 文字列から整数に変換して合計値を算出します。
	 */
	public int calcCartNum(List<CartForm> cartForm) {
		int count = 0;
		for(CartForm cart : cartForm) {
			count += Integer.parseInt(cart.getProductQuantity());
		}
		
		return count;
	}

}
