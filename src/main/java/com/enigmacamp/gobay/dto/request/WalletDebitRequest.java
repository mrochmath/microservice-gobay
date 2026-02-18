package com.enigmacamp.gobay.dto.request;

import java.math.BigDecimal;

public record WalletDebitRequest (String email, BigDecimal ammount){
}
