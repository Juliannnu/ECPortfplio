/**---------------------------------------------------------------------------																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：<<ReissueService.java>>																				
 * 概要　　　　　　：処理概要を記述																				
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：<<2025/06/06>> 																			
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.application.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.domain.repository.ReissueRepository;

@Service
public class ReissueService {
	
	/** <<ReissueRepositoryを使うためのフィールド宣言>> */
	@Autowired
	private ReissueRepository reissueRepository;
	
	/**														
	 * <<入力されたログインIDと電話番号をもとにユーザー認証を行い、
	 * 認証されたユーザーのパスワードを更新する。>>														
	 *														
	 * @param <<loginId>><<ユーザーが入力したログインID>>														
	 * @param <<phone>><<ユーザーが入力した電話番号>>														
	 * @param <<memberPassword>><<新しく設定するパスワード>>														
	 * @return <<パスワード更新後のMemberEntityオブジェクト>>														
	 * @throws <<IllegalArgumentException>>														
	 * 			<<入力されたログインIDまたは電話番号に一致するユーザーがいない場合>>											
	 */	
	public MemberEntity reissuePassword(String loginId, String phone, String memberPassword) {
		//ユーザー情報を検索
		MemberEntity member = reissueRepository.findByLoginIdAndPhone(loginId, phone);
		//該当ユーザーがいなければ例外を投げる
		if (member == null) {
			throw new IllegalArgumentException("ユーザーが見つかりませんでした。");
		}
		//パスワードを更新し、更新後のユーザー情報を返す
		return reissueRepository.reissuePassword(member.getMemberId(), memberPassword);
	}
}
