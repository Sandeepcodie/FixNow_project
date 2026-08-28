package com.fixnow.FixNow.Identity.repository;

import com.fixnow.FixNow.Identity.entity.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerProfileRepository
        extends JpaRepository<CustomerProfile, Long> {
}
