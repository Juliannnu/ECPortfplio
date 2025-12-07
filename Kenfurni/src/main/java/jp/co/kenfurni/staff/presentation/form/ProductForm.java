package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jp.co.kenfurni.common.util.MessageList;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup1;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup2;
import jp.co.kenfurni.staff.common.validator.groups.ValidGroup3;
import lombok.Data;

@Data
public class ProductForm implements Serializable {
	
	/** <<商品ID>> */
	private String productId;
	
	/** <<商品名>> */
	@NotEmpty(message = "商品名は必須入力です。", groups = ValidGroup1.class)
	private String productName;
 
	/** <<大分類ID>> */
	@NotEmpty(message = "カテゴリー(大分類)を選択してください。", groups = ValidGroup1.class)
	private String categoryId;
	
	/** <<中分類ID>> */
	@NotEmpty(message = "カテゴリー(中分類)を選択してください。", groups = ValidGroup2.class)
	private String subcategoryId;
	
	/** <<価格>> */
	@NotEmpty(message = "価格は必須入力です。", groups = ValidGroup1.class)
	@Pattern(regexp = "^-?[0-9]+$", message = "価格には数値を入力してください。", groups = ValidGroup2.class)
	@Pattern(regexp = "^(?!-).*", message = "価格にマイナスの数値を入力することはできません。", groups = ValidGroup3.class)
	private String productPrice;

 
	/** <<割引価格>> */
	@Pattern(regexp = "^$|^-?[0-9]+$", message = "価格には数値を入力してください。", groups = ValidGroup2.class)
	@Pattern(regexp = "^(?!-).*", message = "価格にマイナスの数値を入力することはできません。", groups = ValidGroup3.class)
	private String productDiscountPrice;
 
	/** <<画像ファイル名>> */
	private String productImage;
 
	/** <<サイズ>> */
	private String productSize;
 
	/** <<色>> */
	private String productColor;
 
	/** <<素材>> */
	private String productMaterial;
 
	/** <<重量>> */
	private String productWeight;
 
	/** <<梱包サイズ>> */
	private String productPackingsize;
 
	/** <<製造国>> */
	private String productManufacture;
	
	/** <<販売開始年月日>> */
	@NotEmpty(message = "発売開始年月日は必須入力です。", groups = ValidGroup1.class)
	@Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = MessageList.MSG_ERR_526,groups=ValidGroup2.class) // yyyy-MM-dd形式
	private String productSaleStartday;
 
	/** <<販売停止年月日>> */
	private String productSaleStopday;
 
	/** <<コメント>> */
	private String comment;
 
	/** <<有効/無効フラグ>> */
	private String validFlag;

}
