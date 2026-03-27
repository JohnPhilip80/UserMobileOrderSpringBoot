package edu.cca.john.umo.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.cca.john.umo.dto.OrderDto;
import edu.cca.john.umo.exception.OrderNotFoundException;
import edu.cca.john.umo.mapper.OrderMapper;
import edu.cca.john.umo.repository.OrderRepository;
import edu.cca.john.umo.servicecontract.OrderService;
@Service
public class OrderServiceImpl implements OrderService{
	@Autowired private OrderRepository repo;
	
	@Override
	public OrderDto createOrder(OrderDto orderDto) {
		return OrderMapper.mapToOrderDto(
				repo.save(
						OrderMapper.mapToOrder(
								orderDto)));
	}

	@Override
	public List<OrderDto> readAllOrders() {
		return repo.findAll()
				.stream()
				.map(OrderMapper::mapToOrderDto)
				.collect(Collectors.toList());
	}

	@Override
	public List<OrderDto> readOrdersByAppUser(Long appUserId) {
		return repo.findByAppUserId(appUserId)
				.stream()
				.map(OrderMapper::mapToOrderDto)
				.collect(Collectors.toList());
	}

	@Override
	public List<OrderDto> readOrdersByMobile(Long mobileId) {
		return repo.findByMobileId(mobileId)
				.stream()
				.map(OrderMapper::mapToOrderDto)
				.collect(Collectors.toList());
	}

	@Override
	public OrderDto readOrderById(Long id) {
		return OrderMapper.mapToOrderDto(
				repo.findById(id).orElseThrow(
						()->new OrderNotFoundException(
								"Order Not found with Id " + id + "!")));
	}

	@Override
	public OrderDto updateOrder(OrderDto orderDto) {
		repo.findById(
				orderDto.getId()).orElseThrow(
						()-> new OrderNotFoundException(
								"Order Not found with Id " + orderDto.getId() + "!"));
		return OrderMapper.mapToOrderDto(
				repo.save(
						OrderMapper.mapToOrder(
								orderDto)));
	}

	@Override
	public String deleteOrder(Long id) {
		repo.delete(
				repo.findById(id).orElseThrow(
						()-> new OrderNotFoundException(
								"Order Not found with Id " + id + "!")));
		return "Order Deleted Successfully";
	}
}
