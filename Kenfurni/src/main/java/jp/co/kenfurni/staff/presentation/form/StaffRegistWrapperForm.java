package jp.co.kenfurni.staff.presentation.form;

import java.io.Serializable;

import jakarta.validation.Valid;
import lombok.Data;

@Data
public class StaffRegistWrapperForm implements Serializable {
	
	@Valid
	private StaffForm staffForm = new StaffForm();
	
	private String secondStaffPassword;
}
