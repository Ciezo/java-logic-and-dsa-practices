package concepts.functional_interface;

import java.util.Objects;

public record User(String firstName, String lastName, String email) {
    public User {
        Objects.requireNonNull(firstName);
        Objects.requireNonNull(lastName);
        Objects.requireNonNull(email);
    }
}
