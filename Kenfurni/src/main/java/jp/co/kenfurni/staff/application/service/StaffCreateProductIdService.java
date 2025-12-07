package jp.co.kenfurni.staff.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.presentation.form.ProductForm;

@Service
public class StaffCreateProductIdService {
	
	private StaffProductListService staffProductListService;
	
	/**
	 * @param staffProductListService
	 */
	public StaffCreateProductIdService(StaffProductListService staffProductListService) {
		super();
		this.staffProductListService = staffProductListService;
	}



	public String createProductId(String categoryId, String subcategoryId) throws Exception{
		//商品ID生成用変数
		StringBuilder sbi = new StringBuilder();

		// カテゴリーID（2桁ゼロ埋め）
		sbi.append(String.format("%02d", Integer.parseInt(categoryId)));
		System.out.println(sbi);
		
		// サブカテゴリーID（2桁ゼロ埋め）
		sbi.append(String.format("%02d", Integer.parseInt(subcategoryId)));
		System.out.println(sbi);
		
		// ハイフン
		sbi.append("-");
		System.out.println(sbi);
		
		// 商品件数（6桁ゼロ埋め）
		ProductForm productForm = new ProductForm();
		productForm.setCategoryId(categoryId);
		productForm.setSubcategoryId(subcategoryId);
		List<ProductForm> productList = staffProductListService.getProductSearchByCategory(productForm);
		int count = productList.size() + 1;

		sbi.append(String.format("%06d", count));

		String createProductId = sbi.toString(); // 例: "0102-000003"
		System.out.println("生成された商品ID: " + createProductId);
		return createProductId;
		

		
		/*
		String sbsbi.append(categoryid);
		
		//カテゴリーID加工
		
		if(categoryId.length() == 1) {
			sbi.append("0");
			sbi.append(categoryId);		
		} else if(categoryId.length() == 2){
			sbi.append(categoryId);
		} else {
			System.out.println("カテゴリーIDの加工に失敗");
		}
		
		//サブカテゴリーID加工
		if(subcategoryId.length() == 1) {
			sbi.append("0");
			sbi.append(subcategoryId);
			sbi.append("-");
		} else if(subcategoryId.length() == 2){
			sbi.append(subcategoryId);
			sbi.append("-");
		}  else {
			System.out.println("サブカテゴリーIDの加工に失敗");
		}
		
		ProductForm productForm = new ProductForm();
		productForm.setCategoryId(categoryId);
		productForm.setSubcategoryId(subcategoryId);
		
		//カテゴリー登録済みの商品件数
		List<ProductForm> productList =  staffProductListService.getProductSearchByCategory(productForm);
		
		int count = productList.size();
		String productId;
		if (count >= 0 && count < 10) {
			productId = String.format("00000%d", count);
		} else if (count < 100) {
			productId = String.format("0000%d", count);
		} else if (count < 1000) {
			productId = String.format("000%d", count);
		} else if (count < 10000) {
			productId = String.format("00%d", count);
		} else if (count < 100000) {
			productId = String.format("0%d", count);
		} else if (count < 1000000) {
			productId = String.format("", count);
		} else {
			throw new IllegalStateException("商品数が多すぎます");
		}
			
		sbi.append(productId);
		System.out.println(sbi);
		
		String createProductId = sbi.toString();
		
		return createProductId;
		*/
	}
}
