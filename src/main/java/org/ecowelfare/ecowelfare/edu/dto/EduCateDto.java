package org.ecowelfare.ecowelfare.edu.dto;

import lombok.Data;

@Data
public class EduCateDto {

	private int id;
	private String name;
	private int depth;
	private int parentId;
}
