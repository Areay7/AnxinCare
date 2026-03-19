package com.anxinban.companion.application.service;

import com.anxinban.companion.domain.user.model.EmergencyContact;
import com.anxinban.companion.domain.user.model.UserProfile;
import com.anxinban.companion.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserApplicationService {

    private final UserRepository userRepository;

    public UserApplicationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserProfile getUserProfile(Long userId) {
        return userRepository.findProfileById(userId);
    }

    public List<EmergencyContact> getEmergencyContacts(Long userId) {
        return userRepository.findContactsByUserId(userId);
    }
}
