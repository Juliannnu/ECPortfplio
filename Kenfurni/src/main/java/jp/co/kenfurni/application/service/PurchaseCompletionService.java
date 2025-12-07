/**----------------------------------------------------------------------------
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCompletionService
 * 概要　　　　　　：購入完了画面で使用する会員情報・購入履歴情報を取得するサービスクラス。
 *                 ・会員IDから最新の会員ポイント情報を取得
 *                 ・最新の購入IDを取得（画面表示用）
 *                 ・Entity → Form 変換に ModelMapper を使用
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.application.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.domain.repository.PurchaseCompletionRepositry;
import jp.co.kenfurni.presentation.form.MemberForm;

/**
 * 購入完了画面用の情報取得サービス。<br>
 * 会員情報および購入履歴に関する最新情報を取得して画面表示に渡す。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Service
public class PurchaseCompletionService {
	/** 会員情報を取得するためのリポジトリ */
    PurchaseCompletionRepositry purchaseCompletionRepositry;
    /** エンティティからフォームへのマッピング用ユーティリティ */
    ModelMapper modelMapper;
    
    /**
     * コンストラクタ
     * 
     * @param purchaseCompletionRepositry 会員情報取得用リポジトリ<br>
     * @param modelMapper モデルマッピング用インスタンス
     */
    public PurchaseCompletionService(PurchaseCompletionRepositry purchaseCompletionRepositry, ModelMapper modelMapper) {
        this.purchaseCompletionRepositry = purchaseCompletionRepositry;
        this.modelMapper = modelMapper;
    }

    /**
     * 指定された会員IDに対応する会員情報（MemberForm）を取得する
     *
     * @param memberId 会員ID
     * @return MemberForm（ビュー表示用のDTO）
     */
    public MemberForm getMemberFormById(int memberId) {
        MemberEntity entity = purchaseCompletionRepositry.findMemberById(memberId);
        if (entity == null) {
            return null;
        }
        return convert(entity);
    }

    /**
     * 会員エンティティを画面用フォームに変換する。
     *
     * @param entity MemberEntity（DBから取得した情報）
     * @return MemberForm（画面表示用DTO）
     */
    private MemberForm convert(MemberEntity entity) {
        return modelMapper.map(entity, MemberForm.class);
    }
    
    /**
     * 会員IDに紐づく最新の購入履歴ID（最大値）を取得する。
     *
     * @param memberId 会員ID
     * @return 購入ID（履歴が存在しない場合は 0 を返す）
     */
    public int getMaxPurchaseId(int memberId) {
        Integer id = purchaseCompletionRepositry.findMaxPurchaseIdByMemberId(memberId);
        return id != null ? id : 0;
    }

}
