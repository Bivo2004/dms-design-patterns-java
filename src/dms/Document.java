package dms;

/**
 * Common interface for all document types (PDF, Word, Excel) and decorators.
 * Also defines the Prototype pattern via the cloneDocument() method.
 */
public interface Document {
    String getName();
    void setName(String name);
    String getType();
    String getContent();
    void setContent(String content);
    String getDisplayInfo();

    // PROTOTYPE PATTERN: Allows duplicating an existing document without knowing its concrete class
    Document cloneDocument();
}