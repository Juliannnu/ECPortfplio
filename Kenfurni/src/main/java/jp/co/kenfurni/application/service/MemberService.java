/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<MemberService>>
 * 概要　　　　　　：会員情報の取得、追加するサービスクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/09>> 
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
public class MemberService {

	private MemberRepository memberRepository;
	private ModelMapper modelMapper;

	/**
	 * MemberServiceのコンストラクタ。<br>
	 * @param memberRepository カテゴリ情報を取得するリポジトリ
	 * @param modelMapper       DTOとエンティティ間のマッピングを行うModelMapper
	 */
	public MemberService(MemberRepository memberRepository, ModelMapper modelMapper) {
		this.memberRepository = memberRepository;
		this.modelMapper = modelMapper;
	}


	
	/**
	 * 1件以上の登録ができてるか確認（１件以上あればisSuccess=true)になる。
	 * @param form
	 * @return isSuccess
	 * @throws Exception
	 */
	public boolean addMember(MemberForm form) throws Exception {

		boolean isSuccess = false;
		String birthday = form.getMemberBirthday();
		birthday = birthday.substring(0, 4) + "-" + 
	               birthday.substring(4, 6) + "-" + 
	               birthday.substring(6, 8);

		Date memberBirthday = Date.valueOf(birthday);
		int memberPayment = Integer.parseInt(form.getMemberPayment());
		int creditType = 0; //支払方法の選択値　デフォルト：現金("9")
		if(memberPayment == 1) {
			creditType = Integer.parseInt(form.getCreditType());
		}
		
		
		Date signupDay =  Date.valueOf(LocalDate.now().toString());
		String validFlag = "0";
		

		if (memberRepository.memberRegist(form.getMemberName(), form.getMemberKana(),
				form.getMemberMail(), form.getMemberPost(),
				form.getMemberAddress(), form.getMemberPhone(),
				memberBirthday, form.getMemberPassword(),signupDay,
				memberPayment, creditType,
				form.getCreditNumber(), form.getCreditName(),
				form.getCreditSecurityNumber(),validFlag) > 0) {
			isSuccess = true;

		}

		return isSuccess;
	}
	
	
	
	/**
	 * MemberFormから名前と電話番号を取得して、それをもとにMemberRepositoryのメソッドを使って会員情報を取得
	 * @param form
	 * @return memberForm
	 * @throws Exception
	 */
	public MemberForm getRegistMember(MemberForm form) throws Exception {
		MemberEntity memberEntity= null;
		MemberForm memberForm = null;
		//レポジトリクラスで検索した結果（MemberName,MemberPhone）をmemberEntityに格納してる
		memberEntity = memberRepository.getMember(form.getMemberName(),form.getMemberPhone());
	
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
	public MemberForm registMemberAndGetData(MemberForm form) throws Exception {
		
		if(addMember(form)) {//addMemberメソッドにform（MemberForm）が入っているか判定
			//レポジトリクラスのメソッドで検索した値をEntityクラスに格納し、Formクラスのデータ型に変換した値が格納されている
			 form = getRegistMember(form);
			 return form;
			 
		}else {//addMemberメソッドにform（MemberForm）が入っていない
			
			form = null;
		
		return form;
	}
	}
	
	
	/**
	 * MemberEntityをMemberFormに変換する
	 * @param entityList
	 * @return
	 */
	protected MemberForm convert(MemberEntity entityList) {
		
		MemberForm formList = new MemberForm();
		formList = modelMapper.map(entityList, MemberForm.class);
		
		return formList;
		}
	
	
	
}
