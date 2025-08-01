package cn.hit.bizadmindishnew.dto;

import lombok.Data;

@Data
public class DishCreateRequest {
	private String title;
	private Double dailyPrice;
	private Integer inventory;
}
