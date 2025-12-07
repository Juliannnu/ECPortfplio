/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffSendListController>>
 * 概要　　　　　　：トップ画面の処理を行うコントローラー。ユーザーのリクエストに応じてカテゴリ情報を取得し、画面表示を行う。
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/09>> <<作成者 >>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.presentation.controller;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.staff.application.service.StaffSendService;
import jp.co.kenfurni.staff.common.session.StaffLoginSession;
import jp.co.kenfurni.staff.domain.entity.SendListEntity;

@Controller
@SessionAttributes("staffLoginSession")
@RequestMapping(value = "/staff")
public class StaffSendListController {

	private final StaffSendService staffSendService;

	@Autowired
	public StaffSendListController(StaffSendService staffSendService) {
		this.staffSendService = staffSendService;
	}

	@GetMapping("/sendlist")
	public String showStaffSendList(@RequestParam(name = "status", required = false) String status,
			@RequestParam(name = "date", required = false) String date,
			HttpSession session, Model model) {
		StaffLoginSession staffLoginSession = (StaffLoginSession) session.getAttribute("staffLoginSession");
		
		if (status == null) {
			status= "未発送";
		}
		
		List<SendListEntity> sendList = staffSendService.getSendList(status, date); // 必要に応じて取得
		model.addAttribute("sendList", sendList);
		model.addAttribute("staffLoginSession", staffLoginSession);
		model.addAttribute("status", status);
		return "staff/staffSendList";
	}

	@PostMapping("/sendlist")
	public String postSendList(@RequestParam(name = "status", required = false) String status,
			@RequestParam(name = "date", required = false) String date,
			@RequestParam(name = "checkAll", required = false) String checkAll, 
			@RequestParam(name = "purchaseIds", required = false) List<Integer> purchaseIds, Model model) {
		
		// 発送済で日付が未入力のとき
		if ("発送済".equals(status)) {
			if (date == null || date.isEmpty()) {
				model.addAttribute("staffSendError", "発送済データを検索する場合は年月日を省略することはできません。");
				model.addAttribute("status", status);
				model.addAttribute("date", date);
				return "staff/staffSendList";
			}

		}
		
		//日付フォーマットが不正な時
		if (date != null && !date.isEmpty()) {

			try {
				LocalDate localDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyyMMdd"));
				Date.valueOf(localDate);
			} catch (DateTimeParseException e) {
				model.addAttribute("staffSendError", "年月日の入力が正しくありません。");
				model.addAttribute("status", status);
				model.addAttribute("date", date);
				return "staff/staffSendList";
			}
		}
		
		//データ取得
		List<SendListEntity> sendList = staffSendService.getSendList(status, date); // 必要に応じて取得
		model.addAttribute("sendList", sendList);
		model.addAttribute("status", status);
		model.addAttribute("date", date);

		//発送済のデータがないとき
		if ("発送済".equals(status) && (sendList == null || sendList.isEmpty())) {
			model.addAttribute("staffSendError", "発送済のデータはありません。");
			return "staff/staffSendList";
		}
		
		//未発送のデータがないとき
		if ("未発送".equals(status) && (sendList == null || sendList.isEmpty())) {
			model.addAttribute("staffSendError", "未発送の注文はありません。");
			return "staff/staffSendList";
		}

		//チェックを入れずに発送ボタンを押したとき
		if ("未発送".equals(status) && "OK".equals(checkAll)) {
			if (purchaseIds == null || purchaseIds.isEmpty()) {
				model.addAttribute("staffSendError", "発送対象が1件もチェックされていません。");
				return "staff/staffSendList";
			}
			//発送処理
			staffSendService.updateSentDay(purchaseIds, Date.valueOf(LocalDate.now()));
			
		}
		
		model.addAttribute("sendList", sendList);
		model.addAttribute("status", status);
		model.addAttribute("date", date);

		return "staff/staffSendList";
	}

	@GetMapping("/menu")
	public String toStaffMenu(Model model) {
		return "staff/staffMenu";
	}
}
