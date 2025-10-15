package org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.raulcruzfinalprojecthexagonal.order.application.OrderServiceImpl;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input.CreateOrderDto;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input.UpdateOrderDto;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.output.OrderOutputDto;
import org.example.raulcruzfinalprojecthexagonal.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.BASE_ORDER_URL)
public class OrderController {
    @Autowired
    private OrderServiceImpl orderService;

    @PostMapping
    public ResponseEntity<CreateOrderDto> save (@RequestBody CreateOrderDto createOrderDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.save(createOrderDto));
    }

    @GetMapping(Constans.GET_ORDER_BY_ID)
    public ResponseEntity<OrderOutputDto> findById (@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<OrderOutputDto>> findAllProducts(){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.findAll());
    }

    @PatchMapping(Constans.UPDATE_ORDER_URL)
    public ResponseEntity<OrderOutputDto> modifyOrder(@Valid @RequestBody UpdateOrderDto updateOrderDto, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.modifyOrder(updateOrderDto, id));
    }
}

