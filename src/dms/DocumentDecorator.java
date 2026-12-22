package dms;

/**
 * DECORATOR PATTERN: Wraps a Document object to dynamically add extra features
 * (like Encryption or Watermarking) without modifying the original document classes.
 */
public abstract class DocumentDecorator implements Document {
    protected Document wrappedDocument;

    public DocumentDecorator(Document document) {
        this.wrappedDocument = document;
    }

    @Override public String getName() { return wrappedDocument.getName(); }
    @Override public void setName(String name) { wrappedDocument.setName(name); }
    @Override public String getType() { return wrappedDocument.getType(); }
    @Override public String getContent() { return wrappedDocument.getContent(); }
    @Override public void setContent(String content) { wrappedDocument.setContent(content); }
    @Override public String getDisplayInfo() { return wrappedDocument.getDisplayInfo(); }

    // Concrete Decorator 1: Adds Encryption tag and marks content as encrypted
    public static class EncryptedDecorator extends DocumentDecorator {
        public EncryptedDecorator(Document document) {
            super(document);
        }

        @Override
        public String getDisplayInfo() {
            return wrappedDocument.getDisplayInfo() + " [Encrypted]";
        }

        @Override
        public String getContent() {
            return "[ENCRYPTED] " + wrappedDocument.getContent();
        }

        @Override
        public Document cloneDocument() {
            return new EncryptedDecorator(wrappedDocument.cloneDocument());
        }
    }

    // Concrete Decorator 2: Adds Watermark tag and appends watermark text
    public static class WatermarkedDecorator extends DocumentDecorator {
        public WatermarkedDecorator(Document document) {
            super(document);
        }

        @Override
        public String getDisplayInfo() {
            return wrappedDocument.getDisplayInfo() + " [Watermarked]";
        }

        @Override
        public String getContent() {
            return wrappedDocument.getContent() + "\n--- WATERMARK: CONFIDENTIAL ---";
        }

        @Override
        public Document cloneDocument() {
            return new WatermarkedDecorator(wrappedDocument.cloneDocument());
        }
    }
}