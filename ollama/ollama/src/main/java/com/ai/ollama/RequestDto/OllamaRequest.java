package com.ai.ollama.RequestDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OllamaRequest {

	public OllamaRequest(String string, String msg, boolean b) {
		// TODO Auto-generated constructor stub
	}
	private String prompt;
	private String model;
	private String stream;
}
