package jp.co.kenfurni.staff.application.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.repository.StaffCategoryRepository;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;

@SpringBootTest
class StaffCategoryListServiceTest {
	
	@InjectMocks
    private StaffCategoryListService staffCategoryListService;
	
	@Mock
    private StaffCategoryService staffCategoryService;

    @Mock
    private StaffCategoryRepository staffCategoryRepository;
    
    @Mock
    private StaffSubcategoryService staffSubcategoryService;


    

	@DisplayName("setCategoryList：カテゴリ名・無効フラグ・nullセットが正しく処理されること")
	@Test
	void setCategoryList_カテゴリ整形処理が正しく行われること() throws Exception {
	    // ▼ 入力データ作成
	    CategoryForm category1 = new CategoryForm();
	    category1.setCategoryId("04");
	    category1.setCategoryName("椅子・チェア");
	    category1.setValidFlag("0"); // 有効

	    List<CategoryForm> categoryList = List.of(category1);

	    CategoryForm sub1 = new CategoryForm();
	    sub1.setCategoryId("04");
	    sub1.setSubcategoryId("01");
	    sub1.setSubcategoryName("ダイニングチェア");
	    sub1.setValidFlag("0"); // 有効

	    CategoryForm sub2 = new CategoryForm();
	    sub2.setCategoryId("04");
	    sub2.setSubcategoryId("02");
	    sub2.setSubcategoryName("座椅子");
	    sub2.setValidFlag("9"); // 無効

	    List<CategoryForm> subcategoryList = List.of(sub1, sub2);

	    // ▼ テスト対象のサービスを生成
	    List<CategoryForm> result = staffCategoryListService.setCategoryList(categoryList, subcategoryList, "1");

	    // ▼ アサーション
	    assertThat(result).hasSize(2);

	    // 1件目の設定を確認
	    CategoryForm first = result.get(0);
	    assertThat(first.getCategoryId()).isEqualTo("04");
	    assertThat(first.getCategoryName()).isEqualTo("椅子・チェア");
	    assertThat(first.getSubcategoryId()).isEqualTo("01");
	    assertThat(first.getSubcategoryName()).isEqualTo("ダイニングチェア");
	    assertThat(first.getCValidFlag()).isNull();
	    assertThat(first.getSValidFlag()).isNull();
	    assertThat(first.getValidFlag()).isNull();

	    // 2件目の設定を確認
	    CategoryForm second = result.get(1);
	    assertThat(second.getCategoryId()).isNull();
	    assertThat(second.getCategoryName()).isNull();
	    assertThat(second.getCValidFlag()).isNull();
	    assertThat(second.getSubcategoryId()).isEqualTo("02");
	    assertThat(second.getSubcategoryName()).isEqualTo("座椅子");
	    assertThat(second.getSValidFlag()).isEqualTo("無効");
	    assertThat(second.getCValidFlag()).isNull();
	    assertThat(second.getValidFlag()).isNull();
	}

	@Test
    void setAllCategoryAndSubcategoryList_全カテゴリに対応するサブカテゴリが整形されること() throws Exception {
        // カテゴリリスト1
		CategoryForm cat1 = new CategoryForm();
		cat1.setCategoryId("01");
		cat1.setCategoryName("ベッド");
		cat1.setValidFlag("0");
		// カテゴリリスト2
		CategoryForm cat2 = new CategoryForm();
		cat2.setCategoryId("02");
		cat2.setCategoryName("テーブル・机");
		cat2.setValidFlag("0");
		
        List<CategoryForm> categoryList = List.of(cat1, cat2);

        // 各カテゴリに対応するサブカテゴリをモック化
        CategoryForm sub1 = new CategoryForm();
        sub1.setCategoryId("01");
        sub1.setSubcategoryId("01");
        sub1.setSubcategoryName("収納付きベッド");
        sub1.setValidFlag("0");

        CategoryForm sub2 = new CategoryForm();
        sub2.setCategoryId("01");
        sub2.setSubcategoryId("02");
        sub2.setSubcategoryName("ローベッド・フロアベッド");
        sub2.setValidFlag("0");
        
        CategoryForm sub3 = new CategoryForm();
        sub3.setCategoryId("02");
        sub3.setSubcategoryId("01");
        sub3.setSubcategoryName("ダイニングテーブルセット");
        sub3.setValidFlag("0");

        CategoryForm sub4 = new CategoryForm();
        sub4.setCategoryId("02");
        sub4.setSubcategoryId("02");
        sub4.setSubcategoryName("ローテーブル・座卓");
        sub4.setValidFlag("9");

        CategoryForm sub5 = new CategoryForm();
        sub5.setCategoryId("02");
        sub5.setSubcategoryId("03");
        sub5.setSubcategoryName("パソコンデスク・PCデスク");
        sub5.setValidFlag("0");

        List<CategoryForm> subcategoryList = List.of(sub1, sub2, sub3, sub4, sub5);


        when(staffSubcategoryService.getSubcategory("01")).thenReturn(List.of(sub1, sub2));
        when(staffSubcategoryService.getSubcategory("02")).thenReturn(List.of(sub3, sub4, sub5));

        // 呼び出し
        List<CategoryForm> result = staffCategoryListService.setAllCategoryAndSubcategoryList(categoryList);
        assertThat(result).hasSize(5);
        //1列目
        assertThat(result.get(0).getCategoryId()).isEqualTo("01");
	    assertThat(result.get(0).getCategoryName()).isEqualTo("ベッド");
	    assertThat(result.get(0).getSubcategoryId()).isEqualTo("01");
	    assertThat(result.get(0).getSubcategoryName()).isEqualTo("収納付きベッド");
	    assertThat(result.get(0).getCValidFlag()).isNull();
	    assertThat(result.get(0).getSValidFlag()).isNull();
	    assertThat(result.get(0).getValidFlag()).isNull();
	    
	    //2列目
	    assertThat(result.get(1).getCategoryId()).isNull();
	    assertThat(result.get(1).getCategoryName()).isNull();
	    assertThat(result.get(1).getCValidFlag()).isNull();
	    assertThat(result.get(1).getSubcategoryId()).isEqualTo("02");
	    assertThat(result.get(1).getSubcategoryName()).isEqualTo("ローベッド・フロアベッド");
	    assertThat(result.get(1).getSValidFlag()).isNull();
	    assertThat(result.get(1).getValidFlag()).isNull();
	    
	    //3列目
        assertThat(result.get(2).getCategoryId()).isEqualTo("02");
	    assertThat(result.get(2).getCategoryName()).isEqualTo("テーブル・机");
	    assertThat(result.get(2).getSubcategoryId()).isEqualTo("01");
	    assertThat(result.get(2).getSubcategoryName()).isEqualTo("ダイニングテーブルセット");
	    assertThat(result.get(2).getCValidFlag()).isNull();
	    assertThat(result.get(2).getSValidFlag()).isNull();
	    assertThat(result.get(2).getValidFlag()).isNull();
	    
	    //4列目
	    assertThat(result.get(3).getCategoryId()).isNull();
	    assertThat(result.get(3).getCategoryName()).isNull();
	    assertThat(result.get(3).getCValidFlag()).isNull();
	    assertThat(result.get(3).getSubcategoryId()).isEqualTo("02");
	    assertThat(result.get(3).getSubcategoryName()).isEqualTo("ローテーブル・座卓");
	    assertThat(result.get(3).getSValidFlag()).isEqualTo("無効");
	    assertThat(result.get(3).getValidFlag()).isNull();
	    
	    //5列目
	    assertThat(result.get(4).getCategoryId()).isNull();
	    assertThat(result.get(4).getCategoryName()).isNull();
	    assertThat(result.get(4).getCValidFlag()).isNull();
	    assertThat(result.get(4).getSubcategoryId()).isEqualTo("03");
	    assertThat(result.get(4).getSubcategoryName()).isEqualTo("パソコンデスク・PCデスク");
	    assertThat(result.get(4).getSValidFlag()).isNull();
	    assertThat(result.get(4).getValidFlag()).isNull();
	    

    }

}
