package jp.co.kenfurni.application.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.domain.entity.CategoryEntity;
import jp.co.kenfurni.domain.repository.CategoryRepository;
import jp.co.kenfurni.presentation.form.TopForm;

/**
 * @author <<作成者 瀬浪ゆりあ>>
 * @version 1.0.0
 *
 */
@Service
public class CategoryService {
	
    private CategoryRepository categoryRepository;
	private ModelMapper modelMapper;

	/**
	 * CategoryServiceのコンストラクタ。<br>
	 * 
	 * カテゴリ情報の取得を行うリポジトリと、エンティティ⇔DTOの変換を担当するModelMapperを注入する。<br>
	 * これにより、サービスクラス内でデータの取得と変換処理を簡潔に行うことができる。
	 *
	 * @param categoryRepository 大分類情報を取得するリポジトリ
	 * @param modelMapper       DTOとエンティティ間のマッピングを行うModelMapper
	 */
	public CategoryService(CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }
	
	/**
	 * 大分類情報の一覧を取得するメソッド。<br>
	 * 
	 * データベースから大分類情報を取得し、DTO (`TopForm`) のリストに変換して返す。<br>
	 * `categoryRepository.getCategoryAllList()` を利用して、全ての大分類データを取得後、<br>
	 * `convert()` メソッドを使いDTO形式へ変換する。
	 *
	 * @param form クライアントから受け取るフォームデータ
	 * @return 変換された大分類リスト (`List<TopForm>`)
	 * @throws Exception データ取得または変換処理中にエラーが発生した場合
	 */
	public List<TopForm> getCategoryList() throws Exception {

		List<CategoryEntity> entityList = null;
		List<TopForm> formList = null;

		entityList = categoryRepository.getCategoryAllList();
		formList = convert(entityList);

		return formList;
	}

	/**
	 * 大分類エンティティのリストを DTO (`TopForm`) のリストへ変換するメソッド。<br>
	 *
	 * `ModelMapper` を使用して `CategoryEntity` のオブジェクトを `TopForm` にマッピングし、<br>
	 * DTOリストとして返す。これにより、エンティティデータをビュー層で扱いやすい形に変換する。
	 *
	 * @param entityList 変換対象の `CategoryEntity` のリスト
	 * @return `TopForm` に変換されたDTOリスト
	 */
	private List<TopForm> convert(List<CategoryEntity> entityList) {

		List<TopForm> formList = new ArrayList<TopForm>();

		for (CategoryEntity entity : entityList) {
			TopForm form = modelMapper.map(entity, TopForm.class);
			formList.add(form);
		}

		return formList;
	}
}
