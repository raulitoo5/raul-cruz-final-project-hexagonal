package org.example.raulcruzfinalprojecthexagonal.order.application;

import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input.CreateOrderDto;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input.UpdateOrderDto;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.output.OrderOutputDto;

import java.util.List;

public interface OrderService {
    CreateOrderDto save(CreateOrderDto createOrderDto);
    OrderOutputDto modifyOrder(UpdateOrderDto updateOrderDto, Long id);
    OrderOutputDto findById(Long id);
    List<OrderOutputDto> findAll();
}


