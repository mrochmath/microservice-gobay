package com.enigmacamp.gobay.service;

import com.enigmacamp.gobay.dto.request.WalletDebitRequest;
import com.enigmacamp.gobay.dto.response.WalletDebitResponse;
import com.enigmacamp.gobay.entity.Wallet;

import java.math.BigDecimal;
import java.util.List;

public interface WalletService {
	Wallet createWallet(Wallet wallet);
	List<Wallet> findAllWallet(String header);
	WalletDebitResponse debit(WalletDebitRequest walletDebitRequest);
}
