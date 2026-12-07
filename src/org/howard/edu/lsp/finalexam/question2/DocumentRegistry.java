package org.howard.edu.lsp.finalexam.question2;

import java.util.concurrent.atomic.AtomicInteger;

/** Holds the application-wide count of successfully generated documents. */
public final class DocumentRegistry {
    private static final DocumentRegistry INSTANCE = new DocumentRegistry();
    private final AtomicInteger count = new AtomicInteger();

    private DocumentRegistry() {
    }

    /** Returns the application-wide registry. */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /** Records one successful generation. */
    public void recordDocument() {
        count.incrementAndGet();
    }

    /** Returns the current number of successfully generated documents. */
    public int getDocumentCount() {
        return count.get();
    }
}
