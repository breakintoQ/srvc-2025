package cn.hit.consumer.client.model;

import lombok.Data;

@Data
public class DishUpdateRequest {
	private Long id;
	private String title;
	private Double dailyPrice;
	private Integer inventory;
}
