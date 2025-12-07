/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<PurchaseCommitController>>
 * 概要　　　　　　：購入確定画面の表示および購入処理を行うコントローラー。
 *                  :購入画面（/purchaseCommit）の初期表示
 *                  :クレジットカードのセキュリティ番号照合
 *                  :発送方法および希望着日のバリデーション
 *                  :購入金額・ポイントの計算
 *                  :DBへの購入履歴・在庫更新処理
 * 
 *                 カート・ログイン情報はセッションから取得し、各種サービスクラスに処理を委譲する。
 *                 処理完了後は購入完了画面（/purchaseCompletion）へ遷移する。
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/26>> <<瀬浪　ゆりあ>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.presentation.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import jp.co.kenfurni.application.service.PurchaseCommitFlowService;
import jp.co.kenfurni.application.service.PurchaseCommitProductService;
import jp.co.kenfurni.application.service.PurchaseCommitSearchService;
import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.MemberForm;
import jp.co.kenfurni.presentation.form.ProductSendForm;
import jp.co.kenfurni.presentation.form.PurchaseWrapperForm;

@Controller
@RequestMapping("/purchaseCommit")
@SessionAttributes({"loginSession", "cartFormList"})

/**
 * @author <<瀬浪ゆりあ(PG)>>
 * @version 1.0.0
 */
public class PurchaseCommitController {
	// 会員の支払情報やセキュリティ番号の確認を行う
    PurchaseCommitSearchService purchaseCommitSearchService;
    // カート合計金額やポイントの計算を行う
    PurchaseCommitProductService purchaseCommitProductService;
    // DB更新（履歴、在庫、ポイント反映）を一括実行する
    PurchaseCommitFlowService purchaseCommitFlowService;
    
    // <<サービスクラスの呼び出し>>
    public PurchaseCommitController(
            PurchaseCommitSearchService purchaseCommitSearchService,
            PurchaseCommitProductService purchaseCommitProductService,
            PurchaseCommitFlowService purchaseCommitFlowService) {
        this.purchaseCommitSearchService = purchaseCommitSearchService;
        this.purchaseCommitProductService = purchaseCommitProductService;
        this.purchaseCommitFlowService = purchaseCommitFlowService;
    }
    
    /**
     * PurchaseWrapperFormの初期化処理。<br>
     * 会員情報フォームと発送情報フォームを設定したラッパーを返す。
     *
     * @return PurchaseWrapperForm
     *         初期化済みの購入ラッパーフォーム
     */
    @ModelAttribute("purchaseWrapperForm")
    public PurchaseWrapperForm setupWrapperForm() {
        PurchaseWrapperForm wrapper = new PurchaseWrapperForm();
        wrapper.setMemberForm(new MemberForm());
        wrapper.setProductSendForm(new ProductSendForm());
        return wrapper;
    }

    /**
     * 購入確認画面の初期表示処理。<br>
     * セッションからログイン情報とカート情報を取得し、<br>会員情報と発送情報をフォームに格納して表示画面に遷移する。
     *
     * @param model
     *            画面描画用のModel
     * @param session
     *            HTTPセッション
     * @return String
     *            遷移先のビュー名（"user/purchaseCommit" または リダイレクト）
     * @throws Exception
     *             初期表示時に発生し得る例外
     */
    @GetMapping
    public String toPurchaseConfirm(Model model, HttpSession session) throws Exception {
        LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
        if (loginSession == null) {
            return "redirect:/login";
        }

        session.setAttribute("loginSession", loginSession);
        model.addAttribute("loginSession", loginSession);

        @SuppressWarnings("unchecked")
        List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
        if (cartFormList == null || cartFormList.isEmpty()) {
            return "redirect:/top";
        }

        int memberId = loginSession.getMemberId();
        MemberForm memberForm = purchaseCommitSearchService.getPaymentInfo(memberId);

        PurchaseWrapperForm wrapper = setupWrapperForm();
        wrapper.setMemberForm(memberForm);
        
     // 発送方法の初期値を「通常発送（1）」に設定
        wrapper.getProductSendForm().setDesignation("1");
        
        model.addAttribute("purchaseWrapperForm", wrapper);

        return "user/purchaseCommit";
    }

    /**
     * 購入確定処理。<br>
     * 入力フォームのバリデーション、セキュリティ番号の照合、発送日の検証、購入処理の実行を行う。
     *
     * @param form
     *            購入情報をまとめたフォーム（会員情報 + 発送情報）
     * @param result
     *            バリデーション結果
     * @param session
     *            HTTPセッション
     * @param model
     *            画面描画用のModel
     * @return String
     *            購入完了画面へのリダイレクト or エラーメッセージを含む購入確認画面
     */
    @PostMapping
    public String purchasePost(
    		@ModelAttribute("purchaseWrapperForm") PurchaseWrapperForm form,
            BindingResult result,
            HttpSession session,
            Model model) {

        LoginSession loginSession = (LoginSession) session.getAttribute("loginSession");
        if (loginSession == null) {
            return "redirect:/login";
        }
        
        if (result.hasErrors()) {
            model.addAttribute("message", "入力内容に誤りがあります。");
            model.addAttribute("loginSession", loginSession);
            model.addAttribute("purchaseWrapperForm",form);
            return "user/purchaseCommit"; // ← form は result が保持しているのでそのままでOK
        }


        int memberId = loginSession.getMemberId();
        int usedPoint = loginSession.getUsePoint();

     // 1. 入力されたセキュリティ番号を取得
        String paymentMethod = form.getMemberForm().getMemberPayment();
        String inputSecurityNumber = form.getMemberForm().getCreditSecurityNumber();

        // 2. DBから会員情報を取得（※この時点では form は上書きしない）
        MemberForm dbMember = purchaseCommitSearchService.getPaymentInfo(memberId);

        // 3. クレジットカードなら照合する
        if ("1".equals(paymentMethod)) {
            if (inputSecurityNumber == null || !inputSecurityNumber.matches("^[0-9]{3,4}$")) {
                model.addAttribute("message", "セキュリティ番号に誤りがあります。");
                return "user/purchaseCommit";
            }

            // ★ここで verifySecurityNumber を使用
            if (!purchaseCommitSearchService.verifySecurityNumber(memberId, inputSecurityNumber)) {
                model.addAttribute("message", "セキュリティ番号が一致しません。");
                return "user/purchaseCommit";
            }
        }


        // 4. 照合OKなら上書き（※信頼できる情報として form にセット）
        form.setMemberForm(dbMember);
        form.getMemberForm().setCreditSecurityNumber(inputSecurityNumber); // ←この1行だけ戻す
        
        form.getMemberForm().setMemberPoint(String.valueOf(loginSession.getMemberPoint()));


        
        // 発送方法チェック
        if ("2".equals(form.getProductSendForm().getDesignation())) {
            try {
                LocalDate selected = LocalDate.parse(form.getProductSendForm().getSendScheduleDay());
                if (selected.isBefore(LocalDate.now().plusDays(3))) {
                    model.addAttribute("message", "希望着日は本日から3日以降の日付を指定してください。");
                    return "user/purchaseCommit";
                }
            } catch (Exception e) {
                model.addAttribute("message", "希望着日の形式が不正です。");
                return "user/purchaseCommit";
            }
        } else if ("1".equals(form.getProductSendForm().getDesignation())){
            form.getProductSendForm().setSendScheduleDay(LocalDate.now().plusDays(4).toString());
        }

        @SuppressWarnings("unchecked")
        List<CartForm> cartFormList = (List<CartForm>) session.getAttribute("cartFormList");
        if (cartFormList == null || cartFormList.isEmpty()) {
            return "redirect:/cart";
        }

        int totalAmount = purchaseCommitProductService.calculateTotalAmount(cartFormList);
        int pointToAdd = (int) Math.ceil(totalAmount / 1000.0);

        session.setAttribute("totalAmount", totalAmount);
        session.setAttribute("addPoint", pointToAdd);

        purchaseCommitFlowService.executePurchase(
                memberId,
                cartFormList,
                form.getProductSendForm(),
                form.getMemberForm(),
                totalAmount,
                pointToAdd,
                usedPoint
        );

        return "redirect:/purchaseCompletion";
    }

}
