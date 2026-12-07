package org.howard.edu.lsp.finalexam.question2;

/** Represents a Word document. */
final class WordDocument implements Document {
    /** Returns the generation message for this format. */
    @Override
    public String generate() {
        return "Generating Word document";
    }
}
