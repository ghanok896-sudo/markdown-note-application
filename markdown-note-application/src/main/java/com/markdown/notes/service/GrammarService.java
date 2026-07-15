package com.markdown.notes.service;

import com.markdown.notes.dto.GrammarResponse;
import org.languagetool.JLanguageTool;
import org.languagetool.language.AmericanEnglish;
import org.languagetool.rules.RuleMatch;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class GrammarService {

    public GrammarResponse checkGrammar(String content) throws IOException {

        JLanguageTool languageTool = new JLanguageTool(new AmericanEnglish());

        List<RuleMatch> matches = languageTool.check(content);

        List<String> suggestions = new ArrayList<>();

        for (RuleMatch match : matches) {

            String suggestion = match.getSuggestedReplacements().isEmpty()
                    ? "No suggestion"
                    : match.getSuggestedReplacements().get(0);

            suggestions.add(
                    "Message: " + match.getMessage()
                            + ", Suggestion: " + suggestion
            );
        }

        return new GrammarResponse(
                "Grammar checking completed",
                matches.size(),
                suggestions
        );
    }
}