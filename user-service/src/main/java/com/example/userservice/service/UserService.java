package com.example.userservice.service;

import com.example.userservice.dto.UserDto;
import com.example.userservice.mapper.UserMapper;
import com.example.userservice.repo.UserRepository;
import com.example.userservice.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public List<UserDto> getUsers(){
        return userMapper.toDtoList(userRepository.findAll());
    }

    public UserDto getUser(Long id){
        return userRepository.findById(id).map(userMapper::toDto).orElse(null);
    }

    public UserDto addUser(UserDto dto){
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setLogin(dto.getLogin());
        user.setFullName(dto.getFullName());
        return userMapper.toDto(userRepository.save(user));
    }

    public UserDto updateUser(UserDto dto){
        return userMapper.toDto(userRepository.save(userMapper.toEntity(dto)));
    }

    public void deleteUser(Long id){
        userRepository.findById(id).ifPresent(userRepository::delete);
    }
}
