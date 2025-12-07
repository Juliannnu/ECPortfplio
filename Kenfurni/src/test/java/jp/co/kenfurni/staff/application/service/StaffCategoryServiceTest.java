package jp.co.kenfurni.staff.application.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.entity.CategoryEntity;
import jp.co.kenfurni.staff.domain.repository.StaffCategoryRepository;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;

@SpringBootTest
class StaffCategoryServiceTest {

	@InjectMocks
    private StaffCategoryService service;

    @Mock
    private StaffCategoryRepository staffCategoryRepository;
    
    @Mock
    private ModelMapper modelMapper;
    
    
    
    
    
    @Test
    void getCategoryList_カテゴリ情報が正常に変換されて返される() throws Exception {
    	
    	ModelMapper modelMapper = new ModelMapper();
    	StaffCategoryService service = new StaffCategoryService(staffCategoryRepository, modelMapper);
        // ダミーエンティティ作成
        CategoryEntity entity1 = new CategoryEntity();
        entity1.setCategoryId("0000000001");
        entity1.setCategoryName("ベッド");
        entity1.setValidFlag(0);

        CategoryEntity entity2 = new CategoryEntity();
        entity2.setCategoryId("0000000002");
        entity2.setCategoryName("ソファ");
        entity2.setValidFlag(9);

        List<CategoryEntity> dummyEntityList = List.of(entity1, entity2);
        when(staffCategoryRepository.getCategoryAllList()).thenReturn(dummyEntityList);

        // 実行
        List<CategoryForm> result = service.getCategoryList();

        // 検証
        assertThat(result).hasSize(2);

        CategoryForm form1 = result.get(0);
        assertThat(form1.getCategoryId()).isEqualTo("01");
        assertThat(form1.getCategoryName()).isEqualTo("ベッド");
        assertThat(form1.getValidFlag()).isEqualTo("0");

        CategoryForm form2 = result.get(1);
        assertThat(form2.getCategoryId()).isEqualTo("02");
        assertThat(form2.getCategoryName()).isEqualTo("ソファ");
        assertThat(form2.getValidFlag()).isEqualTo("9");

        verify(staffCategoryRepository, times(1)).getCategoryAllList();
    }
    
    
    @Test
    void getCategoryListSearchByCategoryName_指定名でカテゴリが取得されること() throws Exception {
        // ▼ モック用エンティティ作成
        CategoryEntity entity = new CategoryEntity();
        entity.setCategoryId("0000000001");
        entity.setCategoryName("ソファ");
        entity.setValidFlag(0);

        List<CategoryEntity> entityList = List.of(entity);

        // ▼ モック用フォーム作成
        CategoryForm form = new CategoryForm();
        form.setCategoryId(entity.getCategoryId());
        form.setCategoryName(entity.getCategoryName());
        form.setValidFlag(String.valueOf(entity.getValidFlag()));

        // ▼ モック定義
        when(staffCategoryRepository.searchByCategoryName("ソファ")).thenReturn(entityList);
        when(modelMapper.map(entity, CategoryForm.class)).thenReturn(form);

        // ▼ 実行
        List<CategoryForm> result = service.getCategoryListSearchByCategoryName("ソファ");

        // ▼ 検証
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCategoryId()).isEqualTo("01");
        assertThat(result.get(0).getCategoryName()).isEqualTo("ソファ");
        assertThat(result.get(0).getValidFlag()).isEqualTo("0");

        verify(staffCategoryRepository).searchByCategoryName("ソファ");
    }
    
    
    @Test
    void getCategoryDetail_指定IDのカテゴリが取得され変換されること() throws Exception {
        // ▼ モック用 Entity
        CategoryEntity entity = new CategoryEntity();
        entity.setCategoryId("0000000001");
        entity.setCategoryName("ソファ");
        entity.setValidFlag(0);

        // ▼ モック用 Form
        CategoryForm form = new CategoryForm();
        form.setCategoryId("0000000001");
        form.setCategoryName("ソファ");
        form.setValidFlag("0");

        // ▼ モック定義
        when(staffCategoryRepository.getCategory("0000000001")).thenReturn(entity);
        when(modelMapper.map(entity, CategoryForm.class)).thenReturn(form);

        // ▼ 実行
        CategoryForm result = service.getCategoryDetail("0000000001");

        // ▼ 検証
        assertThat(result).isNotNull();
        assertThat(result.getCategoryId()).isEqualTo("01");
        assertThat(result.getCategoryName()).isEqualTo("ソファ");
        assertThat(result.getValidFlag()).isEqualTo("0");

        verify(staffCategoryRepository).getCategory("0000000001");
    }
    
    @Test
    @DisplayName("カテゴリ登録に成功した場合、成功メッセージが返される")
    void registCategory_正常登録時に成功メッセージを返す() throws Exception {
        // モック：1件成功
        when(staffCategoryRepository.insertCategory("ソファ")).thenReturn(1);

        String result = service.registCategory("ソファ");

        assertThat(result).isEqualTo("カテゴリー情報を登録しました。");
        verify(staffCategoryRepository).insertCategory("ソファ");
    }

    @Test
    @DisplayName("カテゴリ登録に失敗した場合、失敗メッセージが返される")
    void registCategory_登録失敗時に失敗メッセージを返す() throws Exception {
        // モック：0件更新
        when(staffCategoryRepository.insertCategory("ベンチ")).thenReturn(0);

        String result = service.registCategory("ベンチ");

        assertThat(result).isEqualTo("登録に失敗しました。");
        verify(staffCategoryRepository).insertCategory("ベンチ");
    }

}
