package com.ai.ollama.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ai.ollama.ChatService.OllamachatService;

@RestController
@RequestMapping("/chat")
public class OllamaController {

	@Autowired
	OllamachatService ollamachatService;
	
	@GetMapping("/ai")
	public String chat(@RequestParam String message) {
		
		return ollamachatService.Chat(message);
		
	}
}


