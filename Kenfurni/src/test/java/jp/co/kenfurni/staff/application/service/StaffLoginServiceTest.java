package jp.co.kenfurni.staff.application.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import jp.co.kenfurni.staff.domain.entity.StaffEntity;
import jp.co.kenfurni.staff.domain.repository.StaffLoginRepository;
import jp.co.kenfurni.staff.presentation.form.StaffForm;

@ExtendWith(MockitoExtension.class)
class StaffLoginServiceTest {
	
	@InjectMocks
    private StaffLoginService staffLoginService;

    @Mock
    private StaffLoginRepository  staffLoginRepository ;
    
    @Mock
    private ModelMapper modelMapper;



//	@Test
//	void testStaffLoginService() {
//		fail("まだ実装されていません");
//	}
    
    @Test
    void testGetSearchStaff_Found() throws Exception {
        // Arrange
        String staffId = "1";
        String password = "pass123";
        StaffEntity mockEntity = new StaffEntity();
        mockEntity.setStaffId(staffId);
        mockEntity.setStaffName("井上浩二");

        StaffForm mockForm = new StaffForm();
        mockForm.setStaffId(staffId);
        mockForm.setStaffName("井上浩二");

        when(staffLoginRepository.searchStaff(staffId, password))
        .thenReturn(mockEntity);
        
        when(modelMapper.map(mockEntity, StaffForm.class)).thenReturn(mockForm);
        
        // Act
        StaffForm result = staffLoginService.getSearchStaff(staffId, password);

        // Assert
        assertNotNull(result);
        assertEquals("1", result.getStaffId());
        assertEquals("井上浩二", result.getStaffName());
        System.out.println(result);
    }

    @Test
    void testGetSearchStaff_NotFound() throws Exception {
        // Arrange
        String staffId = "notfound";
        String password = "wrongpass";

        when(staffLoginRepository.searchStaff(staffId, password)).thenReturn(null);

        // Act
        StaffForm result = staffLoginService.getSearchStaff(staffId, password);

        // Assert
        assertNull(result);
        System.out.println("result: " + result);
    }



//	@Test
//	void testGetSearchStaff() {
//		fail("まだ実装されていません");
//	}

}
