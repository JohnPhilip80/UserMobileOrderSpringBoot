package edu.cca.john.umo.servicecontract;

import java.util.List;

import edu.cca.john.umo.dto.OrderDto;

public interface OrderService {
	OrderDto createOrder(OrderDto orderDto);
	List<OrderDto> readAllOrders();
	List<OrderDto> readOrdersByAppUser(Long appUserId);
	List<OrderDto> readOrdersByMobile(Long mobileId);
	OrderDto readOrderById(Long id);
	OrderDto updateOrder(OrderDto orderDto);
	String deleteOrder(Long id);
}
