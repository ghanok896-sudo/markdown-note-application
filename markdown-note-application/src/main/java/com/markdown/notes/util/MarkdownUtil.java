package com.markdown.notes.util;

import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;
import org.springframework.stereotype.Component;

@Component
public class MarkdownUtil {

    private final Parser parser;
    private final HtmlRenderer renderer;

    public MarkdownUtil() {
        this.parser = Parser.builder().build();
        this.renderer = HtmlRenderer.builder().build();
    }

    public String convertToHtml(String markdownContent) {

        if (markdownContent == null || markdownContent.isBlank()) {
            return "";
        }

        Node document = parser.parse(markdownContent);

        return renderer.render(document);
    }

}