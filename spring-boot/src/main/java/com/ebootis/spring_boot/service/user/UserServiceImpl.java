package com.ebootis.spring_boot.service.user;

import com.ebootis.spring_boot.dto.UserDTO;
import com.ebootis.spring_boot.mapper.Mapper;
import com.ebootis.spring_boot.mapper.UserMapper;
import com.ebootis.spring_boot.model.User;
import com.ebootis.spring_boot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository m_userRepository;
    private final Mapper<User,UserDTO> mapper = new UserMapper();
    @Override
    public UserDTO createUser(UserDTO p_userDTO) {
        User entity= mapper.toEntity(p_userDTO);
        User saved = m_userRepository.save(entity);
        return mapper.toDTO(saved);
    }

    @Override
    public List<UserDTO> getAllUser() {
        return m_userRepository.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }
}
