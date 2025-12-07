package jp.co.kenfurni.staff.application.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jp.co.kenfurni.staff.domain.entity.StaffEntity;
import jp.co.kenfurni.staff.domain.repository.StaffRegistRepository;
import jp.co.kenfurni.staff.presentation.form.StaffForm;

@Service
public class StaffRegistService {
	private StaffRegistRepository staffRegistRepository;
	private ModelMapper modelMapper;
	public StaffRegistService(StaffRegistRepository staffRegistRepository,ModelMapper modelMapper) {
		this.staffRegistRepository = staffRegistRepository;
		this.modelMapper = modelMapper;
	}
	
	public int staffRegist(StaffForm staffForm) {
		StaffEntity staffEntity = null;
		staffEntity = convert(staffForm);
		int resultRow = staffRegistRepository.regist(staffEntity);
		return resultRow;
	}
	
	private StaffEntity convert(StaffForm staffForm) {
		StaffEntity staffEntity = modelMapper.map(staffForm, StaffEntity.class);
		return staffEntity;
	}
}
