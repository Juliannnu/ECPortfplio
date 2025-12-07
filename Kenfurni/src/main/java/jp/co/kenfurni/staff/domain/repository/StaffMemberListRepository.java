/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffMemberListRepository>>
 * 概要　　　　　　：管理側の会員テーブルとのデータのやり取りを行うリポジトリクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/19>> <<>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.domain.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.MemberEntity;
import jp.co.kenfurni.staff.infrastructure.mapper.MemberRowMapper;
/**
* @author <<>>
* @version 1.0.0
*
*/
@Repository
public class StaffMemberListRepository {
	/**
	 * MemberRowMapperのコンストラクタ。
	 * 
	 * RowMapperはデータベースの ResultSet（memberRowMapperクラス） の各行を <br>
	 * MemberEntity オブジェクトに変換するためのインターフェース。
	 *
	 * jdbcTemplate データベースアクセスを行うための `JdbcTemplate` インスタンス
	 */
	private RowMapper<MemberEntity> memberRowMapper = new MemberRowMapper();
	private JdbcTemplate jdbcTemplate;
	
	public StaffMemberListRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
		
		
}
	/**会員全員検索表示
	 * @return memberList
	 * @throws Exception
	 */
	public List<MemberEntity> getMemberAllList()throws Exception{
		
		StringBuilder sb = createCommonSQL();
		sb.append(" WHERE");
		sb.append(" valid_flag = 0");
		String sql= sb.toString();
		
		List<MemberEntity> memberList = jdbcTemplate.query(sql, memberRowMapper);
		
		return memberList;
	}
	
	/**退会済み会員検索全員表示
	 * @return memberList
	 * @throws Exception
	 */
	public List<MemberEntity> getValidMemberAllList()throws Exception{
		
		StringBuilder sb = createCommonSQL();
		sb.append(" WHERE");
		sb.append(" valid_flag = 9");
		String sql= sb.toString();
		
		List<MemberEntity> memberList = jdbcTemplate.query(sql, memberRowMapper);
		
		return memberList;
	}
	
	/**会員名検索
	 * @param memberName
	 * @return memberList
	 * @throws Exception
	 */
	public List<MemberEntity> getMemberByNameList (String memberName)throws Exception{
		
		StringBuilder sb = createCommonSQL();
		sb.append(" WHERE");
		sb.append(" member_name LIKE ?");
		String sql= sb.toString();
		memberName =  memberName.replace("%","\\%").replace("_","\\_");
		memberName="%"+memberName+"%";
	
		List<MemberEntity> memberList = jdbcTemplate.query(sql, memberRowMapper,memberName);
		return memberList;
	}
	
	
	

			/**memberId に一致する会員情報を取得
			 * @param memberId
			 * @return memberEntity
			 * @throws Exception
			 */
			public MemberEntity getStaffMemberDetail(int memberId) throws Exception{
				
				
				StringBuilder sb = createCommonSQL();
				sb.append(" WHERE");
				sb.append(" member_id = ?");
				String sql= sb.toString();
				
				MemberEntity memberEntity = jdbcTemplate.queryForObject(sql,memberRowMapper,memberId);
				
				
				return  memberEntity;
				
		}
			
			
			/**会員情報のコメントを変更するメソッド。
			 * @param comment
			 * @param memberId
			 * @return numberOfRow
			 * @throws Exception
			 */
			public int staffMemberModify(String comment,String memberId)throws Exception {
				StringBuilder sb = new StringBuilder();
				sb.append("UPDATE");
				sb.append(" t_member");
				sb.append(" SET ");
				sb.append(" comment = ?");
				sb.append(" WHERE");
				sb.append(" member_id = ?");
				String sql= sb.toString();
				
				int numberOfRow = 0;//登録件数
				numberOfRow = jdbcTemplate.update(sql,comment,memberId);
				System.out.println("aaaanumberOfRow"+String.valueOf(numberOfRow));
				return numberOfRow;
				
			}
	
	
			
	/**検索時に使うStringBuilder
	 * @return sb
	 */
	private StringBuilder createCommonSQL() {

		StringBuilder sb = new StringBuilder();
		sb.append("SELECT");
		sb.append(" *");
		sb.append(" FROM");
		sb.append(" t_member");

		return sb;

	}
	
	
}
