package com.emir.criptoapi.service;

import com.emir.criptoapi.dto.request.UserRequest;
import com.emir.criptoapi.dto.response.UserResponse;
import com.emir.criptoapi.entity.User;
import com.emir.criptoapi.exception.UserAlreadyExist;
import com.emir.criptoapi.exception.UserNotFound;
import com.emir.criptoapi.mapper.UserMapper;
import com.emir.criptoapi.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
   private final UserRepository userRepository;
   private final UserMapper userMapper;



    public List<UserResponse> getUsers() {
      return userMapper.toAllResponse(userRepository.findAll()) ;
    }
    public UserResponse getUser(Integer id) {
       return userMapper.toResponse(userRepository.findById(id).orElseThrow(()->new UserNotFound("kulanici bulunamadi")));
    }

    public UserResponse addUser(@Valid UserRequest request) {
        if(userRepository.findByName(request.getName()))
        {
           throw  new UserAlreadyExist("kulanici mevcut ");
        }
      return   userMapper.toResponse(userRepository.save(userMapper.toEntity(request)));
    }

    public UserResponse updateUser(Integer id, @Valid UserRequest request) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFound("kulanici bulunamadi"));
        user.setName(request.getName());
        user.setMail(request.getEmail());
        user.setPassword(request.getPassword());
        return userMapper.toResponse(userRepository.save(user));
    }
    public void deleteUser(Integer id) {
        userRepository.findById(id).orElseThrow(()->new UserNotFound("kullanici bulunamadi"));
        userRepository.deleteById(id);
    }
}
