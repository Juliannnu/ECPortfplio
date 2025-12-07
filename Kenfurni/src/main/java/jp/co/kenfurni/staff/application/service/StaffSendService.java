/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffSendService>>
 * 概要　　　　　　：発送リストに関するサービスクラスの一部。発送情報の取得や更新処理を行う。
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/09>> <<作成者 >>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.application.service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.entity.SendListEntity;
import jp.co.kenfurni.staff.domain.repository.StaffSendListRepository;

/**
 * @author <<作成者　>>
 * @version 1.0.0
 *
 */
@Service
public class StaffSendService {
	
	/** <<StaffSendListRepositoryを使うためのフィールド宣言>> */
    private final StaffSendListRepository repository;

    /**													
     * <<StaffSendListRepositoryのコンストラクタ>>													
     * <<StaffSendListRepositoryを受け取り、コントローラー内で使用できるように保持する>>											
     * @param <<repository>>
     * 　　　　<<商品の発送処理を行うサービスクラス>>												
     */
    @Autowired
    public StaffSendService(StaffSendListRepository repository) {
    	//コンストラクタの引数として受け取ったrepositoryを、this.repositoryに代入する
        this.repository = repository;
    }

    /**
     * 指定された発送ステータスと日付に基づいて、発送リストを取得する。
     *
     * @param <<status>><<発送ステータス(例：発送済、未発送など)>>
     * @param <<date>><<発送日(またはその条件)>>
     * @return <<発送リスト>><<(該当データがなければ空のリスト)>>
     */
    public List<SendListEntity> getSendList(String status, String date) {
    	List<SendListEntity> list = repository.findSendList(status, date);
    	// nullの場合は空のリストを返す
        return list != null ? list : new ArrayList<>();
    }
    
    /**
     * 指定された購入ID一覧に対して、発送日を更新する。
     *
     * @param <<purchaseIds>><<発送日を更新する対象の購入IDリスト>>
     * @param <<sentDate>><<設定する発送日>>
     */
    public void updateSentDay(List<Integer> purchaseIds, Date sentDate) {
    	repository.updateSentDay(purchaseIds, sentDate);
    }
}
