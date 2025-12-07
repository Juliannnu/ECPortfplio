


	// カテゴリ選択時、選択し大分類ＩＤに紐づく中分類のデータをドロップダウンにセットして表示
	document.getElementById("categoryDropdown").addEventListener("change", function() {
		let categoryId = this.value;
		console.log("チェンジ");
	
		if (categoryId) {
			fetch("/getSubcategoryList", {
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
				let tableBody = document.getElementById("subcategoryTableBody");
				tableBody.innerHTML = ""; // テーブル行をクリア
				if (data.length > 0) {
					data.forEach(sub => {
						let tr = document.createElement("tr");
						let tdId = document.createElement("td");
						tdId.textContent = sub.subcategoryId;
						tr.appendChild(tdId);
						
						let tdName = document.createElement("td");
						tdName.textContent = sub.subcategoryName;
						tr.appendChild(tdName);
						
						let tdFlag = document.createElement("td");
						tdFlag.textContent = sub.validFlag === '0' ? '有効' : '無効';
						tr.appendChild(tdFlag);
						
						tableBody.appendChild(tr);
					});
					document.getElementById("subcategoryTable").style.display = "div";
				} else {
					document.getElementById("subcategoryTable").style.display = "none";
				}
			})
			.catch(error => console.error("JSONパースエラー:", error));
		} else {
			document.getElementById("subcategoryTable").style.display = "none";
		}
	});

document.addEventListener("DOMContentLoaded", function () {
	const categoryDropdown = document.getElementById("categoryDropdown");
	if (categoryDropdown && categoryDropdown.value) {
		const event = new Event("change");
		categoryDropdown.dispatchEvent(event);
	}
});

//
//window.addEventListener("DOMContentLoaded", function() {
//    const selectedSubcategoryId = document.getElementById("subcategoryDropdown").getAttribute("data-selected-id");
//
//    if (selectedSubcategoryId) {
//        // カテゴリ変更イベントを手動で発火
//        const categoryDropdown = document.getElementById("categoryDropdown");
//        categoryDropdown.dispatchEvent(new Event("change"));
//
//        // イベント処理が完了した後にサブカテゴリを選択
//        setTimeout(() => {
//            const subcategoryDropdown = document.getElementById("subcategoryDropdown");
//            const options = subcategoryDropdown.options;
//			console.log("selectedSubcategoryId"+selectedSubcategoryId)
//			console.log("selectedSubcategoryId:", selectedSubcategoryId, "型:", typeof selectedSubcategoryId);
//            for (let option of options) {
//				console.log("🚀 チェック → option.value:", option.value, "型:", typeof option.value);
//    console.log("🚀 チェック → selectedSubcategoryId:", selectedSubcategoryId, "型:", typeof selectedSubcategoryId);
//
//
//
//                if (option.value === selectedSubcategoryId) {
//                    option.selected = true;
//                    subcategoryDropdown.value = selectedSubcategoryId;
//                    console.log("✅ 選択しました（subcategoryDropdown.value）:", subcategoryDropdown.value);
//    
//                    break;
//                }
//            }
//        }, 1000); // 少し遅延してデータ取得を待つ
//    }
//});
