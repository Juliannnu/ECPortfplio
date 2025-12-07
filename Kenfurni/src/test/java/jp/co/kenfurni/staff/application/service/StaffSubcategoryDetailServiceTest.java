package jp.co.kenfurni.staff.application.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.kenfurni.staff.domain.repository.StaffSubcategoryRepository;
import jp.co.kenfurni.staff.presentation.form.CategoryForm;

@SpringBootTest
class StaffSubcategoryDetailServiceTest {
	
	@InjectMocks
	StaffSubcategoryDetailService service;
	@Mock
	StaffSubcategoryService staffSubcategoryService;
	@Mock
	StaffSubcategoryRepository staffSubcategoryRepository;
	
	
	@Test
	@DisplayName("名称だけ変更された場合、重複がなければ更新成功メッセージが返る")
	void update_名称変更_重複なし_更新される() throws Exception {
	    CategoryForm form = new CategoryForm();
	    form.setCategoryId("01");
	    form.setSubcategoryId("01");
	    form.setSubcategoryName("新しいベッド");
	    form.setValidFlag("0");

	    CategoryForm before = new CategoryForm();
	    before.setCategoryId("01");
	    before.setSubcategoryId("01");
	    before.setSubcategoryName("ベッド");
	    before.setValidFlag("0");

	    when(staffSubcategoryService.getSubcategoryBySubcategoryId("01", "01")).thenReturn(before);
	    when(staffSubcategoryService.getSubcategoryListSearchBySubcategoryName("新しいベッド")).thenReturn(List.of());
	    when(staffSubcategoryRepository.updateSubcategoryName("新しいベッド", "01", "01")).thenReturn(1);

	    String result = service.update(form);

	    assertThat(result).isEqualTo("カテゴリー情報を更新しました。");
	}
	
	@Test
	@DisplayName("有効フラグが変更された場合、更新処理が行われ成功メッセージが返る")
	void update_フラグ変更あり_更新される() throws Exception {
	    CategoryForm form = new CategoryForm();
	    form.setCategoryId("01");
	    form.setSubcategoryId("01");
	    form.setSubcategoryName("ベッド");
	    form.setValidFlag("9"); // 無効に変更

	    CategoryForm before = new CategoryForm();
	    before.setCategoryId("01");
	    before.setSubcategoryId("01");
	    before.setSubcategoryName("ベッド");
	    before.setValidFlag("0"); // 有効だった

	    when(staffSubcategoryService.getSubcategoryBySubcategoryId("01", "01")).thenReturn(before);
	    when(staffSubcategoryRepository.updateValidFlag(9, "01", "01")).thenReturn(1);

	    String result = service.update(form);

	    assertThat(result).isEqualTo("カテゴリー情報を更新しました。");
	}
	
	@Test
	@DisplayName("更新対象が既存データと一致する場合、空白が返る")
	void update_変化なし_空文字列を返す() throws Exception {
	    // 入力
	    CategoryForm form = new CategoryForm();
	    form.setCategoryId("01");
	    form.setSubcategoryId("01");
	    form.setSubcategoryName("ベッド");
	    form.setValidFlag("0");

	    // モック
	    CategoryForm before = new CategoryForm();
	    before.setCategoryId("01");
	    before.setSubcategoryId("01");
	    before.setSubcategoryName("ベッド");
	    before.setValidFlag("0");

	    when(staffSubcategoryService.getSubcategoryBySubcategoryId("01", "01")).thenReturn(before);

	    String result = service.update(form);

	    assertThat(result).isEqualTo(" ");
	}
		

}
