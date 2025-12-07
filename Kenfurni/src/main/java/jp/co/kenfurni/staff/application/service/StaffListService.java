/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop（スタッフ管理）
 * プログラム名　　：StaffListService
 * 概要　　　　　　：スタッフ情報の一覧取得・詳細取得・更新を行うサービスクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26　瀬浪 ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.application.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.entity.StaffEntity;
import jp.co.kenfurni.staff.domain.repository.StaffListRepository;
import jp.co.kenfurni.staff.presentation.form.StaffForm;

@Service
public class StaffListService {

    private final StaffListRepository staffListRepository;
    private final ModelMapper modelMapper;

    /**
     * コンストラクタ
     *
     * @param staffListRepository スタッフ情報取得用リポジトリ
     * @param modelMapper エンティティとフォームの変換用
     */
    public StaffListService(StaffListRepository staffListRepository, ModelMapper modelMapper) {
        this.staffListRepository = staffListRepository;
        this.modelMapper = modelMapper;
    }
    
    /**
     * 全スタッフ情報を取得し、StaffFormのリストに変換して返す
     *
     * @return 全スタッフのリスト
     */
    public List<StaffForm> staffSerachAll() {
        List<StaffEntity> staffEntityList = staffListRepository.getAllStaffList();
        return convert(staffEntityList);
    }
    
    /**
     * 指定されたスタッフIDに該当する詳細情報を取得し、StaffFormとして返す
     *
     * @param staffForm IDのみを保持するフォーム
     * @return スタッフ詳細フォーム（該当スタッフ情報を保持）
     */
    public StaffForm getStaffDetail(StaffForm staffForm) {
		StaffEntity staffEntity = null;
		String staffId = staffForm.getStaffId();
		staffEntity = staffListRepository.getStaffDetail(staffId);
		staffForm = convert(staffEntity);
		return staffForm;
	}
    
    /**
     * スタッフ情報を更新する
     *
     * @param staffForm 更新対象のスタッフ情報
     */
    public void updateStaff(StaffForm staffForm) {
    	staffListRepository.updateStaff(staffForm); // Repository層に処理を渡す
		
	}

    /**
     * StaffEntityのリストをStaffFormのリストに変換する
     *
     * @param staffEntityList エンティティリスト
     * @return フォームリスト
     */
    private List<StaffForm> convert(List<StaffEntity> staffEntityList) {
        List<StaffForm> staffFormList = new ArrayList<>();
        for (StaffEntity staffEntity : staffEntityList) {
            StaffForm staffForm = modelMapper.map(staffEntity, StaffForm.class);
            staffFormList.add(staffForm);
        }
        return staffFormList;
    }
    
    /**
     * StaffEntityをStaffFormに変換する
     *
     * @param staffEntity エンティティ
     * @return フォーム
     */
    private StaffForm convert(StaffEntity staffEntity){
		StaffForm staffForm = modelMapper.map(staffEntity, StaffForm.class);
		return staffForm;
	}
}
