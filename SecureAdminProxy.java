public class SecureAdminProxy implements IAdmin {
    private final Admin realAdmin = new Admin();
    private int loginAttempts = 0;

    @Override
    public boolean login(String username, String password) {
        loginAttempts++;
        System.out.println("Login attempt #" + loginAttempts);

        if (loginAttempts > 3) {
            System.out.println("Too many login attempts! Access denied.");
            return false;
        }

        boolean success = realAdmin.login(username, password);
        if (success) {
            loginAttempts = 0;
        }
        return success;
    }
}