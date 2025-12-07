/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<MemberModifyService>>
 * 概要　　　　　　：会員情報を変更するサービスクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/13>> 
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.application.service;

import java.sql.Date;
import java.time.LocalDate;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.domain.repository.MemberRepository;
import jp.co.kenfurni.presentation.form.MemberForm;

/**												
 * @author											
 * @version 1.0.0												
 *												
 */
@Service
public class MemberModifyService {

	/**
	 *@param memberRepository
	 *@param modelMapper
	 */
	private MemberRepository memberRepository;
	private ModelMapper modelMapper;

	/**
	 * MemberModifyServiceのコンストラクタ。<br>
	 * @param memberRepository  
	 * 会員情報を取得するリポジトリ
	 * @param modelMapper       
	 * DTOとエンティティ間のマッピングを行うModelMapper
	 */
	public MemberModifyService(MemberRepository memberRepository, ModelMapper modelMapper) {
		this.memberRepository = memberRepository;
		this.modelMapper = modelMapper;
	}

	
	/**
	 * 1件以上の更新ができてるか確認（１件以上あればisSuccess=true)になる。
	 * @param  form
	 * @return isSuccess
	 * @throws Exception
	 */
	public boolean updateMember(MemberForm form) throws Exception {
		boolean isSuccess = false;

		int memberPayment = Integer.parseInt(form.getMemberPayment());
		int creditType = 0; //支払方法の選択値　デフォルト：現金("9")
		if (memberPayment == 1) {
			creditType = Integer.parseInt(form.getCreditType());
		}

		Date signupDay = Date.valueOf(LocalDate.now().toString());
		String validFlag = "0";

		if (memberRepository.memberModify(form.getMemberName(), form.getMemberKana(),
				form.getMemberMail(), form.getMemberPost(),
				form.getMemberAddress(), form.getMemberPhone(),
				form.getMemberPassword(), signupDay,
				memberPayment, creditType,
				form.getCreditNumber(), form.getCreditName(),
				form.getCreditSecurityNumber(), validFlag, form.getMemberId()) > 0) {
			isSuccess = true;

		}

		return isSuccess;
	}

	
	/**
	 * MemberFormから会員IDを取得して、それをもとにMemberRepositoryのメソッド(getRegistMember)を使って会員情報を取得
	 * @param memberId
	 * @return memberForm
	 * @throws Exception
	 * 
	 * 
	 */
	public MemberForm getMemberDetail(int memberId) throws Exception {

		MemberEntity memberEntity = null;
		MemberForm memberForm = null;
		//レポジトリクラスで検索した結果（memberId）をmemberEntityに格納
		memberEntity = memberRepository.getMemberDetail(memberId);

		//memberEntityからmemberFormにデータ変換
		memberForm = convert(memberEntity);

		return memberForm;

	}

	/**
	 * addMemberメソッドとgetRegistMemberメソッドをまとめて実行
	 * @param form
	 * @return form
	 * @throws Exception
	 */
	public MemberForm modifyMemberAndGetData(MemberForm form) throws Exception {

		if (updateMember(form)) {//addMemberメソッドにform（MemberForm）が入っているか判定
			//レポジトリクラスのメソッドで検索した値をEntityクラスに格納し、Formクラスのデータ型に変換した値が格納されている
			form = getMemberDetail(Integer.parseInt(form.getMemberId()));
			return form;

		} else {
			//addMemberメソッドにform（MemberForm）が入っていない
			form = null;
			return form;
		}
	}

	/**
	 *退会フラグを変更 
	 * @param memberId
	 * @throws Exception
	 */
	public void withdrawMember(int memberId) throws Exception {
		memberRepository.updateValidFlag("9", memberId); // 退会フラグを9にする

	}

	/**
	 * MemberEntityをMemberFormに変換する
	 * @param entityList
	 * @return
	 */
	private MemberForm convert(MemberEntity entityList) {

		MemberForm formList = new MemberForm();
		formList = modelMapper.map(entityList, MemberForm.class);
		formList.setMemberBirthday(formList.getMemberBirthday().replaceAll("-", ""));

		return formList;
	}
}
