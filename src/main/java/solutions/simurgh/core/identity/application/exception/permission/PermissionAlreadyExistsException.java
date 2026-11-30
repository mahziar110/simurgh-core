package solutions.simurgh.core.identity.application.exception.permission;

public class PermissionAlreadyExistsException extends RuntimeException {
  private final String codeOrName;

  public PermissionAlreadyExistsException(String codeOrName) {
    super("Permission already exists: " + codeOrName);
    this.codeOrName = codeOrName;
  }

  public String getCodeOrName() { return codeOrName; }
}
