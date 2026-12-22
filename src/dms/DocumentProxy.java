package dms;

/**
 * PROXY PATTERN: Acts as a security gatekeeper in front of a Document.
 * Before allowing View, Edit, or Delete, it checks the current user's role
 * via AccessControlManager.
 */
public class DocumentProxy {
    private final Document realDocument;

    public DocumentProxy(Document realDocument) {
        this.realDocument = realDocument;
    }

    public String viewContent() {
        UserRole role = AccessControlManager.getInstance().getCurrentRole();
        if (role.canView()) {
            return realDocument.getContent();
        }
        return "ACCESS DENIED: " + role.getRoleName() + " cannot view documents.";
    }

    public boolean editContent(String newContent) {
        UserRole role = AccessControlManager.getInstance().getCurrentRole();
        if (role.canEdit()) {
            realDocument.setContent(newContent);
            return true;
        }
        return false; // Access denied
    }

    public boolean deleteDocument(int index) {
        UserRole role = AccessControlManager.getInstance().getCurrentRole();
        if (role.canDelete()) {
            DocumentRepository.getInstance().removeDocument(index);
            return true;
        }
        return false; // Access denied
    }
}