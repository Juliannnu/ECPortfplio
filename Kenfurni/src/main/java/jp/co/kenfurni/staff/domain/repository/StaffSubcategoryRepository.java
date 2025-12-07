/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<StaffSubcategoryRepository>>
 * 概要　　　　　　：カテゴリテーブル（中分類）に対するデータ操作を担当するリポジトリクラス。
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

import jp.co.kenfurni.staff.domain.entity.SubcategoryEntity;
import jp.co.kenfurni.staff.infrastructure.mapper.SubcategoryRowMapper;


/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Repository
public class StaffSubcategoryRepository {
	
	private RowMapper<SubcategoryEntity> subcategoryRowMapper = new SubcategoryRowMapper();
	private JdbcTemplate jdbcTemplate;
	
	/**
	 * コンストラクタ。
	 *
	 * JdbcTemplateを依存性注入により受け取り、当リポジトリ内で利用可能にする。
	 * データベースとのやり取りに使用される。
	 *
	 * @param jdbcTemplate データベースアクセスを行うためのJdbcTemplateインスタンス
	 */
	public StaffSubcategoryRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	
	/**
	 * 指定されたカテゴリIDに紐づく中分類情報を全件取得する。
	 *
	 * @param categoryId 対象となる大分類ID
	 * @return 該当する中分類のリスト
	 * @throws Exception SQL実行時にエラーが発生した場合
	 */
	public List<SubcategoryEntity> getSubcategoryList(String categoryId) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_subcategory WHERE category_id = ?");
		sb.append(" ORDER BY");
		sb.append(" subcategory_id");
		String sql = sb.toString();

		List<SubcategoryEntity> subcategoryEntityList = jdbcTemplate.query(sql, subcategoryRowMapper, categoryId);

		return subcategoryEntityList;
	}
	
	
	/**
	 * 指定された中分類名に一致する中分類情報を1件取得する。
	 *
	 * @param subcategoryName 検索対象の中分類名
	 * @return 該当する中分類エンティティ
	 * @throws Exception SQL実行時にエラーが発生した場合
	 */
	public SubcategoryEntity searchBySubcategoryName(String subcategoryName) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_subcategory WHERE subcategory_name = ?");
		String sql = sb.toString();

		SubcategoryEntity subcategoryEntity = jdbcTemplate.queryForObject(sql, subcategoryRowMapper, subcategoryName);

		return subcategoryEntity;
	}
	
	/**
	 * 指定された大分類IDと中分類IDに一致する中分類情報を1件取得する。
	 *
	 * @param categoryId 大分類ID
	 * @param subcategoryId 中分類ID
	 * @return 該当する中分類エンティティ
	 * @throws Exception SQL実行時にエラーが発生した場合
	 */
	public SubcategoryEntity searchBySubcategoryId(String categoryId, String subcategoryId) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_subcategory WHERE category_id = ? AND subcategory_id = ?");
		String sql = sb.toString();

		SubcategoryEntity subcategoryEntity = jdbcTemplate.queryForObject(sql, subcategoryRowMapper, categoryId, subcategoryId);

		return subcategoryEntity;
	}
	
	/**
	 * 指定された中分類名に一致する中分類情報のリストを取得する。
	 *
	 * @param subcategoryName 検索対象の中分類名
	 * @return 該当する中分類エンティティのリスト
	 * @throws Exception SQL実行時にエラーが発生した場合
	 */
	public List<SubcategoryEntity> searchSubcategoryListBySubcategoryName(String subcategoryName) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_subcategory");
		sb.append(" WHERE");
		sb.append(" subcategory_name = ?");
		String sql = sb.toString();

		List<SubcategoryEntity> categoryEntity = jdbcTemplate.query(sql, subcategoryRowMapper, subcategoryName);

		return categoryEntity;
	}
	
	/**
	 * 指定された大分類IDに紐づく中分類の中で、最大の中分類IDを持つデータを1件取得する。
	 *
	 * @param categoryId 検索対象の大分類ID
	 * @return 最大のsubcategory_idを持つ中分類エンティティ
	 * @throws Exception SQL実行時にエラーが発生した場合
	 */
	public SubcategoryEntity serchMaxSubcategoryId(String categoryId) throws Exception {
		
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM");
		sb.append(" m_subcategory");
		sb.append(" WHERE category_id = ?");
		sb.append(" ORDER BY subcategory_id DESC LIMIT 1");
		String sql = sb.toString();

		SubcategoryEntity categoryEntity = jdbcTemplate.queryForObject(sql, subcategoryRowMapper, categoryId);

		return categoryEntity;
	}
	
	
	/**
	 * 中分類の有効フラグ（valid_flag）を更新する。
	 *
	 * @param validFlag 設定するフラグの値（0: 有効、1: 無効など）
	 * @param categoryId 対象の大分類ID
	 * @param subcategoryId 対象の中分類ID
	 * @return 更新に成功した行数
	 * @throws Exception SQL実行時にエラーが発生した場合
	 */
	public int updateValidFlag(int validFlad, String categoryId, String subcategoryId) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("UPDATE");
		sb.append(" m_subcategory");
		sb.append(" SET valid_flag = ?");
		sb.append(" WHERE category_id = ? AND subcategory_id = ?");
		String sql = sb.toString();

		int successRowNum = jdbcTemplate.update(sql, validFlad, categoryId, subcategoryId);

		return successRowNum;
	}
	
	/**
	 * 中分類名を更新する。
	 *
	 * @param subcategoryName 新しい中分類名
	 * @param categoryId 対象の大分類ID
	 * @param subcategoryId 対象の中分類ID
	 * @return 更新に成功した行数
	 * @throws Exception SQL実行時にエラーが発生した場合
	 */
	public int updateSubcategoryName(String subcategoryName, String categoryId, String subcategoryId) throws Exception {
		
		StringBuilder sb = new StringBuilder();
		sb.append("UPDATE");
		sb.append(" m_subcategory");
		sb.append(" SET subcategory_name = ?");
		sb.append(" WHERE category_id = ? AND subcategory_id = ?");
		String sql = sb.toString();

		int successRowNum = jdbcTemplate.update(sql, subcategoryName, categoryId, subcategoryId);

		return successRowNum;
	}
	
	/**
	 * 新しい中分類を登録する。
	 *
	 * @param categoryId 紐づける大分類ID
	 * @param subcategoryId 登録する中分類ID
	 * @param subcategoryName 登録する中分類名
	 * @return 登録に成功した行数
	 * @throws Exception SQL実行時にエラーが発生した場合
	 */
	public int insertSubcategory(String categoryId, String subcategoryId,  String subcategoryName) throws Exception {
		
		String validFlag = "0";
		
		StringBuilder sb = new StringBuilder();
		sb.append("INSERT INTO");
		sb.append(" m_subcategory");
		sb.append(" VALUES(?, ?, ?, ?)");
		String sql = sb.toString();

		int successRowNum = jdbcTemplate.update(sql, categoryId, subcategoryId, subcategoryName, validFlag);

		return successRowNum;
	}
	

}
