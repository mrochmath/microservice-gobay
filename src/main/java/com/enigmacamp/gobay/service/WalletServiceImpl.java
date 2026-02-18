package com.enigmacamp.gobay.service;

import com.enigmacamp.gobay.dto.request.WalletDebitRequest;
import com.enigmacamp.gobay.dto.response.WalletDebitResponse;
import com.enigmacamp.gobay.entity.Wallet;
import com.enigmacamp.gobay.repository.WalletRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class WalletServiceImpl implements WalletService{
	
	AuthServiceClien authServiceClien;
	WalletRepository walletRepository;
	
	public WalletServiceImpl(WalletRepository walletRepository, AuthServiceClien authServiceClien) {
		this.walletRepository = walletRepository;
		this.authServiceClien = authServiceClien;
	}
	
	@Override
	public Wallet createWallet(Wallet wallet) {
		return walletRepository.save(wallet);
	}
	
	@Override
	public List<Wallet> findAllWallet(String header) {
		if(header ==  null || !header.startsWith("Bearer ") ) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Token tidak valid");
		}
		String token = header.substring(7);
		Boolean isValid = authServiceClien.validateToken(token);
		
		if(!isValid) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Token tidak valid");
		}
		return walletRepository.findAll();
	}
	
	@Override
	public WalletDebitResponse debit(WalletDebitRequest walletDebitRequest) {
		Wallet wallet = walletRepository.findWalletByEmail(walletDebitRequest.email())
		.orElseThrow(() ->
				new ResponseStatusException(
						HttpStatus.NOT_FOUND,
						"Wallet tidak ditemukan"
				));

if(wallet.getBalance().compareTo(walletDebitRequest.ammount())<0){
	throw new ResponseStatusException(
			HttpStatus.BAD_REQUEST,"Saldo tidak cukup");
}
wallet.setBalance(
		wallet.getBalance().subtract(walletDebitRequest.ammount())
);

walletRepository.save(wallet);

WalletDebitResponse response = new WalletDebitResponse();
response.setStatus("SUCCES");
response.setTransactionId(UUID.randomUUID().toString());
response.setMessage("Debit Berhasil");

return response;

	}
	
	
	
	
}
