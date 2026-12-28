package com.ai.ollama.ChatService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ai.ollama.RequestDto.OllamaRequest;
import com.ai.ollama.Response.OllamaResponse;

@Service
public class OllamachatService {

	@Autowired
	 RestTemplate restTemplate;
	
	private final String OLLAMA_URL ="http://localhost:11434/api/generate";
	
	public String Chat(String msg) {
		
//		OllamaRequest 	request =new OllamaRequest ("llama3",msg,false);
		OllamaRequest request =
		        new OllamaRequest("llama3", msg, false);
		
		HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<OllamaRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<OllamaResponse> response =
                restTemplate.postForEntity(OLLAMA_URL, entity, OllamaResponse.class);

        return response.getBody().getResponse();

	}
}
