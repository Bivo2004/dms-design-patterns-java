package dms;

/**
 * SINGLETON PATTERN: Ensures only ONE Access Control Manager tracks
 * the currently logged-in user's role and permissions consistently.
 */
public class AccessControlManager {
    private static AccessControlManager instance;
    private UserRole currentRole;

    // Private constructor; defaults to Admin when the app starts
    private AccessControlManager() {
        this.currentRole = UserRoleFactory.createRole("Admin");
    }

    public static AccessControlManager getInstance() {
        if (instance == null) {
            instance = new AccessControlManager();
        }
        return instance;
    }

    public UserRole getCurrentRole() {
        return currentRole;
    }

    public void setCurrentRole(String roleName) {
        this.currentRole = UserRoleFactory.createRole(roleName);
    }
}