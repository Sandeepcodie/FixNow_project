package com.fixnow.FixNow.Identity.repository;

import com.fixnow.FixNow.Identity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository  extends JpaRepository<User,Long> {
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);

}
