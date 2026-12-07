package org.howard.edu.lsp.finalexam.question2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
/** Checks document generation and the registry shared by all generators. */
public class DocumentGeneratorTest {
    /** Verifies generating PDF produces the expected message. */
    @Test void testPDFGeneration() {
        String result = new DocumentGenerator().generate("PDF");
        assertEquals("Generating PDF document", result);
    }
    /** Verifies generating Word produces the expected message. */
    @Test void testWordGeneration() {
        String result = new DocumentGenerator().generate("WORD");
        assertEquals("Generating Word document", result);
    }
    /** Verifies generating Text produces the expected message. */
    @Test void testTextGeneration() {
        String result = new DocumentGenerator().generate("TEXT");
        assertEquals("Generating Text document", result);
    }
    /** Verifies repeated requests for the registry return the same object. */
    @Test void testSharedRegistryIdentity() {
        DocumentRegistry registry1 = DocumentRegistry.getInstance();
        DocumentRegistry registry2 = DocumentRegistry.getInstance();
        assertNotNull(registry1);
        assertSame(registry1, registry2);
    }
    /** Verifies three documents through different generators increment
     * the shared count by exactly three. Do not assume initial count zero. */
    @Test void testApplicationWideDocumentCount() {
        DocumentGenerator first = new DocumentGenerator();
        DocumentGenerator second = new DocumentGenerator();
        int initialCount = first.getDocumentCount();
        assertThrows(IllegalArgumentException.class, () -> second.generate("UNKNOWN"));
        assertEquals(initialCount, second.getDocumentCount());
        first.generate("PDF");
        second.generate("WORD");
        first.generate("TEXT");
        int finalCount = second.getDocumentCount();
        assertEquals(finalCount, first.getDocumentCount());
        assertEquals(3, finalCount - initialCount);
    }
}
