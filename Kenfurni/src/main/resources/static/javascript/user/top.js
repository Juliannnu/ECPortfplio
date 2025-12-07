/**----------------------------------------------------------------------------
 *
 *
 *
 *システム名　　：kenfurni
 *プログラム和名：KEN Interior Shop
 *プログラム名　：top
 *概要　　　　　：大分類カテゴリ選択時に、対応する中分類のリストをサーバから取得し、
 *　　　　　　　：中分類のドロップダウンに動的にセットする。
 *　　　　　　　：選択肢がない場合は中分類ドロップダウンを非表示にする。
 *　　　　　　　：ページロード時に既選択の中分類があれば、自動的に選択状態にする。
 *<変更履歴>
 *変更日　　　　：2025/06/26
 *変更者　　　　：瀬浪ゆりあ
 *変更内容　　　：初版作成
 * ----------------------------------------------------------------------------
 */


// カテゴリ選択時、選択し大分類ＩＤに紐づく中分類のデータをドロップダウンにセットして表示
document.getElementById("categoryDropdown").addEventListener("change", function() {
	let categoryId = this.value;
	console.log("チェンジ");

	if (categoryId) {
		// サーバに選択されたcategoryIdを送信して中分類リストを取得
		fetch("/getSubcategories", {
			method: "POST",
			headers: { "Content-Type": "application/x-www-form-urlencoded" },
			body: new URLSearchParams({ categoryId: categoryId })
		})
		.then(response => response.text()) // まずテキスト形式で取得
		.then(text => {
			console.log("サーバーレスポンス:", text); // レスポンスを確認
			return text ? JSON.parse(text) : []; // 空チェックしてJSONに変換
		})
		.then(data => {
			// 中分類ドロップダウン要素を取得し、既存選択肢をクリア
			let subcategoryDropdown = document.getElementById("subcategoryDropdown");
			subcategoryDropdown.innerHTML = ""; 
			
			// 「選択してください」オプションを追加
			let defaultOption = document.createElement("option");
			defaultOption.value = "選択してください";
			defaultOption.textContent = "選択してください";
			defaultOption.selected = true;
			subcategoryDropdown.appendChild(defaultOption);

			// subcategoryList をもとに option を動的生成
			data.forEach(subcategory => {
				let option = document.createElement("option");
				option.value = subcategory.subcategoryId; // th:value 相当
				option.textContent = subcategory.subcategoryName; // th:text 相当
				subcategoryDropdown.appendChild(option);
			});

			// 選択肢がある場合のみ表示
			subcategoryDropdown.style.display = data.length > 0 ? "block" : "none";
		})
		.catch(error => console.error("JSONパースエラー:", error));
	} else {
		document.getElementById("subcategoryDropdown").style.display = "none";
	}
});



// ページ読み込み完了時に、既に選択されている中分類を反映させる処理
window.addEventListener("DOMContentLoaded", function() {
    const selectedSubcategoryId = document.getElementById("subcategoryDropdown").getAttribute("data-selected-id");

    if (selectedSubcategoryId) {
        // カテゴリ変更イベントを手動で発火
        const categoryDropdown = document.getElementById("categoryDropdown");
        categoryDropdown.dispatchEvent(new Event("change"));

        // イベント処理が完了した後にサブカテゴリを選択
        setTimeout(() => {
            const subcategoryDropdown = document.getElementById("subcategoryDropdown");
            const options = subcategoryDropdown.options;
			console.log("selectedSubcategoryId"+selectedSubcategoryId)
			console.log("selectedSubcategoryId:", selectedSubcategoryId, "型:", typeof selectedSubcategoryId);
            for (let option of options) {
				console.log("🚀 チェック → option.value:", option.value, "型:", typeof option.value);
    console.log("🚀 チェック → selectedSubcategoryId:", selectedSubcategoryId, "型:", typeof selectedSubcategoryId);



                if (option.value === selectedSubcategoryId) {
                    option.selected = true;
                    subcategoryDropdown.value = selectedSubcategoryId;
                    console.log("✅ 選択しました（subcategoryDropdown.value）:", subcategoryDropdown.value);
    
                    break;
                }
            }
        }, 1000); // 少し遅延してデータ取得を待つ
    }
});
