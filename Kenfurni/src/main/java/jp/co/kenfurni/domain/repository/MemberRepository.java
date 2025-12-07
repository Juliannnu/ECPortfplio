/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<MemberRepository>>
 * 概要　　　　　　：リポジトリクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/09>> <<>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.domain.repository;

import java.sql.Date;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.domain.entity.MemberEntity;
import jp.co.kenfurni.infrastructure.mapper.LoginRowMapper;
import jp.co.kenfurni.infrastructure.mapper.MemberRowMapper;

/**	
 * @author <<)>>	
 * @version 1.0.0	
 *	
 */	
@Repository
public class MemberRepository {

	/**
	 * MemberRowMapperのコンストラクタ。
	 * 
	 * RowMapperはデータベースの ResultSet（MemberRowMapperクラス） の各行を <br>
	 * MemberEntity オブジェクトに変換するためのインターフェース。
	 *
	 * jdbcTemplate データベースアクセスを行うための `JdbcTemplate` インスタンス
	 */
	private RowMapper<MemberEntity> memberRowMapper = new MemberRowMapper();
	private RowMapper<MemberEntity> loginRowMapper = new LoginRowMapper();
	private JdbcTemplate jdbcTemplate;

	/**
	 *
	 * @param jdbcTemplate データベースアクセスを行うための `JdbcTemplate` インスタンス
	 */
	public MemberRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	/**
	 * 
	 * 会員情報を追加するメソッド。
	 * 
	 * @param memberName
	 * @param memberKana
	 * @param memberMail
	 * @param memberPost
	 * @param memberAddress
	 * @param memberPhone
	 * @param memberBirthday
	 * @param memberPassword
	 * @param signupDay
	 * @param memberPayment
	 * @param creditType
	 * @param creditNumber
	 * @param creditName
	 * @param creditSecurityNumber
	 * @param validFlag
	 * @return numberOfRow
	 * @throws Exception
	 */
	public int memberRegist(String memberName, String memberKana,
			String memberMail, String memberPost,
			String memberAddress, String memberPhone,
			Date memberBirthday, String memberPassword, Date signupDay,
			int memberPayment, int creditType,
			String creditNumber, String creditName,
			String creditSecurityNumber, String validFlag) throws Exception {
		StringBuilder sb = new StringBuilder();
		sb.append("INSERT INTO");
		sb.append(" t_member");
		sb.append(" (");
		sb.append("member_name");
		sb.append(", member_kana");
		sb.append(", member_mail");
		sb.append(", member_post");
		sb.append(", member_address");
		sb.append(", member_phone");
		sb.append(", member_birthday");
		sb.append(", member_password");
		sb.append(", signup_day");
		sb.append(", member_payment");
		sb.append(", credit_type");
		sb.append(", credit_number");
		sb.append(", credit_name");
		sb.append(", credit_security_number");
		sb.append(", valid_flag");
		sb.append(" )");
		sb.append(" VALUES");
		sb.append(" (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
		String sql = sb.toString();

		int numberOfRow = 0;//登録件数
		numberOfRow = jdbcTemplate.update(sql, memberName, memberKana,
				memberMail, memberPost, memberAddress, memberPhone,
				memberBirthday, memberPassword, signupDay, memberPayment, creditType,
				creditNumber, creditName, creditSecurityNumber, validFlag);
		return numberOfRow;

	}

	
	/**
	 * 
	 * 会員情報を変更するメソッド。
	 * 
	 * @param memberName
	 * @param memberKana
	 * @param memberMail
	 * @param memberPost
	 * @param memberAddress
	 * @param memberPhone
	 * @param memberPassword
	 * @param signupDay
	 * @param memberPayment
	 * @param creditType
	 * @param creditNumber
	 * @param creditName
	 * @param creditSecurityNumber
	 * @param validFlag
	 * @param memberId
	 * @return numberOfRow
	 * @throws Exception
	 */
	public int memberModify(String memberName, String memberKana,
			String memberMail, String memberPost,
			String memberAddress, String memberPhone,
			String memberPassword, Date signupDay,
			int memberPayment, int creditType,
			String creditNumber, String creditName,
			String creditSecurityNumber, String validFlag, String memberId) throws Exception {
		StringBuilder sb = new StringBuilder();
		sb.append("UPDATE");
		sb.append(" t_member");
		sb.append(" SET ");
		sb.append("member_name = ?");
		sb.append(", member_kana = ?");
		sb.append(", member_mail = ?");
		sb.append(", member_post = ?");
		sb.append(", member_address = ?");
		sb.append(", member_phone = ?");
		sb.append(", member_password = ?");
		sb.append(", signup_day = ?");
		sb.append(", member_payment = ?");
		sb.append(", credit_type = ?");
		sb.append(", credit_number = ?");
		sb.append(", credit_name = ?");
		sb.append(", credit_security_number = ?");
		sb.append(", valid_flag = ?");
		sb.append(" WHERE");
		sb.append(" member_id = ?");
		String sql = sb.toString();

		int numberOfRow = 0;//登録件数
		numberOfRow = jdbcTemplate.update(sql, memberName, memberKana,
				memberMail, memberPost, memberAddress, memberPhone,
				memberPassword, signupDay, memberPayment, creditType,
				creditNumber, creditName, creditSecurityNumber, validFlag, memberId);
		return numberOfRow;

	}

	/**
	 * 
	 * 会員情報を退会するメソッド（valid_flagを9に変更する）。
	 * 
	 * @param validFlag
	 * @param memberId
	 * @return jdbcTemplate.update(sql, validFlag, memberId);
	 * @throws Exception
	 */
	public int updateValidFlag(String validFlag, int memberId) throws Exception {
		String sql = "UPDATE t_member SET valid_flag = ? WHERE member_id = ?";
		return jdbcTemplate.update(sql, validFlag, memberId);

	}


	/**
	 * 会員情報 (MemberEntity) をデータベースから取得する処理をして一致する 1件のレコード を検索し、<br>
	 * 結果を MemberEntity オブジェクトにマッピングして返す。
	 * 
	 * @param memberName
	 * @param memberPhone
	 * @return memberEntity
	 * @throws Exception
	 */
	public MemberEntity getMember(String memberName, String memberPhone) throws Exception {

		StringBuilder sb = createViewSQL();
		sb.append(" WHERE");
		sb.append(" member_name = ?");
		sb.append(" AND");
		sb.append(" member_phone = ?");
		String sql = sb.toString();

		MemberEntity memberEntity = jdbcTemplate.queryForObject(sql, memberRowMapper, memberName, memberPhone);
		return memberEntity;

	}


	/**
	 * memberId に一致する会員情報を取得
	 * 
	 * @param memberId
	 * @return memberEntity
	 * @throws Exception
	 */
	public MemberEntity getMemberDetail(int memberId) throws Exception {

		StringBuilder sb = createViewSQL();
		sb.append(" WHERE");
		sb.append(" member_id = ?");
		String sql = sb.toString();

		MemberEntity memberEntity = jdbcTemplate.queryForObject(sql, memberRowMapper, memberId);

		return memberEntity;

	}

	
	/**
	 * 会員登録確認画面で表示する会員の情報をデータベースから取得する
	 * @return sb
	 */
	private StringBuilder createViewSQL() {

		StringBuilder sb = new StringBuilder();
		sb.append("SELECT");
		sb.append(" *");
		sb.append(" FROM");
		sb.append(" t_member");

		return sb;

	}

	/**
	 * ログイン時に会員情報を取得（valid_flag = 0 OR valid_flag IS NULL）
	 * @param loginId
	 * @param password
	 * @return
	 * @throws Exception
	 */
	public MemberEntity searchUser(String loginId, String password) throws Exception {

		StringBuilder sb = new StringBuilder();
		sb.append("SELECT");
		sb.append(" member_id");
		sb.append(", member_name");
		sb.append(", member_point");
		sb.append(" FROM");
		sb.append(" t_member");
		sb.append(" WHERE");
		sb.append(" (");
		sb.append(" member_id = ?");
		sb.append(" OR");
		sb.append(" member_mail = ?");
		sb.append(" )");
		sb.append(" AND");
		sb.append(" member_password = ?");
		sb.append(" AND");
		sb.append(" (");
		sb.append(" valid_flag = 0");
		sb.append(" OR");
		sb.append(" valid_flag IS NULL");
		sb.append(" )");
		String sql = sb.toString();

		MemberEntity memberEntity = jdbcTemplate.queryForObject(sql, loginRowMapper, loginId, loginId, password);
		return memberEntity;

	}

}
