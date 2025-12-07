/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCompletionController
 * 概要　　　　　　：購入完了画面の表示を行うコントローラー。
 *                 ・会員IDから最新の購入番号を取得
 *                 ・最新の会員ポイントを取得しセッションに再セット
 *                 ・カート情報、購入金額、加算ポイント、購入IDを画面に表示
 *                 ・表示後、カート情報をセッションから削除
 *                 
 *                 セッション属性（loginSession, cartFormList, addPoint 等）を活用し、
 *                 購入完了情報を画面に表示する。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.presentation.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.application.service.PurchaseCompletionService;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.MemberForm;

/**
 * 購入完了画面の表示を行うコントローラークラス。<br>
 * 会員情報と購入情報をセッションから取得し、完了画面に表示する。
 * 
 * @author 瀬浪ゆりあ(PG)
 * @version 1.0.0
 */
@Controller
@RequestMapping("/purchaseCompletion")
@SessionAttributes("loginSession") // loginSessionだけSpringに任せる
public class PurchaseCompletionController {
	/** 購入完了に関する会員・購入情報取得サービス */
	PurchaseCompletionService purchaseCompletionService;
	
	/**
     * コンストラクタによるサービスのDI
     * 
     * @param purchaseCompletionService
     *            購入完了情報の取得に使用するサービス
     */
	public PurchaseCompletionController(PurchaseCompletionService purchaseCompletionService) {
		this.purchaseCompletionService=purchaseCompletionService;
	}
	
	/**
     * 購入完了画面の初期表示処理。<br>
     * セッション情報を基に最新の購入情報とポイントを取得し、画面に表示する。
     * 
     * @param model
     *            Thymeleafテンプレートに渡すモデルオブジェクト
     * @param session
     *            HTTPセッション（カート情報、加算ポイントなどを含む）
     * @return String
     *            遷移先ビュー名（user/purchaseCompletion）
     */
    @GetMapping
    public String showThanksPage(Model model, HttpSession session) {
    	
        // loginSessionはSpringの@SessionAttributesにより管理
        LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
        if (loginSession == null) {
            return "user/purchaseCompletion";
        }else{
        	
        	int memberId = loginSession.getMemberId();
            int purchaseIdpop = purchaseCompletionService.getMaxPurchaseId(memberId);
            model.addAttribute("purchaseIdpop", purchaseIdpop);
        	
            MemberForm refreshed = purchaseCompletionService.getMemberFormById(loginSession.getMemberId());
            if (refreshed != null) {
                loginSession.setMemberPoint(Integer.parseInt(refreshed.getMemberPoint())); // もしくは適宜キャスト
                session.setAttribute("loginSession", loginSession);
                model.addAttribute("loginSession", loginSession);
            }
        }

        // カート情報の取得
        @SuppressWarnings("unchecked")
        List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");

        if (cartFormList == null) {
            model.addAttribute("message", "購入情報が見つかりませんでした。");
            return "user/purchaseCompletion";
        }

		        // 各値の取得（null対策を含む）
		Object addPointObj = session.getAttribute("addPoint");
		String addPoint = addPointObj != null ? addPointObj.toString() : "0";
		
		Object totalAmountObj = session.getAttribute("totalAmount");
		String totalAmount = totalAmountObj != null ? totalAmountObj.toString() : "0";
		
		Object purchaseIdObj = session.getAttribute("purchaseId");
		String purchaseId = purchaseIdObj != null ? purchaseIdObj.toString() : "0";
		
		
		model.addAttribute("cartFormList", cartFormList);
		model.addAttribute("addPoint", addPoint != null ? addPoint : 0);
		model.addAttribute("totalAmount", totalAmount != null ? totalAmount : 0);
		model.addAttribute("purchaseId", purchaseId != null ? purchaseId : 0);

        // セッションから該当データを削除
        session.removeAttribute("cartFormList");

        return "user/purchaseCompletion";
    }
}
