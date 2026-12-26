package com.homeexa.repository;

import com.homeexa.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface CategoryRepository extends JpaRepository<ServiceCategory, Long> {
}
