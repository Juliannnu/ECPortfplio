/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffMemberListService>>
 * 概要　　　　　　：管理側の会員情報を検索するためのサービスクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/26>> <<>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.application.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.entity.MemberEntity;
import jp.co.kenfurni.staff.domain.repository.StaffMemberListRepository;
import jp.co.kenfurni.staff.presentation.form.MemberForm;
/**
 * @author <<>>
 * @version 1.0.0
 *
 */
@Service
public class StaffMemberListService {
	
	/**
	 * クラスのインスタンスを変数として宣言
	 * @param staffMemberListRepository
	 * @param modelMapper
	 */
	private StaffMemberListRepository staffMemberListRepository;
	private ModelMapper modelMapper;
	
	public StaffMemberListService(StaffMemberListRepository staffMemberListRepository,
            ModelMapper modelMapper) {
		this.staffMemberListRepository = staffMemberListRepository;
		this.modelMapper = modelMapper;
	}

	
	
	public List<MemberForm> getMemberList(MemberForm form) throws Exception {
			List<MemberEntity> entityList = null;
			List<MemberForm> formList = null;
			
			 String memberName = form.getMemberName();
			 String validFlag = form.getValidFlag(); // "0"（会員） or "9"（退会）


		 if (memberName != null && !memberName.trim().isEmpty()) {
			        // 名前が入力されている場合 → 部分一致検索（フラグ関係なし）
			        entityList = staffMemberListRepository.getMemberByNameList(memberName);

		} else if ("0".equals(validFlag)) {
	        // 名前は未入力 && ラジオが「会員 = 0」のとき → 会員全件取得
	        entityList = staffMemberListRepository.getMemberAllList();


		} else if ("9".equals(validFlag)) {
	        // 🔴 名前は未入力 && ラジオが「退会 = 9」のとき → 退会者全件取得
	        entityList = staffMemberListRepository.getValidMemberAllList();


		}else {
		}
		
		formList = convert(entityList);

		return formList;

	}
	
	
	
	//List型のMemberEntityをList型のMemberFormに変換
	private List<MemberForm> convert(List<MemberEntity> entityList) {
		List<MemberForm> formList = new ArrayList<MemberForm>();

		for (MemberEntity entity : entityList) {
			MemberForm form = modelMapper.map(entity, MemberForm.class);
			formList.add(form);
		}

		return formList;
	}

}
