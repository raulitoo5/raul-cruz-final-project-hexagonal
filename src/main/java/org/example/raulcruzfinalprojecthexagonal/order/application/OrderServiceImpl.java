package org.example.raulcruzfinalprojecthexagonal.order.application;

import lombok.extern.slf4j.Slf4j;
import org.example.raulcruzfinalprojecthexagonal.exception.exceptions.EntityNotFound;
import org.example.raulcruzfinalprojecthexagonal.order.domain.Order;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input.CreateOrderDto;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input.UpdateOrderDto;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.output.OrderOutputDto;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.repository.OrderRepositoryJpa;
import org.example.raulcruzfinalprojecthexagonal.utils.Messages;
import org.example.raulcruzfinalprojecthexagonal.utils.mapper.GlobalMapper;
import org.example.raulcruzfinalprojecthexagonal.utils.validator.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepositoryJpa orderRepository;
    @Autowired
    private GlobalMapper globalMapper;

    @Override
    public CreateOrderDto save(CreateOrderDto createOrderDto) {
        Order order = globalMapper.createOrderDtoToOrder(createOrderDto);

        orderRepository.save(order);

        log.info("Order saved: {}", order);

        return globalMapper.orderToCreateOrderDto(order);
    }

    @Override
    @Transactional
    public OrderOutputDto modifyOrder(UpdateOrderDto updateOrderDto, Long id) throws IllegalArgumentException, EntityNotFound {
        Validator.validateInt(id, Messages.INVALID_ID);

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.ORDER_NOT_FOUND));

        globalMapper.updateOrder(order, updateOrderDto);
        log.info("Order updated: {}", order);

        return globalMapper.orderToOrderOutputDto(order);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderOutputDto findById(Long id) throws EntityNotFound, IllegalArgumentException{
        Validator.validateInt(id, Messages.INVALID_ID);

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.ORDER_NOT_FOUND));

        return globalMapper.orderToOrderOutputDto(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderOutputDto> findAll() {
        List<Order> orders = orderRepository.findAll();

        if(orders.isEmpty()){
            log.info("No orders found");
            return List.of();
        }

        return orders.stream()
                .map(order -> globalMapper.orderToOrderOutputDto(order) )
                .toList();
    }
}


