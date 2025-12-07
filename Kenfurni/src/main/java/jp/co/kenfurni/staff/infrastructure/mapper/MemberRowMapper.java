/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<MemberRowMapper>>
 * 概要　　　　　　：テーブルの情報をエンティティにマッピングするクラス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　瀬浪　ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */

package jp.co.kenfurni.staff.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.MemberEntity;

public class MemberRowMapper implements RowMapper<MemberEntity> {
	
	@Override
	
	// rs (ResultSet) は SQLクエリの結果をセット
	//RowMapperを使ってMemberEntityにマッピング
	
	public MemberEntity mapRow(ResultSet rs,int rowNum)throws SQLException{
		
		
		
		MemberEntity memberEntity = new MemberEntity();
		
		memberEntity.setMemberId(rs.getInt("member_id"));
		memberEntity.setMemberMail(rs.getString("member_mail"));
		memberEntity.setMemberName(rs.getString("member_name"));
		memberEntity.setMemberKana(rs.getString("member_kana"));
		memberEntity.setMemberPost(rs.getString("member_post"));
		memberEntity.setMemberAddress(rs.getString("member_address"));
		memberEntity.setMemberPhone(rs.getString("member_phone"));
		memberEntity.setMemberBirthday(rs.getDate("member_birthday"));
		memberEntity.setMemberPayment(rs.getInt("member_payment"));
		memberEntity.setCreditType(rs.getInt("credit_type"));
		memberEntity.setCreditNumber(rs.getString("credit_number"));
		memberEntity.setCreditName(rs.getString("credit_name"));
		memberEntity.setCreditSecurityNumber(rs.getString("credit_security_number"));
		memberEntity.setMemberPassword(rs.getString("member_password"));
		memberEntity.setMemberPoint(rs.getInt("member_point"));
		memberEntity.setSignupDay(rs.getDate("signup_day"));
		memberEntity.setWithdrawalDay(rs.getDate("withdrawal_day"));
		memberEntity.setComment(rs.getString("comment"));
		memberEntity.setValidFlag(rs.getInt("valid_flag"));
		
		return memberEntity;
	}
}
