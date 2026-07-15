package com.markdown.notes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GrammarResponse {

    private String message;

    private int totalMistakes;

    private Object suggestions;
    

	public GrammarResponse(String message, int totalMistakes, Object suggestions) {
		super();
		this.message = message;
		this.totalMistakes = totalMistakes;
		this.suggestions = suggestions;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getTotalMistakes() {
		return totalMistakes;
	}

	public void setTotalMistakes(int totalMistakes) {
		this.totalMistakes = totalMistakes;
	}

	public Object getSuggestions() {
		return suggestions;
	}

	public void setSuggestions(Object suggestions) {
		this.suggestions = suggestions;
	}
    
    
    

}