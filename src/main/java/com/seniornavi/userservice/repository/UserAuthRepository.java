package com.seniornavi.userservice.repository;

import com.seniornavi.userservice.entity.UserAuth;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAuthRepository extends JpaRepository<UserAuth, Long> {
}
