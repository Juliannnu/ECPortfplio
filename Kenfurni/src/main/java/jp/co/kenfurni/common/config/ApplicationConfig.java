/**----------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<ApplicationConfig>>
 * 概要　　　　　　：`ModelMapper`をDI管理し、システム内で再利用可能にする。
 *                   `ModelMapper`はDTOとエンティティ間のマッピングを簡素化するライブラリ。
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者　瀬浪ゆりあ
 * 変更内容　　　　：初版作成
 ------------------------------------------------------------------------------*/

package jp.co.kenfurni.common.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {
	
	/**
	 * ModelMapperのBeanを定義するメソッド。<br>
	 * 
	 * ModelMapperはDTO ⇔ エンティティ間のマッピングを簡単に行うためのライブラリ。<br>
	 * このメソッドでSpringコンテナにModelMapperを登録し、DIにより再利用可能にする。
	 *
	 * @return ModelMapperインスタンス
	 */
	@Bean
	protected ModelMapper modelMapper() {
		ModelMapper modelMapper = new ModelMapper();
		return modelMapper;
	}
	


}
