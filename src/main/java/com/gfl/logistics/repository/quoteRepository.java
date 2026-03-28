package com.gfl.logistics.repository;


import com.gfl.logistics.model.quote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface quoteRepository extends JpaRepository<quote, Long> {
}
