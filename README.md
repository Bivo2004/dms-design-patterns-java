# Document Management System (DMS) — Java Swing

A Java Swing desktop Document Management System developed in Apache NetBeans (`package dms`) for the Software Engineering lab at **The Egyptian E-Learning University (EELU)**. It supports **PDF**, **Word**, and **Excel** documents with **Admin**, **Editor**, and **Viewer** roles and five Gang of Four (GoF) design patterns.

- **Grade:** A+
- **Course:** Software Engineering (Selected Labs) — December 2026
- **Supervised By:** Dr. Mahmoud Bassiouni
- **Instructor:** Eng. Heba Mohamed

## Design Patterns Implemented

| Pattern | Category | Implementation in `dms` |
| :--- | :--- | :--- |
| **Singleton** | Creational | `DocumentRepository` (in-memory document store) & `AccessControlManager` (active role state, defaults to `Admin`) |
| **Factory Method** | Creational | `DocumentFactory.createDocument(...)` & `UserRoleFactory.createRole(...)` |
| **Prototype** | Creational | `Document.cloneDocument()` across `PdfDocument`, `WordDocument`, `ExcelDocument`, and decorators (appends ` (Copy)`) |
| **Proxy** | Structural | `DocumentProxy` guards `viewContent()`, `editContent()`, and `deleteDocument()` via `AccessControlManager` |
| **Decorator** | Structural | `DocumentDecorator`, `EncryptedDecorator`, and `WatermarkedDecorator` stack labels and content markers at runtime |

## Role Permissions

| Role | `canView()` | `canEdit()` | `canDelete()` |
| :--- | :---: | :---: | :---: |
| **AdminRole** | Allowed | Allowed | Allowed |
| **EditorRole** | Allowed | Allowed | Denied |
| **ViewerRole** | Allowed | Denied | Denied |

## Project Structure

```text
src/dms/
├── AccessControlManager.java
├── Document.java
├── DocumentDecorator.java
├── DocumentFactory.java
├── DocumentProxy.java
├── DocumentRepository.java
├── MainGUI.java
└── UserRoleFactory.java
docs/
└── Document_Management_System_Documentation.pdf
