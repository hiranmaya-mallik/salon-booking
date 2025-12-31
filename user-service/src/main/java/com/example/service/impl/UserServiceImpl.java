package com.example.service.impl;

import com.example.dto.UserDto;
import com.example.exception.UserException;
import com.example.modal.User;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;


    private UserDto entityToDto(User user){
        return modelMapper.map(user, UserDto.class);
    }

    private User dtoToEntity(UserDto userDto){
        return modelMapper.map(userDto, User.class);
    }

    @Override
    public UserDto createUser(UserDto userDto) {

        User user = dtoToEntity(userDto);
        User savedUser = userRepository.save(user);
        return entityToDto(savedUser);
    }

    @Override
    public List<UserDto> getAllUser() {

        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::entityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto getUserById(Long id) throws UserException {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserException("User not found with id " + id));
        return entityToDto(user);
    }

    @Override
    public UserDto updateUser(Long id, UserDto userDto) throws UserException {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserException("User not found with id " + id));

        existingUser.setFullName(userDto.getFullName());
        existingUser.setUsername(userDto.getUsername());
        existingUser.setEmail(userDto.getEmail());
        existingUser.setPhone(userDto.getPhone());
        existingUser.setRole(userDto.getRole());

        User updateUser = userRepository.save(existingUser);

        return entityToDto(updateUser);

    }

    @Override
    public void deleteUser(Long id) throws UserException {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserException("User not found with id " + id));

        userRepository.delete(user);
    }
}
