package com.sweetshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sweetshop.model.Sweet;

public interface ISweetRepository extends JpaRepository<Sweet, Long> {
}
