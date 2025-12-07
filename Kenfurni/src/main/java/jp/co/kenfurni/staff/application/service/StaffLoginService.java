/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffLoginService>>
 * 概要　　　　　　：スタッフ用の会員情報を取得するサービスクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/26>> <<>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.application.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.entity.StaffEntity;
import jp.co.kenfurni.staff.domain.repository.StaffLoginRepository;
import jp.co.kenfurni.staff.presentation.form.StaffForm;
@Service
public class StaffLoginService {

	/**
	 * @author <<>>
	 * @version 1.0.0
	 *
	 */
	/**クラスのインスタンスを変数として宣言
	 *  @param staffMemberListRepository
	 *  @param modelMapper
	 */
	private StaffLoginRepository staffMemberListRepository;
	private ModelMapper modelMapper;
	
	
	/**
	 * StaffLoginServiceのコンストラクタ
	 * @param staffMemberListRepository
	 * @param modelMapper
	 */
	public StaffLoginService(StaffLoginRepository staffMemberListRepository, ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
		this.staffMemberListRepository = staffMemberListRepository;
    }
	
	 
    /**
     * データベースからstaffIdとstaffPasswordをもとに会員情報を取得
     * 
     * @param staffId
     * @param staffPassword
     * @return convert(staffEntity)
     * @throws Exception
     */
    public StaffForm getSearchStaff(String staffId, String staffPassword) throws Exception {
    	StaffEntity staffEntity = staffMemberListRepository.searchStaff(staffId, staffPassword);

        if (staffEntity == null) {
            return null; // 検索結果がない場合は null を返す
        }else {

        return convert(staffEntity);
    }
    }

	
	
    /**
     * StaffEntityをStaffFormに変換する
     * 
     * @param entityList
     * @return formList
     */
    public StaffForm convert(StaffEntity entityList) {
			
			StaffForm formList = new StaffForm();
			formList = modelMapper.map(entityList, StaffForm.class);
			
			return formList;
			}
		
}
