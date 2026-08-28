package com.fixnow.FixNow.service.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.fixnow.FixNow.service.entity.Service;

public interface ServiceRepository extends JpaRepository<Service, Long> {
    boolean existsByName(String name);
}
