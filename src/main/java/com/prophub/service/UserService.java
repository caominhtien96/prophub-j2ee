package com.prophub.service;

import com.prophub.dto.ProfileUpdateRequest;
import com.prophub.dto.RegisterRequest;
import com.prophub.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    User register(RegisterRequest request);
    User findById(Long id);
    User findByEmail(String email);
    User updateProfile(Long userId, ProfileUpdateRequest request);
    Page<User> findAll(Pageable pageable);
    void toggleEnabled(Long targetUserId, Long currentAdminId);
    long countAll();
}
