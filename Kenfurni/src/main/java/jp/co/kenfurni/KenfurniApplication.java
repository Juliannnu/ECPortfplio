package jp.co.kenfurni;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KenfurniApplication {

	public static void main(String[] args) {
		SpringApplication.run(KenfurniApplication.class, args);
		
		//- Windows のコマンドプロンプトを開いて URL をブラウザで開く 
		/*		try {
					Runtime.getRuntime().exec(new String[] { "cmd", "/c", "start", "http://localhost:8080/staffLogin" });
				} catch (Exception e) {
					e.printStackTrace();
				}*/
	}

}
