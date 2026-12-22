package dms;

/**
 * Interface defining what actions a user role is allowed to perform.
 */
interface UserRole {
    String getRoleName();
    boolean canView();
    boolean canEdit();
    boolean canDelete();
}

// Admin: Full access
class AdminRole implements UserRole {
    @Override public String getRoleName() { return "Admin"; }
    @Override public boolean canView() { return true; }
    @Override public boolean canEdit() { return true; }
    @Override public boolean canDelete() { return true; }
}

// Editor: Can view and edit, but cannot delete
class EditorRole implements UserRole {
    @Override public String getRoleName() { return "Editor"; }
    @Override public boolean canView() { return true; }
    @Override public boolean canEdit() { return true; }
    @Override public boolean canDelete() { return false; }
}

// Viewer: Read-only access
class ViewerRole implements UserRole {
    @Override public String getRoleName() { return "Viewer"; }
    @Override public boolean canView() { return true; }
    @Override public boolean canEdit() { return false; }
    @Override public boolean canDelete() { return false; }
}

/**
 * FACTORY PATTERN: Creates UserRole objects based on a role name string.
 */
public class UserRoleFactory {
    public static UserRole createRole(String roleType) {
        if (roleType == null) return new ViewerRole();
        switch (roleType.toUpperCase()) {
            case "ADMIN":  return new AdminRole();
            case "EDITOR": return new EditorRole();
            case "VIEWER": return new ViewerRole();
            default: throw new IllegalArgumentException("Unknown role: " + roleType);
        }
    }
}