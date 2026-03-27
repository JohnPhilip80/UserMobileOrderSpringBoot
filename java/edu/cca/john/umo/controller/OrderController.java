package edu.cca.john.umo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.cca.john.umo.servicecontract.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	@Autowired private OrderService service;
}
