package jp.co.kenfurni.staff.application.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.repository.StaffCategoryRepository;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;

@SpringBootTest
class StaffCategoryDetailServiceTest {
    @InjectMocks
    private StaffCategoryDetailService categoryDetailService;

    @Mock
    private StaffCategoryService staffCategoryService;

    @Mock
    private StaffSubcategoryService staffSubcategoryService;

    @Mock
    private StaffCategoryRepository staffCategoryRepository;

    @Test
    void update_カテゴリ名が変更される場合_更新成功メッセージが返る() throws Exception {
        CategoryForm before = new CategoryForm();
        before.setCategoryId("01");
        before.setCategoryName("ベッド");
        before.setValidFlag("0");

        CategoryForm input = new CategoryForm();
        input.setCategoryId("01");
        input.setCategoryName("寝具");
        input.setValidFlag("0");

        when(staffCategoryService.getCategoryDetail("01")).thenReturn(before);
        when(staffCategoryService.getCategoryListSearchByCategoryName("寝具")).thenReturn(List.of()); // 重複なし
        when(staffCategoryRepository.updateCategoryName("寝具", "01")).thenReturn(1); // 更新成功

        String result = categoryDetailService.update(input);
        assertThat(result).isEqualTo("カテゴリー情報を更新しました。");
    }

}
