package com.example.service;

import com.example.dto.UserDto;
import com.example.exception.UserException;
import com.example.modal.User;
import java.util.List;

public interface UserService {

    UserDto createUser(UserDto userDto);

    List<UserDto> getAllUser();

    UserDto getUserById(Long id) throws UserException;

    UserDto updateUser(Long id, UserDto userDto) throws UserException;

    void deleteUser(Long id) throws UserException;

}
