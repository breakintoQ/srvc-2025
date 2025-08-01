package cn.hit.bizadminordernew.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OrderEntryResponse {
	private Long orderEntryId;
	private String dishTitle;
	private int quantity;
	private BigDecimal price;
}
