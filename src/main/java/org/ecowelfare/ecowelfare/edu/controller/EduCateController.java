package org.ecowelfare.ecowelfare.edu.controller;

import java.util.List;

import org.ecowelfare.ecowelfare.edu.dto.EduCateDto;
import org.ecowelfare.ecowelfare.edu.service.EduCateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/eduCate")
@RestController
public class EduCateController {
	
	@Autowired
	private EduCateService ecService;

	@GetMapping("/getCateListAll")
	public List<EduCateDto> getCateListAll() {
		return ecService.getCateListAll();
	}
	
	@GetMapping("/depth1")
	public List<EduCateDto> getCateDepth1() {
		return ecService.getCateDepth1();
	}
	
}
