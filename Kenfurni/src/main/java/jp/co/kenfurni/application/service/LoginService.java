/**----------------------------------------------------------------------------																				
												
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：<<LoginService.java>>																				
 * 概要　　　　　　：処理概要を記述																				
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：<<2025/06/06>> 																			
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/																				

package jp.co.kenfurni.application.service;

import org.modelmapper.ModelMapper;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.common.session.LoginSession;
import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.domain.repository.MemberRepository;
import jp.co.kenfurni.presentation.form.LoginForm;

/**											
 * @author 									
 * @version 1.0.0											
 *											
 */											

@Service
public class LoginService {
	
	/** <<MemberRepositoryを使うためのフィールド宣言>> */
    private MemberRepository memberRepository;
	
    /**													
     * <<LoginServiceのコンストラクタ>>													
     *													
     * @param <<memberRepository>>
     * 　　　　<<会員情報にアクセスするためのリポジトリ>>												
     */													
	public LoginService(MemberRepository memberRepository, ModelMapper modelMapper) {
		//コンストラクタの引数として受け取ったmemberRepositoryを、this.memberRepositoryに代入する
		this.memberRepository = memberRepository;  
      
    }
	
	/**														
	 * <<ログインフォームの情報をもとにユーザー認証を行う。>>														
	 *														
	 * @param <<loginForm>>														
	 *            <<ユーザーが入力したログインIDとパスワードを格納したフォーム>>														
	 * @return <<LoginSession, null>>														
	 *            <<認証に成功した場合はLoginSession、失敗した場合はnull>>														
	 * @throws <<Exception>>														
	 *             ユーザー情報を変換時などにエラーが発生した場合												
	 */														
	public LoginSession authenticate(LoginForm loginForm) throws Exception {
		//loginForm.getLoginId()で取得した値をloginIdに代入
		String loginId = loginForm.getLoginId(); 
		//loginForm.getPassword()で取得した値をpasswordに代入
		String password = loginForm.getPassword();  
		
		try {
			//ログインIDとパスワードでデータベースからユーザーを探す
			MemberEntity memberEntity = memberRepository.searchUser(loginId, password);
			//見つかったユーザー情報をセッション情報に変換
			LoginSession user = convert(memberEntity);
			//認証に成功したユーザー情報を返す
			return user;
		//ユーザーが存在しなかったときnullを返す
		} catch (EmptyResultDataAccessException e) {
			return null;
		}
	
	}
	
	/**														
	 * <<会員エンティティの情報をLoginSession形式に変換する。>>														
	 *														
	 * @param <<entityList>>														
	 *            <<データベースから取得した会員情報>>														
	 * @return <<LoginSession>>														
	 *            <<ログインセッション用の情報>>												
	 */		
	private LoginSession convert(MemberEntity entityList) {
		 //新しくLoginSessionオブジェクトを作成
		 LoginSession session = new LoginSession();
		 //MemberEntity から会員ID、名前、ポイントを取り出して、LoginSession にコピー
		 session.setMemberId(entityList.getMemberId());
		 session.setMemberName(entityList.getMemberName());
		 session.setMemberPoint(entityList.getMemberPoint());
		 //完成したセッション情報を返す
		return session;
	}

}
