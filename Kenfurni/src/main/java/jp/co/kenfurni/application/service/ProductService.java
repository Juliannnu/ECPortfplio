/**----------------------------------------------------------------------------
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<ProductService>>
 * 概要　　　　　　：商品情報を取得・変換する専用のサービス
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者 
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.application.service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.domain.entity.ProductEntity;
import jp.co.kenfurni.domain.repository.ProductRepository;
import jp.co.kenfurni.presentation.form.TopForm;

/**
 * @author 
 * @version 1.0.0
 *
 */
@Service
public class ProductService {
	
    private ProductRepository productRepository;
	private ModelMapper modelMapper;

	/**
	 * ProductServiceのコンストラクタ。<br>
	 * 
	 * 商品情報の取得を行うリポジトリと、エンティティ⇔DTOの変換を担当するModelMapperを注入する。<br>
	 * これにより、サービスクラス内でデータの取得と変換処理を簡潔に行うことができる。
	 *
	 * @param productRepository 商品情報を取得するリポジトリ
	 * @param modelMapper       DTOとエンティティ間のマッピングを行うModelMapper
	 */
	public ProductService(ProductRepository productRepository, ModelMapper modelMapper) {
        this.productRepository = productRepository;
        this.modelMapper = modelMapper;
    }
	
	/**
	 * カテゴリIDをもとに商品情報の一覧を取得するメソッド。<br>
	 *
	 * クライアントから受け取った TopForm オブジェクトのカテゴリID・サブカテゴリIDを使い、<br>
	 * 選択されたカテゴリ／サブカテゴリに対応する商品情報をデータベースから取得する。<br>
	 * 
	 * 商品情報（ProductEntity）の取得後、DTO形式（TopForm）へ変換して返す。<br>
	 * 未選択の項目は "選択してください" という値で判定される。
	 *
	 * @param form クライアントから受け取るフォームデータ（カテゴリID・サブカテゴリIDを含む）
	 * @return 変換された商品リスト（List<TopForm>）
	 * @throws Exception データ取得または変換処理中にエラーが発生した場合
	 */
	public List<TopForm> getProductListByCategory(TopForm form) throws Exception {

		List<ProductEntity> entityList = null;
		List<TopForm> formList = null;
		
		String categoryId = form.getCategoryId();
		String subcategoryId = form.getSubcategoryId();
		
		
		
		if(!categoryId.equals("選択してください")) {
			//カテゴリIDが選択してくださいではない場合
			if(!subcategoryId.equals("選択してください")) {
				//サブカテゴリIDが選択してくださいではない場合
				entityList = productRepository.getProductListBySubcategoryId(categoryId, subcategoryId);
			}else {
				entityList = productRepository.getProductListByCategoryId(categoryId);
			}
			
			formList = convert(entityList);
			
			
		}
		
		return formList;
	}
	
	/**
	 * 商品名を元に商品情報の一覧を取得するメソッド。<br>
	 *
	 * クライアントから受け取った商品名文字列を使って、<br>
	 * 該当する商品情報をデータベースから取得し、DTO形式（TopForm）に変換して返す。<br>
	 * 空文字や未入力の場合は検索処理を行わない。<br>
	 *
	 * @param inputProductName 検索対象の商品名（部分一致を想定）
	 * @return 変換された商品リスト（List<TopForm>）。検索条件に一致しない場合はnullまたは空リストを返す可能性あり。
	 * @throws Exception データ取得または変換処理中にエラーが発生した場合
	 */
	public List<TopForm> getProductListByPuroductName(String inputProductName) throws Exception {

		List<ProductEntity> entityList = null;
		List<TopForm> formList = null;
		
		
				
		if(!inputProductName.isBlank()) {
			
			entityList = productRepository.getProductListByPuroductName(inputProductName);
			
			formList = convert(entityList);
					
		}
		
		return formList;
	}
	
	/**
	 * 指定した期間内で発売日が早い順にソートされた上位5件の商品情報を取得するメソッド。<br>
	 *
	 * 発売日が {@code month1} から {@code month2} の間にある商品データをデータベースから取得し、<br>
	 * DTO（TopForm）のリストに変換して返却する。<br>
	 * 発売日の昇順でソートされ、件数は最大5件に限定される（取得側で制御）。<br>
	 *
	 * @param month1 期間の開始日（含む）
	 * @param month2 期間の終了日（含む）
	 * @return DTOに変換された商品リスト（List<TopForm>）
	 * @throws Exception データ取得または変換処理中にエラーが発生した場合
	 */
	public List<TopForm> getNextMonthProductList(Date month1, Date month2) throws Exception {

		List<ProductEntity> entityList = null;
		List<TopForm> formList = null;
			
		entityList = productRepository.getReleaseProductList(month1, month2);
			
		formList = convert(entityList);
					
		
		return formList;
	}
	

	/**
	 * 商品エンティティのリストを DTO（TopForm）のリストへ変換するメソッド。<br>
	 *
	 * ModelMapper を使用して ProductEntity オブジェクトを TopForm にマッピングし、<br>
	 * 画面表示やクライアント返却などに適した DTO リストとして返す。<br>
	 *
	 * @param entityList 変換対象の ProductEntity のリスト
	 * @return TopForm に変換された DTO リスト
	 */
	private List<TopForm> convert(List<ProductEntity> entityList) {

		List<TopForm> formList = new ArrayList<TopForm>();

		for (ProductEntity entity : entityList) {
			TopForm form = modelMapper.map(entity, TopForm.class);
			formList.add(form);
		}

		return formList;
	}
}
