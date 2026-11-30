package solutions.simurgh.core.identity.application.exception.user;

import java.util.UUID;

public class UsernameAlreadyExistsException extends RuntimeException {
  private final String username;
  private UUID id;

  public UsernameAlreadyExistsException(String username) {
    super("Username already exists: " + username);
    this.username = username;
  }

  public UsernameAlreadyExistsException(String username, UUID id) {
    super("Username already exists: " + username);
    this.username = username;
    this.id = id;
  }

  public String getUsername() { return username; }
  public UUID getId() { return id; }
}
