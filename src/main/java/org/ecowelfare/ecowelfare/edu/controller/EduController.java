package org.ecowelfare.ecowelfare.edu.controller;

import java.util.List;

import org.ecowelfare.ecowelfare.edu.dto.CoursesDto;
import org.ecowelfare.ecowelfare.edu.service.EduService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/edu")
@RestController
public class EduController {
	
	@Autowired
	private EduService eduService;

	// 전체데이터
	@GetMapping("/eduListAll")
	public List<CoursesDto> getEduListAll() {
		return eduService.getEduListAll();
	}
	
	@GetMapping("/eduOne/{id}")
	public CoursesDto getEduOne(@PathVariable("id") int id) {
		return eduService.getEduOne(id);
	}
	
	
	
	
	
	
	//===============================================================
	// category
	
	
	
	
	
	
	
}
