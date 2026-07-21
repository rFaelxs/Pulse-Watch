package com.pulsewatch.repository;

import com.pulsewatch.model.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {

    List<Service> findByStAtivo(Boolean stAtivo);

    List<Service> findByNmNomeContainingIgnoreCase(String nmNome);
}
