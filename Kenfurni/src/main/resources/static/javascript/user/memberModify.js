/**----------------------------------------------------------------------------
 *
 *
 *
 *システム名　　：kenfurni
 *プログラム和名：KEN Interior Shop
 *プログラム名　：memberModify
 *概要　　　　　：Swiperカルーセルの初期化スクリプト。
 *　　　　　　　：ページ読み込み時にカルーセルをセットアップし、自動再生やナビゲーション、
 *　　　　　　　：レスポンシブ表示の設定を行う。
 *<変更履歴>
 *変更日　　　　：2025/06/26
 *変更者　　　　：瀬浪ゆりあ
 *変更内容　　　：初版作成
 * ----------------------------------------------------------------------------
 */

document.addEventListener("DOMContentLoaded", function () {
	
  // --- チェックボックス単一選択（creditType） ---
  // creditTypeという名前のチェックボックス群を取得し、いずれか1つがチェックされたら他のチェックを解除する制御
  const checkboxes = document.querySelectorAll('input[type="checkbox"][name="creditType"]');

  checkboxes.forEach(cb => {
    cb.addEventListener("change", function () {
      if (this.checked) {
        checkboxes.forEach(other => {
          if (other !== this) other.checked = false;
        });
      }
    });
  });

  // --- パスワード / 個人情報 入力制御 ---
  // パスワード変更と個人情報変更のラジオボタンと、それに対応する入力フィールド群を取得
  const passwordRadio = document.getElementById("passwordChangeCheckbox");
  const infoRadio = document.getElementById("infoChangeCheckbox");
  const passwordFields = document.getElementById("passwordFields");
  const infoFields = document.getElementById("infoFields");


  /**
   * 指定したコンテナ内の全フォーム要素の活性状態を切り替える
   * 
   * @param {HTMLElement} container 対象のDOM要素
   * @param {boolean} disabled 無効にするかどうか
   */
  function setDisabled(container, disabled) {
    if (!container) return;
    const elements = container.querySelectorAll("input, select, textarea");
    elements.forEach(el => el.disabled = disabled);
  }
  
  
  /**
   * ラジオボタンの状態に応じて、対象フィールドの活性状態を切り替える
   */
  function toggleFields() {
    if (passwordRadio.checked) {
      setDisabled(infoFields, true);
      setDisabled(passwordFields, false);
    } else if (infoRadio.checked) {
      setDisabled(infoFields, false);
      setDisabled(passwordFields, true);
    }
  }
  
  // 初期表示時の状態設定およびイベントリスナー登録
  if (passwordRadio && infoRadio) {
    toggleFields(); // 初期状態
    passwordRadio.addEventListener("change", toggleFields);
    infoRadio.addEventListener("change", toggleFields);
  }
});