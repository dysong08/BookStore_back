package org.ecowelfare.ecowelfare.edu.dto;

import lombok.Data;

@Data
public class CoursesDto {
	
	private int id;				//sq
	private String title;		//����
	private String description;	//����
	private int categoryId;		//ī�װ�sq
	private int levelId;		//level sq
	private int price;			//�ǸŰ�
	private int discountPrice;	//���ΰ�
	private int duration;		//���ǽð�
	private String instructor;	//����
	private double rating;		//����
	private int students;		//�л���
	private String thumbnail;	//������ּ�
	private String regDate;		//�����
	private String state;		//����Y/N
	
}
