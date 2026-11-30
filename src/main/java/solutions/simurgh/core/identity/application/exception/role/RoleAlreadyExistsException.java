package solutions.simurgh.core.identity.application.exception.role;

public class RoleAlreadyExistsException extends RuntimeException {
  private final String codeOrName;

  public RoleAlreadyExistsException(String code) {
    super("Role already exists: " + code);
    this.codeOrName = code;
  }

  public String getCodeOrName() { return this.codeOrName; }
}
