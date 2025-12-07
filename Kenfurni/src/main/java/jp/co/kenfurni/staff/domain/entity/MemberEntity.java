/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：MemberEntity
 * 概要　　　　　　：会員情報を保持するエンティティ
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.domain.entity;

import java.sql.Date;

import lombok.Data;

/**	
 * @author 
 * @version 1.0.0	
 *	
 */	
@Data
public class MemberEntity {
	
	/** <<会員ID>> */	
	private int memberId;
	
	/** <<メールアドレス>> */	
	private String memberMail;
	
	/** <<名前>> */	
	private String memberName;
	
	/** <<名前(カナ)>> */	
	private String memberKana;
	
	/** <<郵便番号>> */	
	private String memberPost;
	
	/** <<住所>> */	
	private String memberAddress;
	
	/** <<電話番号>> */	
	private String memberPhone;
	
	/** <<生年月日>> */	
	private Date memberBirthday;
	
	/** <<支払方法>> */	
	private int memberPayment;
	
	/** <<クレジットカード種類>> */	
	private int creditType;
	
	/** <<クレジットカード番号>> */	
	private String creditNumber;
	
	/** <<クレジットカードサイン名>> */	
	private String creditName;
	
	/** <<セキュリティー番号>> */	
	private String creditSecurityNumber;
	
	/** <<パスワード>> */	
	private String memberPassword ;
	
	/** <<ポイント>> */	
	private int memberPoint ;
	
	/** <<入会年月日>> */	
	private Date signupDay ;
	
	/** <<退会年月日>> */	
	private Date withdrawalDay ;
	
	/** <<コメント>> */	
	private String comment ;
	
	/** <<有効/無効フラグ>> */	
	private int validFlag ;
}
