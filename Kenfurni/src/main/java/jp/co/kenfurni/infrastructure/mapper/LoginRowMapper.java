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

package jp.co.kenfurni.infrastructure.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.domain.entity.MemberEntity;

public class LoginRowMapper implements RowMapper<MemberEntity> {
	
	@Override
	
	// rs (ResultSet) は SQLクエリの結果をセット
	//RowMapperを使ってMemberEntityにマッピング
	
	public MemberEntity mapRow(ResultSet rs,int rowNum)throws SQLException{
		
		MemberEntity memberEntity = new MemberEntity();
		memberEntity.setMemberId(rs.getInt("member_id"));
		memberEntity.setMemberName(rs.getString("member_name"));
		memberEntity.setMemberPoint(rs.getInt("member_point"));
		
		return memberEntity;
	}
}
