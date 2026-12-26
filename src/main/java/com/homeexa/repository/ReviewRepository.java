package com.homeexa.repository;

import com.homeexa.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByServiceId(Long serviceId);
    boolean existsByBookingId(Long bookingId);
}
