import java.sql.*;
import java.io.*;

public class UserService {
    private Connection db;
git checkout -b feature/user-lookup

cat > UserService.java << 'EOF'
import java.sql.*;
import java.io.*;

public class UserService {
    private Connection db;

    // SQL injection vulnerability
    public String getUser(String id) {
        String query = "SELECT * FROM users WHERE id = " + id;
        User user = db.execute(query);
        return user.getName();
    }

    // Another SQL injection
    public void deleteUser(String username) {
        String sql = "DELETE FROM users WHERE name = '" + username + "'";
        db.execute(sql);
    }

    // Off-by-one + null dereference
    public String processData(String[] items) {
        String result = "";
        for (int i = 0; i <= items.length; i++) {
            result = result + items[i];
        }
        return result;
    }

    // Resource leak
    public void readFile(String path) throws Exception {
        FileInputStream fis = new FileInputStream(path);
        int data = fis.read();
    }

    // Hardcoded secret
    public static final String API_KEY = "sk-prod-abc123secret";

    // Magic number
    public static final int SECONDS = 86400;
}
