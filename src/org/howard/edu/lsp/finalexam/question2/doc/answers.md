# Question 2 · Document generation

## Part C · Patterns and justification

**Factory Method** separates the choice of concrete product from the workflow that uses it. For example, `PdfDocumentCreator.createDocument()` constructs a `PdfDocument`. The other creators implement the same factory method for Word and Text. The name lookup in `DocumentGenerator` selects a creator. From that point, the workflow depends only on `DocumentCreator` and `Document`. The product supplies the generation message.

**Singleton** gives every generator access to one count. `DocumentRegistry` has a private constructor and holds its sole instance in a private static final field. Every call to `getInstance()` returns that object. Its atomic counter also preserves individual increments when two generators finish concurrently.

The two patterns address different parts of one request. For a valid name, the generator asks the selected factory to create a document, calls its generation method, then records one success in the shared registry. An unsupported name throws before the increment. A creator or document that throws also exits before the increment. Keeping this sequence in one place gives every format the same counting behavior.

## Part D · HTML and CSV

Add `HtmlDocument` and `CsvDocument` implementing `Document.generate()` with their respective generation messages. Add `HtmlDocumentCreator` and `CsvDocumentCreator` implementing `DocumentCreator.createDocument()` to construct those products. Register both creators under HTML and CSV in `DocumentGenerator.CREATORS`. The existing creators, generation algorithm, and singleton registry already provide everything else. Test each new message and verify that one successful generation of each format increases the shared count by two.
