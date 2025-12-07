/**----------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffLoginRepository>>
 * 概要　　　　　　：管理側の会員情報を検索するためのサービスクラス
 *
 * <変更履歴>
 * 変更日・変更者　：<<2025/06/26>> <<>>
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/
package jp.co.kenfurni.staff.domain.repository;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.StaffEntity;
import jp.co.kenfurni.staff.infrastructure.mapper.StaffRowMapper;

/**
 * @author <<>>
 * @version 1.0.0
 *
 */
@Repository
public class StaffLoginRepository {
	/**
	 * MemberRowMapperのコンストラクタ。
	 * 
	 * RowMapperはデータベースの ResultSet（staffRowMapperクラス） の各行を <br>
	 * MemberEntity オブジェクトに変換するためのインターフェース。
	 *
	 * jdbcTemplate データベースアクセスを行うための `JdbcTemplate` インスタンス
	 */
	private RowMapper<StaffEntity> staffRowMapper = new StaffRowMapper();
	private JdbcTemplate jdbcTemplate;

	public StaffLoginRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
}


	/**ログイン時に入力されたIDとパスワードを使って、会員情報をデータベースから取得する処理<br>
	 * @param staffId
	 * @param staffPassword
	 * @return
	 */
	public StaffEntity searchStaff(String staffId, String staffPassword) {
	    try {
	        String sql = "SELECT * FROM m_staff WHERE staff_id = ? AND staff_password = ?";
	       //検索の結果1つのレコードがあるか確認。 StaffEntity型のsqlResultに返す。
	        StaffEntity sqlResult =jdbcTemplate.queryForObject(sql, staffRowMapper, staffId, staffPassword);
	        return sqlResult;
	        
	    } catch (EmptyResultDataAccessException e) {
	    	System.out.println("検索結果なし（nullを返す）");

	        return null; // データが見つからない場合は null を返す
	    }
	}
}