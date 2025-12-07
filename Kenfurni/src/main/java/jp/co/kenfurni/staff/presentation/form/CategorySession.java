package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import lombok.Data;

@Data
public class CategorySession implements Serializable {
 
	/** <<大分類ID>> */
	private String categoryId;
 
	/** <<カテゴリー名>> */
	private String categoryName;	
 
	/** <<中分類ID>> */
	private String subcategoryId;
 
	/** <<サブカテゴリー名>> */
	private String subcategoryName;
 
}
