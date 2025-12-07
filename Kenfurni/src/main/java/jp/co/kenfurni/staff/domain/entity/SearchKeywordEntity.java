package jp.co.kenfurni.staff.domain.entity;


import java.sql.Timestamp;

import lombok.Data;

@Data
public class SearchKeywordEntity {
	
	/** <<会員ID>> */
	private int memberId;
	
	/** <<検索年月日>> */
	private Timestamp searchDay;
	
	/** <<フリーキーワード>> */
	private String keyword;
	
}
