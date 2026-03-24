package auth;

import auth.Role;
import java.util.HashMap;
import java.util.Map;

public class AuthService {
    private final Map<String, String> credentials = new HashMap<>();
    private final Map<String, Role> roles = new HashMap<>();

    public AuthService() {
        // end‐users
    	credentials.put("ag___",     "pass123"); roles.put("ag___",     Role.USER);
        credentials.put("ansh",     "pass123"); roles.put("ansh",     Role.USER);
        credentials.put("ayush",    "pass123"); roles.put("ayush",    Role.USER);
        credentials.put("miten",    "pass123"); roles.put("miten",    Role.USER);
        credentials.put("romit",    "pass123"); roles.put("romit",    Role.USER);
        credentials.put("arpit",    "pass123"); roles.put("arpit",    Role.USER);
        credentials.put("ram",      "pass123"); roles.put("ram",      Role.USER);
        credentials.put("shyam",    "pass123"); roles.put("shyam",    Role.USER);
        credentials.put("parth",    "pass123"); roles.put("parth",    Role.USER);

        // office‐bearers
        credentials.put("electrician", "dept123"); roles.put("electrician", Role.OFFICE_BEARER);
        credentials.put("it",          "dept123"); roles.put("it",          Role.OFFICE_BEARER);
        credentials.put("plumber",     "dept123"); roles.put("plumber",     Role.OFFICE_BEARER);
        credentials.put("housekeeper","dept123"); roles.put("housekeeper", Role.OFFICE_BEARER);
        credentials.put("medical",     "dept123"); roles.put("medical",     Role.OFFICE_BEARER);
        credentials.put("civil",       "dept123"); roles.put("civil",       Role.OFFICE_BEARER);

        // admin
        credentials.put("admin",    "admin123"); roles.put("admin",    Role.ADMIN);
    }

    public Role authenticate(String username, String password) {
        if (credentials.containsKey(username)
            && credentials.get(username).equals(password)) {
            return roles.get(username);
        }
        return null;
    }
}
