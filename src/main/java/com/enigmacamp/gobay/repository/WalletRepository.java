package com.enigmacamp.gobay.repository;


import com.enigmacamp.gobay.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, UUID>{
		Optional<Wallet> findWalletByEmail(String email);
	}

