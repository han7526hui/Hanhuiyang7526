import java.util.LinkedList;
import java.util.Optional;

public class UserService {
    private LinkedList<String> registeredUsers = new LinkedList<>();

    // 1. Add users
    public void addUser(String email) {
        if (!registeredUsers.contains(email)) {
            registeredUsers.add(email);
            System.out.println("User added successfully.");
        } else {
            System.out.println("User already exists.");
        }
    }

    // 2. Remove users
    public void removeUser(String email) {
        if (registeredUsers.contains(email)) {
            registeredUsers.remove(email);
            System.out.println("User removed successfully.");
        } else {
            System.out.println("User not found.");
        }
    }

    // 3. Update users（你原来的逻辑就是注册，所以这里直接添加）
    public void updateUser(String email) {
        addUser(email);
    }

    // 4. Retrieve users
    public Optional<String> getUser(String email) {
        if (registeredUsers.contains(email)) {
            return Optional.of(email);
        }
        return Optional.empty();
    }
}
  