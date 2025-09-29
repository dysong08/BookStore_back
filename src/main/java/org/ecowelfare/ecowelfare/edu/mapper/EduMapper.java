package org.ecowelfare.ecowelfare.edu.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.ecowelfare.ecowelfare.edu.dto.CoursesDto;

@Mapper
public interface EduMapper {

	List<CoursesDto> getEduListAll();

	CoursesDto getEduOne(int id);

}
