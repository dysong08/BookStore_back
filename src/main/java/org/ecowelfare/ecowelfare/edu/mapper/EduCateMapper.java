package org.ecowelfare.ecowelfare.edu.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.ecowelfare.ecowelfare.edu.dto.EduCateDto;

@Mapper
public interface EduCateMapper {

	List<EduCateDto> getCateListAll();
	List<EduCateDto> getCateDepth1();


}
