import org.example.raulcruzfinalprojecthexagonal.country.domain.Country;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.CreateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.UpdateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.FullCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.SimpleCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input.CreateUserDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input.UpdateUserDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.FullUserOutputDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.SimpleUserOutputDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel="spring")
public interface GlobalMapper {

    // USER
    CreateUserDto userToCreateUserDto(User user);
    UpdateUserDto userToUpdateUserDto(User user);
    SimpleUserOutputDto userToSimpleUserOutputDto(User user);
    FullUserOutputDto userToFullUserOutputDto(User user);

    User createUserDtoToUser(CreateUserDto createUserDto);
    User updateUserDtoToUser(UpdateUserDto updateUserDto);
    User simpleUserOutputDtoToUser(SimpleUserOutputDto simpleUserOutputDto);
    User fullUserOutputDtoToUser(FullUserOutputDto fullUserOutputDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUser(User user, @MappingTarget UpdateUserDto updateUserDto);

    // COUNTRY
    Country createCountryDtoToCountry(CreateCountryDto createCountryDto);
    Country simpleCountryOutputDtoToCountry(SimpleCountryOutputDto simpleCountryOutputDto);
    Country fullCountryOutputDtoToCountry(FullCountryOutputDto fullCountryOutputDto);
    Country updateCountryDtoToCountry(UpdateCountryDto updateCountryDto);

    SimpleCountryOutputDto countryToSimpleCountryOutputDto(Country country);
    FullCountryOutputDto countryToFullCountryOutputDto(Country country);
    UpdateCountryDto countryToUpdateCountryDto(Country country);
    CreateCountryDto countryToCreateCountryDto(Country country);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateCountry(Country country, @MappingTarget UpdateCountryDto updateCountryDto);

    // ORDER
    Order createOrderDtoToOrder(CreateOrderDto createOrderDto);
    Order updateOrderDtoToOrder(CreateOrderDto createOrderDto);
    Order orderOutputDtoToOrder(OrderOutputDto orderOutputDto);

    CreateOrderDto orderToCreateOrderDto(Order order);
    UpdateOrderDto orderToUpdateOrderDto(Order order);
    OrderOutputDto orderToOrderOutputDto(Order order);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateOrder(Order order, @MappingTarget UpdateOrderDto updateOrderDto);

    // PRODUCT
    Product createProductDtoToProduct(CreateProductDto createProductDto);
    Product updateProductDtoToProduct(UpdateProductDto updateProductDto);
    Product fullProductOutputDtoToProduct(FullProductOutputDto fullProductOutputDto);
    Product simpleProductOutputDtoToProduct(SimpleProductOutputDto simpleProductOutputDto);

    CreateProductDto productToCreateProductDto(Product product);
    UpdateProductDto productToUpdateProductDto(Product product);
    FullProductOutputDto productToFullProductOutputDto(Product product);
    SimpleProductOutputDto productToSimpleProductOutputDto(Product product);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateProduct(UpdateProductDto updateProductDto, @MappingTarget Product product);
}
