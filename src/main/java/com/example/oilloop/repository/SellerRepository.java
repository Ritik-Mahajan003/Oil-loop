package com.example.oilloop.repository;

import com.example.oilloop.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SellerRepository extends JpaRepository<Seller, Long> {

    Optional<Seller> findByLoginNameAndPassword(String loginName, String password);

    boolean existsByLoginName(String loginName);
}