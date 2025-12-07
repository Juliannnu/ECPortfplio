/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffCategoryRepository>>
 * 概要　　　　　　：カテゴリテーブル（大分類）に対するデータ操作を担当するリポジトリクラス。
 *                    JdbcTemplateを利用してデータベースアクセスを行い、
 *                    カテゴリ情報の取得・検索・更新・登録機能を提供する。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */
package jp.co.kenfurni.staff.domain.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.CategoryEntity;
import jp.co.kenfurni.staff.infrastructure.mapper.CategoryRowMapper;

/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Repository
public class StaffCategoryRepository {
	
	private RowMapper<CategoryEntity> categoryRowMapper = new CategoryRowMapper();
	private JdbcTemplate jdbcTemplate;
	
	/**
	 * コンストラクタ。
	 * 
	 * JdbcTemplateをDI（依存性注入）で受け取り、データベースアクセス用のテンプレートとして保持する。
	 * 
	 * @param jdbcTemplate データベース操作を行うためのJdbcTemplateインスタンス
	 */
	public StaffCategoryRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	
	/**
	 * 全カテゴリ情報（大分類）を取得する。
	 * 
	 * m_categoryテーブルから全レコードを取得し、category_id順にソートして返す。
	 * 
	 * @return 全カテゴリのリスト
	 * @throws Exception SQL実行時の例外が発生した場合
	 */
	public List<CategoryEntity> getCategoryAllList() throws Exception {

		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_category");
		sb.append(" ORDER BY");
		sb.append(" category_id");
		String sql = sb.toString();

		List<CategoryEntity> categoryEntityList = jdbcTemplate.query(sql, categoryRowMapper);

		return categoryEntityList;
	}
	
	/**
	 * 指定されたカテゴリIDに該当するカテゴリ情報を取得する。
	 * 
	 * @param categoryId 取得対象のカテゴリID
	 * @return 対応するCategoryEntityオブジェクト
	 * @throws Exception SQL実行時の例外が発生した場合
	 */
	public CategoryEntity getCategory(String categoryId) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_category");
		sb.append(" WHERE");
		sb.append(" category_id = ?");
		String sql = sb.toString();

		CategoryEntity categoryEntity = jdbcTemplate.queryForObject(sql, categoryRowMapper, categoryId);

		return categoryEntity;
	}
	
	
	/**
	 * 指定されたカテゴリ名に一致するカテゴリ情報を検索する。
	 * 
	 * @param categoryName 検索対象のカテゴリ名
	 * @return 該当するカテゴリ情報のリスト
	 * @throws Exception SQL実行時の例外が発生した場合
	 */
	public List<CategoryEntity> searchByCategoryName(String categoryName) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_category");
		sb.append(" WHERE");
		sb.append(" category_name = ?");
		String sql = sb.toString();

		List<CategoryEntity> categoryEntity = jdbcTemplate.query(sql, categoryRowMapper, categoryName);

		return categoryEntity;
	}
	
	
	/**
	 * 指定されたカテゴリIDのvalid_flagを更新する。
	 * 
	 * @param validFlag 設定するvalid_flagの値（有効/無効フラグ）
	 * @param categoryId 更新対象のカテゴリID
	 * @return 更新された行数
	 * @throws Exception SQL実行時の例外が発生した場合
	 */
	public int updateValidFlag(int validFlad, String categoryId) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("UPDATE");
		sb.append(" m_category");
		sb.append(" SET valid_flag = ?");
		sb.append(" WHERE category_id = ?");
		String sql = sb.toString();

		int successRowNum = jdbcTemplate.update(sql, validFlad, categoryId);

		return successRowNum;
	}
	
	
	/**
	 * 指定されたカテゴリIDのカテゴリ名を更新する。
	 * 
	 * @param categoryName 新しいカテゴリ名
	 * @param categoryId 更新対象のカテゴリID
	 * @return 更新された行数
	 * @throws Exception SQL実行時の例外が発生した場合
	 */
	public int updateCategoryName(String categoryName, String categoryId) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("UPDATE");
		sb.append(" m_category");
		sb.append(" SET category_name = ?");
		sb.append(" WHERE category_id = ?");
		String sql = sb.toString();

		int successRowNum = jdbcTemplate.update(sql, categoryName, categoryId);

		return successRowNum;
	}
	
	/**
	 * 新しいカテゴリを登録する。
	 * 
	 * valid_flagは初期値0（有効）で設定される。
	 * 
	 * @param categoryName 登録するカテゴリ名
	 * @return 登録に成功した行数
	 * @throws Exception SQL実行時の例外が発生した場合
	 */
	public int insertCategory(String categoryName) throws Exception {
		
		String validFlag = "0";
		
		StringBuilder sb = new StringBuilder();
		sb.append("INSERT INTO");
		sb.append(" m_category");
		sb.append(" VALUES(default, ?, ?)");
		String sql = sb.toString();

		int successRowNum = jdbcTemplate.update(sql, categoryName, validFlag);

		return successRowNum;
	}
	
	
}
