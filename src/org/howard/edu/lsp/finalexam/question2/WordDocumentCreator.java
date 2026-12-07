package org.howard.edu.lsp.finalexam.question2;

/** Factory for Word documents. */
final class WordDocumentCreator implements DocumentCreator {
    /** Creates a fresh Word document. */
    @Override
    public Document createDocument() {
        return new WordDocument();
    }
}
