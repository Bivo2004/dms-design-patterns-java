package dms;

/**
 * Abstract base class to avoid repeating common fields (name, content, type)
 * across PDF, Word, and Excel documents.
 */
abstract class BaseDocument implements Document {
    protected String name;
    protected String content;
    protected String type;

    public BaseDocument(String name, String content, String type) {
        this.name = name;
        this.content = content;
        this.type = type;
    }

    @Override public String getName() { return name; }
    @Override public void setName(String name) { this.name = name; }
    @Override public String getType() { return type; }
    @Override public String getContent() { return content; }
    @Override public void setContent(String content) { this.content = content; }

    @Override
    public String getDisplayInfo() {
        return "[" + type + "] " + name;
    }
}

// Concrete Document 1: PDF
class PdfDocument extends BaseDocument {
    public PdfDocument(String name, String content) {
        super(name, content, "PDF");
    }

    @Override
    public Document cloneDocument() {
        return new PdfDocument(this.name + " (Copy)", this.content);
    }
}

// Concrete Document 2: Word
class WordDocument extends BaseDocument {
    public WordDocument(String name, String content) {
        super(name, content, "Word");
    }

    @Override
    public Document cloneDocument() {
        return new WordDocument(this.name + " (Copy)", this.content);
    }
}

// Concrete Document 3: Excel
class ExcelDocument extends BaseDocument {
    public ExcelDocument(String name, String content) {
        super(name, content, "Excel");
    }

    @Override
    public Document cloneDocument() {
        return new ExcelDocument(this.name + " (Copy)", this.content);
    }
}

/**
 * FACTORY PATTERN: Creates the right Document object based on the requested file type.
 * The GUI does not need to use "new PdfDocument()" directly.
 */
public class DocumentFactory {
    public static Document createDocument(String type, String name, String content) {
        if (type == null) return null;
        switch (type.toUpperCase()) {
            case "PDF":   return new PdfDocument(name, content);
            case "WORD":  return new WordDocument(name, content);
            case "EXCEL": return new ExcelDocument(name, content);
            default: throw new IllegalArgumentException("Unknown document type: " + type);
        }
    }
}