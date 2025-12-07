/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCommitFlowService
 * 概要　　　　　　：商品購入処理の一連の流れ（履歴登録、在庫更新、発送登録、ポイント更新）をまとめて実行するサービスクラス。
 *                 ・履歴ヘッダー・明細の登録
 *                 ・在庫の減算
 *                 ・発送情報の登録
 *                 ・会員ポイントの加算・使用処理
 *
 *                 トランザクション管理付きで複数のリポジトリを横断し、確実に一括処理を行う。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.application.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.kenfurni.domain.entity.ProductEntity;
import jp.co.kenfurni.domain.repository.PurchaseCommitHistoryRepository;
import jp.co.kenfurni.domain.repository.PurchaseCommitProductRepository;
import jp.co.kenfurni.domain.repository.PurchaseCommitRepository;
import jp.co.kenfurni.domain.repository.PurchaseCommitSendRepository;
import jp.co.kenfurni.domain.repository.PurchaseCommitStockRepository;
import jp.co.kenfurni.presentation.form.CartForm;
import jp.co.kenfurni.presentation.form.MemberForm;
import jp.co.kenfurni.presentation.form.ProductSendForm;

/**
 * 購入処理全体（履歴・在庫・発送・ポイント）を実行するサービスクラス。<br>
 * 複数テーブルの更新処理を1つのトランザクションでまとめて行う。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Service
public class PurchaseCommitFlowService {
	/** 購入履歴（ヘッダー・明細）の登録用リポジトリ */
    private final PurchaseCommitHistoryRepository historyRepository;
    /** 商品在庫を管理するリポジトリ */
    private final PurchaseCommitStockRepository stockRepository;
    /** 発送情報を登録するリポジトリ */
    private final PurchaseCommitSendRepository sendRepository;
    /** 商品情報（価格・割引価格）の取得用リポジトリ */
    private final PurchaseCommitProductRepository productRepository;
    /** 会員ポイントを更新するリポジトリ */
    private final PurchaseCommitRepository commitRepository;
    
    /**
     * コンストラクタ（全リポジトリをインジェクション）
     */
    public PurchaseCommitFlowService(
            PurchaseCommitHistoryRepository historyRepository,
            PurchaseCommitStockRepository stockRepository,
            PurchaseCommitSendRepository sendRepository,
            PurchaseCommitProductRepository productRepository,
            PurchaseCommitRepository commitRepository) {
        this.historyRepository = historyRepository;
        this.stockRepository = stockRepository;
        this.sendRepository = sendRepository;
        this.productRepository = productRepository;
        this.commitRepository = commitRepository;
    }

    /**
     * 商品購入処理（履歴・明細・在庫・発送・ポイント）
     * @param memberId 会員ID
     * @param cartFormList カートにある商品情報
     * @param sendForm 発送情報
     * @param memberForm 会員情報（支払方法・クレカ等）
     * @param totalAmount 合計金額
     * @param pointToAdd 加算ポイント
     * @param usedPoint 使用ポイント
     */
    @Transactional
    public void executePurchase(
            int memberId,
            List<CartForm> cartFormList,
            ProductSendForm sendForm,
            MemberForm memberForm,
            int totalAmount,
            int pointToAdd,
            int usedPoint) {

        // 1. 履歴ヘッダー登録
        int finalAmount = totalAmount - (usedPoint*100);
        int purchaseId = historyRepository.insertHistoryHeader(
                memberId, totalAmount, usedPoint, finalAmount);

        // 2. 明細・在庫・発送の処理
        int index = 1;
        for (CartForm item : cartFormList) {
            String productId = item.getProductId();
            int quantity = Integer.parseInt(item.getProductQuantity());

            // 商品価格を取得
            ProductEntity product = productRepository.findById(productId);
            int price = (product.getProductDiscountPrice() > 0)
                      ? product.getProductDiscountPrice()
                      : product.getProductPrice();

            // 明細登録
            historyRepository.insertHistoryDetail(purchaseId, index, productId, price, quantity);

            // 在庫減算
            stockRepository.decreaseStock(productId, quantity);

            // 発送情報登録
            sendRepository.insertSendInfo(
                    purchaseId,
                    index,
                    memberId,
                    productId,
                    quantity,
                    memberForm.getMemberPayment(),
                    sendForm.getDesignation(),
                    sendForm.getSendScheduleDay(),
                    LocalDate.now()
            );
            index++;
        }
        
     // 会員ポイント再計算（セッション保持ポイントベース）
        int currentPoint = Integer.parseInt(memberForm.getMemberPoint()); // ← セッションまたはDBから渡されたもの
        int newPoint = currentPoint - usedPoint + pointToAdd;

        //会員ポイント更新（使用ポイント - 加算ポイント）
		        commitRepository.updateMemberPointWithUse(memberId, usedPoint, pointToAdd);
        
    }
}
