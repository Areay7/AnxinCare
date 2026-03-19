package com.anxinban.companion.infrastructure.repository;

import com.anxinban.companion.domain.user.model.EmergencyContact;
import com.anxinban.companion.domain.user.model.UserProfile;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class UserRepository {

    public UserProfile findProfileById(Long userId) {
        return new UserProfile(
                userId,
                "USR202603190001",
                "李秀兰",
                "兰姨",
                "女",
                LocalDate.of(1952, 5, 16),
                "13800001111",
                "上海市浦东新区安心路18号",
                "高血压，需按时服药",
                "NORMAL",
                "ACTIVE"
        );
    }

    public List<EmergencyContact> findContactsByUserId(Long userId) {
        return new ArrayList<EmergencyContact>(Arrays.asList(
                new EmergencyContact(1L, userId, "王建国", "儿子", "13900001111", 1, true),
                new EmergencyContact(2L, userId, "周敏", "社区网格员", "13700002222", 2, false)
        ));
    }
}
