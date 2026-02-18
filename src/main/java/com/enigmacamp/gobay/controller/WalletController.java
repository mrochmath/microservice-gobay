package com.enigmacamp.gobay.controller;


import com.enigmacamp.gobay.dto.request.WalletDebitRequest;
import com.enigmacamp.gobay.dto.response.WalletDebitResponse;
import com.enigmacamp.gobay.entity.Wallet;
import com.enigmacamp.gobay.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wallets")
public class WalletController {
	
	WalletService walletService;
	
	@Autowired
	public WalletController(WalletService walletService) {
		this.walletService = walletService;
	}
	
	@GetMapping()
	public List<Wallet> findAllWallet(@RequestHeader("Authorization") String header){
		return walletService.findAllWallet(header);
	}
	
	@PostMapping()
	public Wallet createWallet(@RequestBody Wallet wallet){
		return walletService.createWallet(wallet);
	}
	
	@PostMapping("/debit")
	public WalletDebitResponse debit(@RequestBody WalletDebitRequest walletDebitRequest){
		return walletService.debit(walletDebitRequest);
	}
	
	
}
