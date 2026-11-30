package solutions.simurgh.core.identity.application.exception.user;

public class EmailAlreadyExistsException extends RuntimeException {
  private final String email;

  public EmailAlreadyExistsException(String email) {
    super("Email already exists: " + email);
    this.email = email;
  }

  public String getEmail() { return this.email; }
}
