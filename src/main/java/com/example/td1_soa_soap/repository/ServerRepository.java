package com.example.td1_soa_soap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.td1_soa_soap.model.Server;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {
}
