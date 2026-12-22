package dms;

import java.util.ArrayList;
import java.util.List;

/**
 * SINGLETON PATTERN: Ensures only ONE central repository exists in memory
 * to store, update, and retrieve all documents across the entire application.
 */
public class DocumentRepository {
    // The single static instance
    private static DocumentRepository instance;
    private final List<Document> documents;

    // Private constructor prevents other classes from using "new DocumentRepository()"
    private DocumentRepository() {
        documents = new ArrayList<>();
    }

    // Global access point to the single instance
    public static DocumentRepository getInstance() {
        if (instance == null) {
            instance = new DocumentRepository();
        }
        return instance;
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void replaceDocument(int index, Document newDoc) {
        if (index >= 0 && index < documents.size()) {
            documents.set(index, newDoc);
        }
    }

    public void removeDocument(int index) {
        if (index >= 0 && index < documents.size()) {
            documents.remove(index);
        }
    }

    public Document getDocument(int index) {
        if (index >= 0 && index < documents.size()) {
            return documents.get(index);
        }
        return null;
    }

    public List<Document> getAllDocuments() {
        return documents;
    }
}