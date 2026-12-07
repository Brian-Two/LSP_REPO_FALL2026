package org.howard.edu.lsp.finalexam.question2;

/** Factory for PDF documents. */
final class PdfDocumentCreator implements DocumentCreator {
    /** Creates a fresh PDF document. */
    @Override
    public Document createDocument() {
        return new PdfDocument();
    }
}
