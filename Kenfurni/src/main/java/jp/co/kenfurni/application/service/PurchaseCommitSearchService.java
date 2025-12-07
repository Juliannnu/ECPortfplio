/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：PurchaseCommitSearchService
 * 概要　　　　　　：購入確定画面で使用する会員情報取得・照合のサービスクラス。
 *                 ・会員IDに紐づく支払情報・クレジット情報の取得
 *                 ・セキュリティ番号の照合処理
 *
 *                 Repositoryから取得したEntityを画面表示用のFormに変換して返却する。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.application.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.domain.repository.PurchaseCommitSearchRepository;
import jp.co.kenfurni.presentation.form.MemberForm;

/**
 * 会員の支払情報およびセキュリティ番号の取得・照合を行うサービスクラス。<br>
 * 購入確定画面での初期表示やバリデーションに使用される。
 * 
 * @author 瀬浪 ゆりあ
 * @version 1.0.0
 */
@Service
public class PurchaseCommitSearchService {
	/** 会員情報を取得するためのリポジトリ */
    PurchaseCommitSearchRepository purchaseCommitSearchRepository;
    /** エンティティからフォームへのマッピング用ユーティリティ */
    ModelMapper modelMapper;

    /**
     * コンストラクタによる依存注入
     * 
     * @param purchaseCommitSearchRepository 会員検索用リポジトリ
     * @param modelMapper エンティティ変換用ユーティリティ
     */
    public PurchaseCommitSearchService(
            PurchaseCommitSearchRepository purchaseCommitSearchRepository,
            ModelMapper modelMapper) {
        this.purchaseCommitSearchRepository = purchaseCommitSearchRepository;
        this.modelMapper = modelMapper;
    }

    /**
     * 会員IDをもとに、支払方法・クレジット情報を含む会員情報を取得して<br>
     * MemberForm にマッピングして返す。
     * @param memberId 会員ID
     * @return MemberForm（該当なしの場合は null）
     */
    public MemberForm getPaymentInfo(int memberId) {
        MemberEntity entity = purchaseCommitSearchRepository.findMemberById(memberId);
        if (entity == null) {
            return null;
        }
     // MemberForm に詰め替え
        MemberForm form = new MemberForm();
        form.setMemberId(String.valueOf(entity.getMemberId()));
        form.setMemberPayment(String.valueOf(entity.getMemberPayment()));
        form.setCreditType(String.valueOf(entity.getCreditType()));
        form.setCreditNumber(entity.getCreditNumber());
        form.setCreditName(entity.getCreditName());
        form.setCreditSecurityNumber(""); // セキュリティ番号は入力必須だがDBからは空欄にしておく
        return form;
    }
    
    /**
     * セキュリティ番号の照合処理
     * @param memberId 会員ID
     * @param inputSecurityNumber 入力されたセキュリティ番号
     * @return true: 一致 / false: 不一致または会員情報なし
     */
    public boolean verifySecurityNumber(int memberId, String inputSecurityNumber) {
        MemberEntity entity = purchaseCommitSearchRepository.findMemberById(memberId);
        if (entity == null) {
            return false;
        }

        // 照合（完全一致）
        return inputSecurityNumber != null && inputSecurityNumber.equals(entity.getCreditSecurityNumber());
    }
}
