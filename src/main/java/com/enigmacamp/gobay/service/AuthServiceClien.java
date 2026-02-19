package com.enigmacamp.gobay.service;


import com.enigmacamp.gobay.dto.response.LoginResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthServiceClien {
	
	
	private final RestTemplate restTemplate;
	
	@Value("${auth.base-url}")
	private String baseUrl;
	
	public AuthServiceClien(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}
	

//	public Boolean validateToken(String token){
//		Map<String, String> request = new HashMap<>();
//		request.put("token", token);
//		try{
//			ResponseEntity<Map> response = restTemplate.postForEntity(
//					baseUrl+"/auth/login", request, Map.class
//
//			);
//            Boolean isValid = (Boolean) response.getBody().get("valid");
//			return Boolean.TRUE.equals(isValid);
//		}catch(Exception e){
//			return Boolean.FALSE;
//		}
//
//	}

	public Boolean validateToken(){
		try{
			ResponseEntity<Map> response = restTemplate.getForEntity(
					baseUrl + "/auth/validate", Map.class
			);
			Boolean isValid = (Boolean) response.getBody().get("valid");
			return Boolean.TRUE.equals(isValid);
		} catch (Exception e){
			return Boolean.FALSE;
		}
	}
	
	
}
