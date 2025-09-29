package org.ecowelfare.ecowelfare.edu.service;

import java.util.List;

import org.ecowelfare.ecowelfare.edu.dto.CoursesDto;
import org.ecowelfare.ecowelfare.edu.mapper.EduMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EduService {
	
	@Autowired
	private EduMapper eduMapper;

	// 전체 edu list
	public List<CoursesDto> getEduListAll() {
		return eduMapper.getEduListAll();
	}
	
	
	public CoursesDto getEduOne(int id) {
		return eduMapper.getEduOne(id);
	}

}
