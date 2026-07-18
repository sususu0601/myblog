package com.sususu0601.myblog.service;

import com.sususu0601.myblog.dto.UserCreateRequest;
import com.sususu0601.myblog.dto.UserUpdateRequest;
import com.sususu0601.myblog.entity.User;
import java.util.List;

public interface UserService {
    List<User> listAll();
    User getById(Long id);
    User create(UserCreateRequest request);
    User update(Long id, UserUpdateRequest request);
    void deleteById(Long id);
    User getByUsername(String username);
}
