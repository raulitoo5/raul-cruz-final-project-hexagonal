package org.example.raulcruzfinalprojecthexagonal.user.application;

import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.example.raulcruzfinalprojecthexagonal.country.domain.Country;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.repository.CountryRepository;
import org.example.raulcruzfinalprojecthexagonal.exception.exceptions.EntityNotFound;
import org.example.raulcruzfinalprojecthexagonal.exception.exceptions.InvalidFullnameException;
import org.example.raulcruzfinalprojecthexagonal.exception.exceptions.InvalidPasswordException;
import org.example.raulcruzfinalprojecthexagonal.exception.exceptions.UserNotFoundException;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input.CreateUserDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input.UpdateUserDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.FullUserOutputDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.SimpleUserOutputDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.repository.UserRepository;
import org.example.raulcruzfinalprojecthexagonal.utils.Messages;
import org.example.raulcruzfinalprojecthexagonal.utils.mapper.GlobalMapper;
import org.example.raulcruzfinalprojecthexagonal.utils.validator.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class UserServiceImpl implements UserService{

    @Autowired
    private GlobalMapper globalMapper;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CountryRepository  countryRepository;

    @Override
    @Transactional
    public CreateUserDto save(CreateUserDto createUserDto) {

        if(createUserDto.getPassword().length() < 8){
            throw new InvalidPasswordException(Messages.INVALID_PASSWORD_ID);
        }
        User user = globalMapper.createUserDtoToUser(createUserDto);
        userRepository.save(user);
        log.info("User saved: {}", user);
        return createUserDto;
    }

    @Override
    @Transactional(readOnly = true)
    public SimpleUserOutputDto modifyUser(UpdateUserDto updateUserDto, Long id) {
        Validator.validateInt(id, Messages.INVALID_ID);

        if(updateUserDto.getFullname() == null){
            throw new InvalidFullnameException(Messages.FULLNAME_NOT_NULL);
        }

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(Messages.USER_NOT_FOUND));

        globalMapper.updateUser(user, updateUserDto);
        log.info("User updated: {}", user);

        return globalMapper.userToSimpleUserOutputDto(user);
    }

    @Override
    public FullUserOutputDto findById(Long id) throws EntityNotFound, IllegalArgumentException {
        Validator.validateInt(id, Messages.INVALID_ID);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.USER_NOT_FOUND));

        FullUserOutputDto userF = globalMapper.userToFullUserOutputDto(user);
        return globalMapper.userToFullUserOutputDto(user);
    }

    @Override
    public List<SimpleUserOutputDto> findAll(){

        List<User> users = userRepository.findAll();

        if(users.isEmpty()){
            log.info("No users found");
            return List.of();
        }

        return users.stream().map(globalMapper::userToSimpleUserOutputDto).toList();
    }

    // Improve it with relations
    @Override
    public boolean deleteById(Long id) {
        Validator.validateInt(id, Messages.INVALID_ID);

        if(!userRepository.existsById(id)){
            log.info("User not found");
            throw new UserNotFoundException(Messages.USER_NOT_FOUND);
        }

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(Messages.USER_NOT_FOUND));

        user.setCountry(null);

        userRepository.deleteById(id);
        return true;
    }

    @Operation(
            summary = "Assigns a country to a user",
            description = "This method assigns a country with this user and this user to this country"
    )

    @Override
    @Transactional
    public FullUserOutputDto assignCountry(Long userId, String countryCode) throws EntityNotFound, IllegalArgumentException {

        Country country = countryRepository.findById(countryCode)
                .orElseThrow(() -> new EntityNotFound(Messages.COUNTRY_NOT_FOUND));

        User user =  userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(Messages.USER_NOT_FOUND));

        user.setCountry(country);

        List<User> users = country.getUsers();
        users.add(user);
        country.setUsers(users);

        return globalMapper.userToFullUserOutputDto(user);
    }
}
