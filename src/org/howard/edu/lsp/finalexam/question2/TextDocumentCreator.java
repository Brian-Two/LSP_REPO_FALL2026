package org.howard.edu.lsp.finalexam.question2;

/** Factory for Text documents. */
final class TextDocumentCreator implements DocumentCreator {
    /** Creates a fresh Text document. */
    @Override
    public Document createDocument() {
        return new TextDocument();
    }
}
