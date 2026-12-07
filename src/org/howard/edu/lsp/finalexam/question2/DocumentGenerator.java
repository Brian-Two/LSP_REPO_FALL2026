package org.howard.edu.lsp.finalexam.question2;

import java.util.Locale;
import java.util.Map;

/** Generates documents through format-specific creators and records successes. */
public class DocumentGenerator {
    private static final Map<String, DocumentCreator> CREATORS = Map.of(
            "PDF", new PdfDocumentCreator(),
            "WORD", new WordDocumentCreator(),
            "TEXT", new TextDocumentCreator());
    private final DocumentRegistry registry = DocumentRegistry.getInstance();

    /** Generates one document, recording it after generation succeeds.
     * @param type format name, ignoring case
     * @return the generated document's message
     * @throws IllegalArgumentException if the format is unsupported
     */
    public String generate(String type) {
        DocumentCreator creator = type == null ? null : CREATORS.get(type.toUpperCase(Locale.ROOT));
        if (creator == null) {
            throw new IllegalArgumentException("Unsupported document type");
        }
        String message = creator.createDocument().generate();
        registry.recordDocument();
        return message;
    }

    /** Returns the count shared by every generator. */
    public int getDocumentCount() {
        return registry.getDocumentCount();
    }
}
