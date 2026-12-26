package com.homeexa.repository;

import com.homeexa.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface ServiceRepository extends JpaRepository<HomeService, Long> {
    List<HomeService> findByActiveTrue();
    List<HomeService> findByActiveTrueAndCategoryId(Long categoryId);
    List<HomeService> findByProviderId(Long providerId);
}
