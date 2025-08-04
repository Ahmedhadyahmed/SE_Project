public class Admin implements IAdmin {
    private final String username = "admin";
    private final String password = "admin123";

    @Override
    public boolean login(String inputUser, String inputPass) {
        return username.equals(inputUser) && password.equals(inputPass);
    }
}