package org.ecowelfare.ecowelfare.edu.service;

import java.util.List;

import org.ecowelfare.ecowelfare.edu.dto.EduCateDto;
import org.ecowelfare.ecowelfare.edu.mapper.EduCateMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EduCateService {
	
	@Autowired
	private EduCateMapper ecMapper;

	public List<EduCateDto> getCateListAll() {
		return ecMapper.getCateListAll();
	}
	
	public List<EduCateDto> getCateDepth1() {
		return ecMapper.getCateDepth1();
	}


}
