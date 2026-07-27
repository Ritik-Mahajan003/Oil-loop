package com.example.oilloop.controller;

import com.example.oilloop.model.Seller;
import com.example.oilloop.repository.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private SellerRepository sellerRepo;

    // ===== LOGIN =====
    @PostMapping("/login")
    public Object login(@RequestBody Seller request) {

        Optional<Seller> user = sellerRepo
                .findByLoginNameAndPassword(
                        request.getLoginName(),
                        request.getPassword()
                );

        if (user.isPresent()) {
            return user.get();
        } else {
            return "INVALID";
        }
    }

    // ===== REGISTER =====
    @PostMapping("/register")
    public Object register(@RequestBody Seller seller) {

        if (sellerRepo.existsByLoginName(seller.getLoginName())) {
            return "USERNAME_EXISTS";
        }

        seller.setStatus("approved");
        return sellerRepo.save(seller);
    }
}