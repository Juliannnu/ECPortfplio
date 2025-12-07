/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffMemberDetailService>>
 * 概要　　　　　　：会員情報詳細するためのサービスクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/26>> <<>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.application.service;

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
public class StaffMemberDetailService {
	
	/**
	 * クラスのインスタンスを変数として宣言
	 *@param  staffMemberListRepository
	 *@param  modelMapper
	 */
	private StaffMemberListRepository staffMemberListRepository;
	private ModelMapper modelMapper;
	
	/**StaffMemberDetailServiceのコンストラクタ
	 * @param staffMemberListRepository
	 * @param modelMapper
	 */
	public StaffMemberDetailService(StaffMemberListRepository staffMemberListRepository, ModelMapper modelMapper) {
		this.staffMemberListRepository = staffMemberListRepository;
		this.modelMapper = modelMapper;
	}
	
	
		
	/**memberIDからスタッフのデータを取得して、画面表示用の形式に変換して返す
	 * @param memberId
	 * @return convert(memberEntity)
	 * @throws Exception
	 */
	public MemberForm getStaffMemberFormById(String memberId)  throws Exception {
		int id = Integer.parseInt(memberId); // ← String → int に変換 
			
			MemberEntity memberEntity= null;
			//レポジトリクラスで検索した結果（memberId）をmemberEntityに格納
			memberEntity = staffMemberListRepository.getStaffMemberDetail((id));
		    return convert(memberEntity);

		}
	
		

		/**
		 * 1件以上の更新ができてるか確認（１件以上あればisSuccess=true)になる。
		 * @param form
		 * @return isSuccess
		 * @throws Exception
		 */
		public boolean updateStaffMember(MemberForm form) throws Exception {

			boolean isSuccess = false;

			if (staffMemberListRepository.staffMemberModify(form.getComment(), form.getMemberId() ) > 0) {
				isSuccess = true;

			}

			return isSuccess;
		}
	
		
		
		/**getStaffMemberFormByIdメソッドとupdateStaffMemberメソッドをまとめて実行
		 * @param form
		 * @return form OR null
		 * @throws Exception
		 */
		public MemberForm modifyStaffMemberAndGetMemberData(MemberForm form) throws Exception {
			
			if (form != null && form.getMemberId() != null && !form.getMemberId().isEmpty()) {
			     
				// コメントを更新
		        if(updateStaffMember(form)) {
		        	MemberForm memberForm = getStaffMemberFormById(form.getMemberId());
		        	// 最新データを取得して返却
			        return memberForm;
		        }else {
		        	return null;
		        }
		        
		        

				 
			}else {//addMemberメソッドにform（MemberForm）が入っていない
				
				form = null;
			
			return form;
		}
		}
		
		
		
	
		/**MemberEntityをMemberFormに変換する
		 * @param entityList
		 * @return formList
		 */
		private MemberForm convert(MemberEntity entityList) {
			
			MemberForm formList = new MemberForm();
			formList = modelMapper.map(entityList, MemberForm.class);
			
			return formList;
			}
	

}
