package dms;

import javax.swing.*;
import java.awt.*;

/**
 * Main Swing GUI for the Document Management System.
 * Connects user buttons to all 5 design patterns.
 */
public class MainGUI extends JFrame {
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> docList = new JList<>(listModel);
    private final JComboBox<String> roleSelector = new JComboBox<>(new String[]{"Admin", "Editor", "Viewer"});

    public MainGUI() {
        setTitle("Document Management System (Design Patterns Project)");
        setSize(700, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- TOP BAR: Role Switcher (Tests AccessControlManager Singleton + UserRoleFactory) ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Current User Role:"));
        topPanel.add(roleSelector);
        roleSelector.addActionListener(e -> {
            String selectedRole = (String) roleSelector.getSelectedItem();
            AccessControlManager.getInstance().setCurrentRole(selectedRole);
            JOptionPane.showMessageDialog(this, "Switched role to: " + selectedRole);
        });
        add(topPanel, BorderLayout.NORTH);

        // --- CENTER: Document List (Displays DocumentRepository Singleton) ---
        docList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(docList), BorderLayout.CENTER);

        // --- RIGHT PANEL: Action Buttons ---
        JPanel buttonPanel = new JPanel(new GridLayout(7, 1, 6, 6));
        JButton btnCreate = new JButton("1. Create Document (Factory)");
        JButton btnClone = new JButton("2. Clone Selected (Prototype)");
        JButton btnEncrypt = new JButton("3. Add Encryption (Decorator)");
        JButton btnWatermark = new JButton("4. Add Watermark (Decorator)");
        JButton btnView = new JButton("5. View Content (Proxy)");
        JButton btnEdit = new JButton("6. Edit Content (Proxy)");
        JButton btnDelete = new JButton("7. Delete Document (Proxy)");

        buttonPanel.add(btnCreate);
        buttonPanel.add(btnClone);
        buttonPanel.add(btnEncrypt);
        buttonPanel.add(btnWatermark);
        buttonPanel.add(btnView);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        add(buttonPanel, BorderLayout.EAST);

        // --- BUTTON ACTIONS ---
        btnCreate.addActionListener(e -> createDocument());
        btnClone.addActionListener(e -> cloneDocument());
        btnEncrypt.addActionListener(e -> decorateDocument("ENCRYPT"));
        btnWatermark.addActionListener(e -> decorateDocument("WATERMARK"));
        btnView.addActionListener(e -> viewDocument());
        btnEdit.addActionListener(e -> editDocument());
        btnDelete.addActionListener(e -> deleteDocument());

        // Add one sample document at startup
        Document sample = DocumentFactory.createDocument("PDF", "WelcomeGuide", "Hello! Welcome to the DMS.");
        DocumentRepository.getInstance().addDocument(sample);
        refreshList();
    }

    private void refreshList() {
        listModel.clear();
        for (Document doc : DocumentRepository.getInstance().getAllDocuments()) {
            listModel.addElement(doc.getDisplayInfo());
        }
    }

    private void createDocument() {
        String[] types = {"PDF", "Word", "Excel"};
        String type = (String) JOptionPane.showInputDialog(this, "Select File Type:", "New Document",
                JOptionPane.QUESTION_MESSAGE, null, types, types[0]);
        if (type == null) return;

        String name = JOptionPane.showInputDialog(this, "Enter Document Name:");
        if (name == null || name.trim().isEmpty()) return;

        String content = JOptionPane.showInputDialog(this, "Enter Document Content:");
        if (content == null) content = "";

        // Uses DocumentFactory + DocumentRepository Singleton
        Document doc = DocumentFactory.createDocument(type, name.trim(), content);
        DocumentRepository.getInstance().addDocument(doc);
        refreshList();
    }

    private void cloneDocument() {
        int index = docList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a document to clone first.");
            return;
        }
        // Uses Prototype Pattern
        Document original = DocumentRepository.getInstance().getDocument(index);
        Document copy = original.cloneDocument();
        DocumentRepository.getInstance().addDocument(copy);
        refreshList();
    }

    private void decorateDocument(String decoratorType) {
        int index = docList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a document first.");
            return;
        }
        // Uses Decorator Pattern
        Document doc = DocumentRepository.getInstance().getDocument(index);
        Document decorated = decoratorType.equals("ENCRYPT")
                ? new DocumentDecorator.EncryptedDecorator(doc)
                : new DocumentDecorator.WatermarkedDecorator(doc);

        DocumentRepository.getInstance().replaceDocument(index, decorated);
        refreshList();
    }

    private void viewDocument() {
        int index = docList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a document to view.");
            return;
        }
        // Uses Proxy Pattern
        Document doc = DocumentRepository.getInstance().getDocument(index);
        DocumentProxy proxy = new DocumentProxy(doc);
        JOptionPane.showMessageDialog(this, proxy.viewContent(), doc.getDisplayInfo(), JOptionPane.INFORMATION_MESSAGE);
    }

    private void editDocument() {
        int index = docList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a document to edit.");
            return;
        }
        String newContent = JOptionPane.showInputDialog(this, "Enter New Content:");
        if (newContent == null) return;

        // Uses Proxy Pattern
        Document doc = DocumentRepository.getInstance().getDocument(index);
        DocumentProxy proxy = new DocumentProxy(doc);
        if (proxy.editContent(newContent)) {
            JOptionPane.showMessageDialog(this, "Document updated successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "ACCESS DENIED: Your role cannot edit documents.", "Blocked by Proxy", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteDocument() {
        int index = docList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a document to delete.");
            return;
        }
        // Uses Proxy Pattern
        Document doc = DocumentRepository.getInstance().getDocument(index);
        DocumentProxy proxy = new DocumentProxy(doc);
        if (proxy.deleteDocument(index)) {
            refreshList();
            JOptionPane.showMessageDialog(this, "Document deleted.");
        } else {
            JOptionPane.showMessageDialog(this, "ACCESS DENIED: Only Admin can delete documents.", "Blocked by Proxy", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}