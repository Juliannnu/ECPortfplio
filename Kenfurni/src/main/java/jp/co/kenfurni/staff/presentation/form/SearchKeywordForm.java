package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import lombok.Data;

@Data
public class SearchKeywordForm implements Serializable {
	
	/** <<会員ID>> */
	private String memberId;
	
	/** <<検索年月日>> */
	private String searchDay;
	
	/** <<フリーキーワード>> */
	private String keyword;
	
}
