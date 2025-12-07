package jp.co.kenfurni.staff.application.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.entity.SubcategoryEntity;
import jp.co.kenfurni.staff.domain.repository.StaffSubcategoryRepository;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;

@SpringBootTest
class StaffSubcategoryServiceTest {

	@InjectMocks
	StaffSubcategoryService service;
	
	@Mock
    private StaffSubcategoryRepository staffSubcategoryRepository;

    @Mock
    private ModelMapper modelMapper;
    
    @Autowired
    StaffSubcategoryService staffSubcategoryService;
    
    @Test
    @DisplayName("指定カテゴリIDに紐づくサブカテゴリが正しく取得・変換されること")
    void getSubcategory_正常取得() throws Exception {
        // モック用エンティティ
        SubcategoryEntity entity = new SubcategoryEntity();
        entity.setCategoryId("0000000001");
        entity.setSubcategoryId("0000000001");
        entity.setSubcategoryName("収納付きベッド");
        entity.setValidFlag(0);

        List<SubcategoryEntity> entityList = List.of(entity);

        // モック用フォーム
        CategoryForm form = new CategoryForm();
        form.setCategoryId("0000000001");
        form.setSubcategoryId("0000000001");
        form.setSubcategoryName("収納付きベッド");
        form.setValidFlag("0");

        // モック定義
        when(staffSubcategoryRepository.getSubcategoryList("0000000001")).thenReturn(entityList);
        when(modelMapper.map(entity, CategoryForm.class)).thenReturn(form);

        // 実行
        List<CategoryForm> result = service.getSubcategory("0000000001");

        // 検証
        assertThat(result).hasSize(1);
        CategoryForm resultForm = result.get(0);
        assertThat(resultForm.getCategoryId()).isEqualTo("01");
        assertThat(resultForm.getSubcategoryId()).isEqualTo("01");
        assertThat(resultForm.getSubcategoryName()).isEqualTo("収納付きベッド");
        assertThat(resultForm.getValidFlag()).isEqualTo("0");

        verify(staffSubcategoryRepository).getSubcategoryList("0000000001");
    }
    
    
    @Test
    @DisplayName("サブカテゴリ名から該当するサブカテゴリが1件取得され変換されること")
    void getSubcategoryBySubcategoryName_正常取得() throws Exception {
        // ▼ モック用エンティティ
        SubcategoryEntity entity = new SubcategoryEntity();
        entity.setCategoryId("0000000001");
        entity.setSubcategoryId("0000000001");
        entity.setSubcategoryName("収納付きベッド");
        entity.setValidFlag(0);

        // ▼ モック用フォーム
        CategoryForm form = new CategoryForm();
        form.setCategoryId("0000000001");
        form.setSubcategoryId("0000000001");
        form.setSubcategoryName("収納付きベッド");
        form.setValidFlag("0");

        // ▼ モック定義
        when(staffSubcategoryRepository.searchBySubcategoryName("収納付きベッド")).thenReturn(entity);
        when(modelMapper.map(entity, CategoryForm.class)).thenReturn(form);

        // ▼ 実行
        CategoryForm result = service.getSubcategoryBySubcategoryName("収納付きベッド");

        // ▼ 検証
        assertThat(result).isNotNull();
        assertThat(result.getCategoryId()).isEqualTo("01");
        assertThat(result.getSubcategoryId()).isEqualTo("01");
        assertThat(result.getSubcategoryName()).isEqualTo("収納付きベッド");
        assertThat(result.getValidFlag()).isEqualTo("0");

        verify(staffSubcategoryRepository).searchBySubcategoryName("収納付きベッド");
    }
    
    
    @Test
    @DisplayName("カテゴリIDとサブカテゴリIDを指定して1件のサブカテゴリが取得されること")
    void getSubcategoryBySubcategoryId_正常取得() throws Exception {
        // モックデータ作成
        SubcategoryEntity entity = new SubcategoryEntity();
        entity.setCategoryId("0000000001");
        entity.setSubcategoryId("0000000001");
        entity.setSubcategoryName("収納付きベッド");
        entity.setValidFlag(0);

        CategoryForm form = new CategoryForm();
        form.setCategoryId("0000000001");
        form.setSubcategoryId("0000000001");
        form.setSubcategoryName("収納付きベッド");
        form.setValidFlag("0");

        // モックの定義
        when(staffSubcategoryRepository.searchBySubcategoryId("0000000001", "0000000001")).thenReturn(entity);
        when(modelMapper.map(entity, CategoryForm.class)).thenReturn(form);

        // メソッド呼び出し
        CategoryForm result = service.getSubcategoryBySubcategoryId("0000000001", "0000000001");

        // 検証
        assertThat(result).isNotNull();
        assertThat(result.getCategoryId()).isEqualTo("01");
        assertThat(result.getSubcategoryId()).isEqualTo("01");
        assertThat(result.getSubcategoryName()).isEqualTo("収納付きベッド");
        assertThat(result.getValidFlag()).isEqualTo("0");

        verify(staffSubcategoryRepository).searchBySubcategoryId("0000000001", "0000000001");
    }
    
    @Test
    void getSubcategoryListSearchBySubcategoryNameTest() throws Exception {
    	//SELECT * FROM m_subcategory WHERE subcategory_name = "収納付きベッド";
    	List<CategoryForm> form = staffSubcategoryService.getSubcategoryListSearchBySubcategoryName("収納付きベッド");
    	assertThat(form).isNotNull();
    	assertThat(form.size()).isEqualTo(1);
    	assertThat(form.get(0).getSubcategoryName()).isEqualTo("収納付きベッド");
    	
    }
    
    
    @Test
    @DisplayName("サブカテゴリの登録が成功した場合、成功メッセージが返る")
    void registSubcategory_登録成功時に成功メッセージを返す() throws Exception {
    	CategoryForm form = new CategoryForm();
    	form.setCategoryId("01");
    	form.setSubcategoryName("豪華なベッド");
    	String message = staffSubcategoryService.registSubcategory(form);
    	
    	assertThat(message).isEqualTo("カテゴリー情報を登録しました。");
    }




	
	
	
}
