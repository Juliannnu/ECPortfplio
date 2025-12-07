package jp.co.kenfurni.staff.domain.repository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import jp.co.kenfurni.staff.domain.entity.MemberEntity;
import jp.co.kenfurni.staff.domain.entity.StaffEntity;

@ExtendWith(MockitoExtension.class)
class StaffMemberListRepositoryTest {
	
	@InjectMocks
    private StaffMemberListRepository staffMemberListRepository;

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private RowMapper<StaffEntity> memberRowMapper;


//	@Test
//	void testStaffMemberListRepository() {
//		fail("まだ実装されていません");
//	}

		@SuppressWarnings("unchecked")
		@Test//会員全員表示
		void testGetMemberAllList()throws Exception  {
			// Arrange
	        MemberEntity member1 = new MemberEntity();
	        member1.setMemberId(1);
	        member1.setMemberName("佐藤太郎");
	
	        MemberEntity member2 = new MemberEntity();
	        member2.setMemberId(2);
	        member2.setMemberName("鈴木花子");
	
	        List<MemberEntity> mockResult = Arrays.asList(member1, member2);
	
	        String expectedSql = "SELECT * FROM t_member WHERE valid_flag = 0";
	        when(jdbcTemplate.query(eq(expectedSql), any(RowMapper.class)))
	            .thenReturn(mockResult);
	
	        // Act
	        List<MemberEntity> result = staffMemberListRepository.getMemberAllList();
	
	        // Assert
	        assertEquals(2, result.size());
	        assertEquals(1, result.get(0).getMemberId());
	        assertEquals("鈴木花子", result.get(1).getMemberName());
	        System.out.println(result);
	
		}

//	@Test
//	void testGetValidMemberAllList() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testGetMemberByNameList() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testGetStaffMemberDetail() {
//		fail("まだ実装されていません");
//	}
//
//	@Test
//	void testStaffMemberModify() {
//		fail("まだ実装されていません");
//	}

}
