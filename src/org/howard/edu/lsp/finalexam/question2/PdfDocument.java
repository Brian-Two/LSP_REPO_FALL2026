package org.howard.edu.lsp.finalexam.question2;

/** Represents a PDF document. */
final class PdfDocument implements Document {
    /** Returns the generation message for this format. */
    @Override
    public String generate() {
        return "Generating PDF document";
    }
}
