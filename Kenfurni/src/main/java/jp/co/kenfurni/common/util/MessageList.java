/**
 * ------------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<FileNameLists>>
 * 概要　　　　　　：システム内で使用するURLパスを管理するための定数クラス 
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.common.util;

public final class MessageList {
//ユーザー側	
	
	/** <<登録されました。以下の情報を大事に保管するようにしてください。>> */
	public static final String MSG_001 = "登録されました。以下の情報を大事に保管するようにしてください。";
	/**<<情報を更新しました。>>*/
	public static final String MSG_002 = "情報を更新しました。";
	/**<<退会しました。またのご利用をお待ちしております。>>*/
	public static final String MSG_003 = "退会しました。またのご利用をお待ちしております。";
	/**<<パスワードの再発行が完了しました。[前画面に戻る]ボタンを押して新しいパスワードでログインしなおしてください。>>*/
	public static final String MSG_004 = "パスワードの再発行が完了しました。[前画面に戻る]ボタンを押して新しいパスワードでログインしなおしてください。";
	/**<<購入履歴を削除しました。>>*/
	public static final String MSG_005 = "購入履歴を削除しました。";
	/**<<ご購入ありがとうございました。商品到着までしばらくお待ちください。購入商品をキャンセルする場合は、発送前までに購入履歴からキャンセル手続きを行ってください。>>*/
	public static final String MSG_006 = "ご購入ありがとうございました。商品到着までしばらくお待ちください。購入商品をキャンセルする場合は発送前までに購入履歴からキャンセル手続きを行ってください。";
	/**<<キャンセルしました。>>*/
	public static final String MSG_007 = "キャンセルしました。";

	/**<<該当する情報がありません。>>*/
	public static final String MSG_ERR_001 = "該当する情報がありません。";
	/**<<カートに商品が入っていません。>>*/
	public static final String MSG_ERR_002 = "カートに商品が入っていません。";
	/**<<ポイントは数値に入力してください。>>*/
	public static final String MSG_ERR_004 = "ポイントは数値に入力してください。";
	/**<<セキュリティー番号が正しくありません。>>*/
	public static final String MSG_ERR_007 = "セキュリティー番号が正しくありません。";
	/**<<名前は必須入力です。>>*/
	public static final String MSG_ERR_008 = "名前は必須入力です。";
	/**<<名前(カナ)は必須入力です。>>*/
	public static final String MSG_ERR_009 = "名前(カナ)は必須入力です。";
	/**<<郵便番号は必須入力です。>>*/
	public static final String MSG_ERR_010 = "郵便番号は必須入力です。";
	/**<<郵便番号は数値7桁で入力してください。>>*/
	public static final String MSG_ERR_011 = "郵便番号は数値7桁で入力してください。";
	/**<<住所は必須入力です。>>*/
	public static final String MSG_ERR_012 = "住所は必須入力です。";
	/**<<電話番号は必須入力です。>>*/
	public static final String MSG_ERR_013 = "電話番号は必須入力です。";
	/**<<電話番号は10桁以上の数値のみで入力してください。>>*/
	public static final String MSG_ERR_014 = "電話番号は10桁以上の数値のみで入力してください。";
	/**<<生年月日は必須入力です。>>*/
	public static final String MSG_ERR_015 = "生年月日は必須入力です。";
	/**<<生年月日が正しくありません。>>*/
	public static final String MSG_ERR_016 = "生年月日が正しくありません。";
	/**<<メールアドレスは必須入力です。>>*/
	public static final String MSG_ERR_017 = "メールアドレスは必須入力です。";
	/**<<既に登録済みのメールアドレスです。>>*/
	public static final String MSG_ERR_018 = "既に登録済みのメールアドレスです。";
	/**<<パスワードは必須入力です。>>*/
	public static final String MSG_ERR_019 = "パスワードは必須入力です。";
	/**<<パスワードは10文字以上で設定してください。>>*/
	public static final String MSG_ERR_020 = "パスワードは10文字以上で設定してください。";
	/**<<パスワードと確認パスワードが異なります。>>*/
	public static final String MSG_ERR_021 = "パスワードと確認パスワードが異なります。";
	/**<<クレジットカード番号を入力してください。>>*/
	public static final String MSG_ERR_023 = "クレジットカード番号を入力してください。";
	/**<<クレジットカードサイン名を入力してください。>>*/
	public static final String MSG_ERR_024 = "クレジットカードサイン名を入力してください。";
	/**<<セキュリティー番号を入力してください。>>*/
	public static final String MSG_ERR_025 = "セキュリティー番号を入力してください。";
	/**<<未発送の商品があるために退会できません。>>*/
	public static final String MSG_ERR_026 = "未発送の商品があるために退会できません。";
	/**<<購入履歴はありません。>>*/
	public static final String MSG_ERR_027 = "購入履歴はありません。";
	/**<<ユーザー名、もしくはメールアドレス、パスワードは必須入力です。>>*/
	public static final String MSG_ERR_029 = "ユーザー名、もしくはメールアドレス、パスワードは必須入力です";
	/**<<認証できませんでした。入力内容を確認して再度ログインしてください。>>*/
	public static final String MSG_ERR_030 = "認証できませんでした。入力内容を確認して再度ログインしてください。";
	/**<<購入するためにはログイン、もしくは会員登録が必要です。>>*/
	public static final String MSG_ERR_031 = "購入するためにはログイン、もしくは会員登録が必要です。";
	/**<<保有ポイント以上に入力することはできません。>>*/
	public static final String MSG_ERR_032 = "保有ポイント以上に入力することはできません。";
	/**<<購入額より多いポイントの使用はできません。>>*/
	public static final String MSG_ERR_033 = "購入額より多いポイントの使用はできません。";
	/**<<希望着日を入力してください。>>*/
	public static final String MSG_ERR_034 = "希望着日を入力してください。";
	/**<<希望着日が正しくありません。>>*/
	public static final String MSG_ERR_035 = "希望着日が正しくありません。";
	/**<<希望着日は本日より3日以降で入力してください。>>*/
	public static final String MSG_ERR_036 = "希望着日は本日より3日以降で入力してください。";
	/**<<ユーザー名、もしくはパスワードは必須入力です。>>*/
	public static final String MSG_ERR_037 = "ユーザー名、もしくはパスワードは必須入力です。";
	/**<<メールアドレスではありません>>*/
	public static final String MSG_ERR_038 = "メールアドレスではありません";
	/**<<生年月日をyyyymmdd形式で入力してください。>>*/
	public static final String MSG_ERR_039 = "生年月日をyyyymmdd形式で入力してください。";
	/**<<支払方法を選択してください>>*/
	public static final String MSG_ERR_040 = "支払方法を選択してください";
	
	/**<<システムエラーが発生しました。サイト管理者に問い合わせしてください。>>*/
	public static final String MSG_ABN_001 = "システムエラーが発生しました。サイト管理者に問い合わせしてください。";
	/**<<セッションがタイムアウトしました。最初からやり直してください。>>*/
	public static final String MSG_ABN_002 = "セッションがタイムアウトしました。最初からやり直してください。";
	/**<<ログイン情報を確認できませんでした。最初からやり直してください。>>*/
	public static final String MSG_ABN_003 = "ログイン情報を確認できませんでした。最初からやり直してください。";
	
//管理側
	
	/**<<発送済みに更新しました。集荷の準備をしてください。。>>*/
	public static final String MSG_501 = "発送済みに更新しました。集荷の準備をしてください。";
	/**<<カテゴリー情報を登録しました。。>>*/
	public static final String MSG_502 = "カテゴリー情報を登録しました。";
	/**<<カテゴリー情報が更新されました。。>>*/
	public static final String MSG_503 = "カテゴリー情報が更新されました。";
	/**<<商品情報を登録しました。。>>*/
	public static final String MSG_504 = "商品情報を登録しました。";
	/**<<社員情報が更新されました。>>*/
	public static final String MSG_507 = "社員情報が更新されました。";
	/**<<在庫が更新されました。>>*/
	public static final String MSG_508 = "在庫が更新されました。";
	/**<<まだ中分類情報が登録されていません。>>*/
	public static final String MSG_509 = "まだ中分類情報が登録されていません。";
	/**<<商品情報を更新しました。。>>*/
	public static final String MSG_510 = "商品情報を更新しました。";
	/**<<商品情報を無効にしました。>*/
	public static final String MSG_511 = "商品情報を無効にしました。";
	/**<<社員情報を登録しました。。>>*/
	public static final String MSG_512 = "社員情報を登録しました。";
	/**<<会員情報を更新しました。。>>*/
	public static final String MSG_513 = "会員情報を更新しました。";
	
	/**<<社員ID、パスワードは必須入力です。>>*/
	public static final String MSG_ERR_501 = "社員ID、パスワードは必須入力です。";
	/**<<認証できませんでした。入力内容を確認して再度ログインしてください。>>*/
	public static final String MSG_ERR_502 = "認証できませんでした。入力内容を確認して再度ログインしてください。";
	/**<<該当情報がありません。>>*/
	public static final String MSG_ERR_503 = "該当情報がありません。";
	/**<<カテゴリー名は必須入力です。>>*/
	public static final String MSG_ERR_504 = "カテゴリー名は必須入力です。";
	/**<<登録データがありません。>>*/
	public static final String MSG_ERR_505 = "登録データがありません";
	/**<<中分類が登録されているために削除できません。>>*/
	public static final String MSG_ERR_506 = "中分類が登録されているために削除できません。";
	/**<<中分類に紐づく商品があるため削除できません。>>*/
	public static final String MSG_ERR_507 = "中分類に紐づく商品があるため削除できません。";
	/**<<商品名は必須入力です。>>*/
	public static final String MSG_ERR_508 = "商品名は必須入力です。";
	/**<<価格は必須入力です。>>*/
	public static final String MSG_ERR_509 = "価格は必須入力です。";
	/**<<カテゴリー(大分類)を選択してください。>>*/
	public static final String MSG_ERR_510 = "カテゴリー(大分類)を選択してください。";
	/**<<カテゴリー(中分類)を選択してください。>>*/
	public static final String MSG_ERR_511 = "カテゴリー(中分類)を選択してください。";
	/**<<同じカテゴリーに同名の商品が登録済みです。>>*/
	public static final String MSG_ERR_512 = "同じカテゴリーに同名の商品が登録済みです。";
	/**<<発売開始年月日は必須入力です。>>*/
	public static final String MSG_ERR_518 = "発売開始年月日は必須入力です。";
	/**<<発売開始年月日が正しくありません。>>*/
	public static final String MSG_ERR_519 = "発売開始年月日が正しくありません。";
	/**<<在庫数が0でないために削除できません。>>*/
	public static final String MSG_ERR_520 = "在庫数が0でないために削除できません。";
	/**<<未発送の商品のために削除できません。>>*/
	public static final String MSG_ERR_521 = "未発送の商品のために削除できません。";
	/**<<パスワードは必須入力です。>>*/
	public static final String MSG_ERR_523 = "パスワードは必須入力です。";
	/**<<既に使用されている社員IDです。>>*/
	public static final String MSG_ERR_524 = "既に使用されている社員IDです。";
	/**<<パスワードは10文字以上で設定してください。。>>*/
	public static final String MSG_ERR_525 = "パスワードは10文字以上で設定してください。";
	/**<<年月日の入力が正しくありません。>>*/
	public static final String MSG_ERR_526 = "年月日の入力が正しくありません。";
	/**<<未発送の注文はありません。>>*/
	public static final String MSG_ERR_527 = "未発送の注文はありません。";
	/**<<発送対象が1件もチェックされていません。>>*/
	public static final String MSG_ERR_528 = "発送対象が1件もチェックされていません。";
	/**<<発送済みデータを検索する場合は年月日を省略することはできません。>>*/
	public static final String MSG_ERR_529 = "発送済みデータを検索する場合は年月日を省略することはできません。";
	/**<<発送済みの注文はありません。>>*/
	public static final String MSG_ERR_530 = "発送済みの注文はありません。";
	/**<<在庫数を空欄にすることはできません。>>*/
	public static final String MSG_ERR_531 = "在庫数を空欄にすることはできません。";
	/**<<在庫数には数値を入力してください。>>*/
	public static final String MSG_ERR_532 = "在庫数には数値を入力してください。";
	/**<<在庫数にマイナスの数値を入力することはできません。>>*/
	public static final String MSG_ERR_533 = "在庫数にマイナスの数値を入力することはできません。";
	/**<<在庫数を空欄にすることはできません。>>*/
    public static final String MSG_ERR_534 = "該当する会員情報はありません。";
	/**<<同じ名称が既に登録されています。>>*/
	public static final String MSG_ERR_535 = "同じ名称が既に登録されています。";
	/**<<大分類が選択されていません。>>*/
	public static final String MSG_ERR_536 = "大分類が選択されていません。";
	/**<<無効が選択された場合、停止開始年月日は必須入力です。>>*/
	public static final String MSG_ERR_537 = "無効が選択された場合、停止開始年月日は必須入力です。";
	/**<<停止開始年月日が正しくありません。>>*/
	public static final String MSG_ERR_538 = "停止開始年月日が正しくありません。";
	/**<<価格には数値を入力してください。>>*/
	public static final String MSG_ERR_539 = "価格には数値を入力してください。";
	/**<<価格にマイナスの数値を入力することはできません>>*/
	public static final String MSG_ERR_540 = "価格にマイナスの数値を入力することはできません";
	/**<<割引価格には数値を入力してください。>>*/
	public static final String MSG_ERR_541 = "割引価格には数値を入力してください。";
	/**<<割引価格にマイナスの数値を入力することはできません。>>*/
	public static final String MSG_ERR_542 = "割引価格にマイナスの数値を入力することはできません。";
	/**<<価格を超える割引価格を入力することはできません。>>*/
	public static final String MSG_ERR_543 = "価格を超える割引価格を入力することはできません。";
	/**<<有効が選択された場合、停止年月日は入力できません。>>*/
	public static final String MSG_ERR_544 = "有効が選択された場合、停止年月日は入力できません。";
	/**<<社員名は必須入力です。>>*/
	public static final String MSG_ERR_545 = "社員名は必須入力です。";
	/**<<社員名(カナ)は必須入力です。>>*/
	public static final String MSG_ERR_546 = "社員名(カナ)は必須入力です。";
	/**<<有効が選択された場合、登録年月日は必須入力です。>>*/
	public static final String MSG_ERR_547 = "有効が選択された場合、登録年月日は必須入力です。";
	/**<<無効が選択された場合、無効開始年月日は必須入力です。>>*/
	public static final String MSG_ERR_548 = "無効が選択された場合、無効開始年月日は必須入力です。";
	/**<<登録年月日が正しくありません。>>*/
	public static final String MSG_ERR_549 = "登録年月日が正しくありません。";
	/**<<無効年月日が正しくありません。>>*/
	public static final String MSG_ERR_550 = "無効年月日が正しくありません。";
	/**<<パスワードと確認パスワードが異なります。>>*/
	public static final String MSG_ERR_551 = "パスワードと確認パスワードが異なります。";
	/**<<登録年月日は必須入力です。>>*/
	public static final String MSG_ERR_552 = "登録年月日は必須入力です。";
	
	/**<<システムエラーが発生しました。管理者に問い合わせしてください。>>*/
	public static final String MSG_ABN_501 = "システムエラーが発生しました。管理者に問い合わせしてください。";
	/**<<セッションがタイムアウトしました。最初からやり直してください。>>*/
	public static final String MSG_ABN_502 = "セッションがタイムアウトしました。最初からやり直してください。";
	/**<<ログイン情報を確認できませんでした。最初からやり直してください。>>*/
	public static final String MSG_ABN_503 = "ログイン情報を確認できませんでした。最初からやり直してください。";

}

