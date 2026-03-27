package edu.cca.john.umo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.cca.john.umo.model.Order;

public interface OrderRepository extends JpaRepository<Order,Long> {
	List<Order> findByAppUserId(Long id);
	List<Order> findByMobileId(Long id);
}
