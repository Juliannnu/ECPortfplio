/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<CartForm>>
 * 概要　　　　　　：カート追加された商品情報を保持
 *
 * <変更履歴>
 * 変更日・変更者　：<<20250611>> <<瀬浪ゆりあ>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.common.session;

import java.io.Serializable;

import lombok.Data;

@Data
public class LoginSession implements Serializable {
	
	/** 会員ID */
    private int memberId;

    /** 会員名（表示用） */
    private String memberName;

    /** 保有ポイント */
    private int memberPoint;
    
    /** カート件数 */
	/*    private int cartCount;*/
    
    /** 使用ポイント */
    private int usePoint;
    
    /** 合計価格 */
    private int totalPrice;
    
    /** ポイント使用後価格 */
    private int pointUseTotalPrice;
}
