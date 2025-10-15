package org.example.raulcruzfinalprojecthexagonal.utils.mapper;

import org.example.raulcruzfinalprojecthexagonal.country.domain.Country;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.CreateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.UpdateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.FullCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.SimpleCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.order.domain.Order;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input.CreateOrderDto;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input.UpdateOrderDto;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.output.OrderOutputDto;
import org.example.raulcruzfinalprojecthexagonal.product.domain.Product;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.input.CreateProductDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.input.UpdateProductDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.output.FullProductOutputDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.output.SimpleProductOutputDto;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input.CreateUserDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input.UpdateUserDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.FullUserOutputDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.SimpleUserOutputDto;
import org.mapstruct.*;

@Mapper(componentModel="spring")
public interface GlobalMapper {
    // USER
    SimpleUserOutputDto userToSimpleUserOutputDto(User user);

    @Mapping(source = "country.code", target = "countryCode") // <--- ¡Añade esta línea!
    FullUserOutputDto userToFullUserOutputDto(User user);

    User createUserDtoToUser(CreateUserDto createUserDto);
    User fullUserOutputDtoToUser(FullUserOutputDto fullUserOutputDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUser(User user, @MappingTarget UpdateUserDto updateUserDto);

    // COUNTRY
    Country createCountryDtoToCountry(CreateCountryDto createCountryDto);

    SimpleCountryOutputDto countryToSimpleCountryOutputDto(Country country);

    @Mapping(target = "users", source = "users")
    FullCountryOutputDto countryToFullCountryOutputDto(Country country);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateCountry(UpdateCountryDto updateCountryDto, @MappingTarget Country country);

    // ORDER
    Order createOrderDtoToOrder(CreateOrderDto createOrderDto);

    CreateOrderDto orderToCreateOrderDto(Order order);
    OrderOutputDto orderToOrderOutputDto(Order order);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateOrder(Order order, @MappingTarget UpdateOrderDto updateOrderDto);

    // PRODUCT
    Product createProductDtoToProduct(CreateProductDto createProductDto);

    FullProductOutputDto productToFullProductOutputDto(Product product);
    SimpleProductOutputDto productToSimpleProductOutputDto(Product product);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateProduct(UpdateProductDto updateProductDto, @MappingTarget Product product);
}
