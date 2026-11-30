package solutions.simurgh.core.identity.application.exception.role;

public class SystemRoleModificationException extends RuntimeException {
  private final String code;

  public SystemRoleModificationException(String code) {
    super(code + "is a system role, System roles cannot be modified or deleted");
    this.code = code;
  }

  public String getCode() { return code; }

}
