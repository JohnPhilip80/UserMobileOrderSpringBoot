package edu.cca.john.umo.mapper;

import edu.cca.john.umo.dto.OrderDto;
import edu.cca.john.umo.model.Order;

public class OrderMapper {
	public static Order mapToOrder(OrderDto orderDto) {
		return new Order(orderDto.getId(),orderDto.getAppUser(),orderDto.getMobile());
	}
	public static OrderDto mapToOrderDto(Order order) {
		return new OrderDto(order.getId(),order.getAppUser(),order.getMobile());
	}
}
