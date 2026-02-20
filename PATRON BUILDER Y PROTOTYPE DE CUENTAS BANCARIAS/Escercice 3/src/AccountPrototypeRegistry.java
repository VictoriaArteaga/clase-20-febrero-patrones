import java.util.HashMap;
import java.util.Map;

public class AccountPrototypeRegistry {

    private static Map<String, BankAccount> prototypes = new HashMap<>();

    public static void addPrototype(String key, BankAccount prototype) {
        prototypes.put(key, prototype);
    }

    public static BankAccount getPrototype(String key) {
        BankAccount prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("Prototype not found: " + key);
        }
        return prototype.clone();
    }
}