/**----------------------------------------------------------------------------																				
 * 																				
 *																				
 * システム名　　　：kenfurni																				
 * プログラム和名　：KEN Interior Shop																				
 * プログラム名　　：StaffProductRegistRepository																			
 * 概要　　　　　　：管理者向けの商品登録サービス																			
 *																				
 * <変更履歴>																				
 * 変更日・変更者　：2025/06/25 作成者　									
 * 変更内容　　　　：初版作成																				
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.staff.domain.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.ProductEntity;
/**
 * 商品登録に関するデータベース操作を行うリポジトリクラス。
 *
 * <p>JDBCを利用して `m_product` テーブルへのデータ挿入（INSERT）処理を実装する。</p>
 */
@Repository
public class StaffProductRegistRepository {
	
	/** データベース操作に使用する JdbcTemplate */
	private JdbcTemplate jdbcTemplate;

    /**
     * StaffProductRegistRepository のコンストラクタ。
     *
     * @param jdbcTemplate データベースアクセスに使用する {@link JdbcTemplate}
     */
	public StaffProductRegistRepository(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

    /**
     * 商品情報をデータベースへ登録するメソッド。
     *
     * <p>指定された {@link ProductEntity} の情報を `m_product` テーブルに挿入する。<br>
     * 全てのカラムを対象にバインドパラメータを設定して登録処理を行う。</p>
     *
     * @param productEntity 登録対象の商品情報を保持したエンティティ
     * @return 登録されたレコード数（通常は 1）
     */	
	public int productRegist(ProductEntity productEntity) {

		StringBuilder sb = new StringBuilder();
		sb.append("INSERT INTO m_product");
		sb.append("(product_id");
		sb.append(" ,product_name");
		sb.append(" ,category_id");
		sb.append(" ,subcategory_id");
		sb.append(" ,product_price");
		sb.append(" ,product_discount_price");
		sb.append(" ,product_image");
		sb.append(" ,product_size");
		sb.append(" ,product_color");
		sb.append(" ,product_material");
		sb.append(" ,product_weight");
		sb.append(" ,product_packingsize");
		sb.append(" ,product_manufacture");
		sb.append(" ,product_sale_startday");
		sb.append(" ,comment");
		sb.append(" ,valid_flag)");
		sb.append("VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
		String sql = sb.toString();
		
		// パラメータの配列を構築
		Object[] paramaters = {
				productEntity.getProductId(),
				productEntity.getProductName(),
				productEntity.getCategoryId(),
				productEntity.getSubcategoryId(),
				productEntity.getProductPrice(),
				productEntity.getProductDiscountPrice(),
				productEntity.getProductImage(),
				productEntity.getProductSize(),
				productEntity.getProductColor(),
				productEntity.getProductMaterial(),
				productEntity.getProductWeight(),
				productEntity.getProductPackingsize(),
				productEntity.getProductManufacture(),
				productEntity.getProductSaleStartday(),
				productEntity.getComment(),
				productEntity.getValidFlag()		
		};
		
		// INSERT文を実行し、挿入された行数を返す
		int numberOfRow = 0;
		numberOfRow = jdbcTemplate.update(sql, paramaters);
		return numberOfRow;
	}

}
