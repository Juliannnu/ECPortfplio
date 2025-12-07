package jp.co.kenfurni.staff.domain.repository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.StaffEntity;

@ExtendWith(MockitoExtension.class)
class StaffLoginRepositoryTest  {
	
	@InjectMocks
    private StaffLoginRepository staffLoginRepository;

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private RowMapper<StaffEntity> staffRowMapper;



//	@Test
//	void testStaffLoginRepository() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testSearchStaff() {
//		fail("まだ実装されていません");
	    
    /*ログイン時に入力されたIDとパスワードを使って、会員情報をデータベースから取得する処理*/
    	@SuppressWarnings("unchecked")
		@Test//ログイン情報が正しい場合に、スタッフ情報が正しく取得されるか
	    void testSearchStaff_Found() {
	        // Arrange
	        String staffId = "1";
	        String password = "1234567890";
	        StaffEntity expected = new StaffEntity();
	        expected.setStaffId(staffId);
	        expected.setStaffName("井上浩二");
	
	        when(jdbcTemplate.queryForObject(
	                anyString(),
	                any(RowMapper.class),
	                eq(staffId),
	                eq(password))
	        ).thenReturn(expected);
	
	        // Act
	        StaffEntity result = staffLoginRepository.searchStaff(staffId, password);
	
	        // Assert
	        assertNotNull(result);
	        expected.setStaffId("1");

	        assertEquals("井上浩二", result.getStaffName());
	        System.out.println(expected);
	    }

    @SuppressWarnings("unchecked")
	@Test
    void testSearchStaff_NotFound() {
        // Arrange
        String staffId = "notfound";
        String password = "wrongpass";

        when(jdbcTemplate.queryForObject(
                anyString(),
                any(RowMapper.class),
                eq(staffId),
                eq(password))
        ).thenThrow(new EmptyResultDataAccessException(1));

        // Act
        StaffEntity result = staffLoginRepository.searchStaff(staffId, password);

        // Assert
        assertNull(result);
        System.out.println(result);
    }

//	}

}
