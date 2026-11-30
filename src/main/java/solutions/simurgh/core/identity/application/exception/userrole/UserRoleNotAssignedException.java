package solutions.simurgh.core.identity.application.exception.userrole;

import java.util.UUID;

public class UserRoleNotAssignedException extends RuntimeException {
  private final UUID roleId;
  private final UUID userId;

  public UserRoleNotAssignedException(UUID userId, UUID roleId) {
    super("Role '" + roleId + "' is not assigned to user '" + userId + "'.");
    this.roleId = roleId;
    this.userId = userId;
  }

  public UUID getRoleId() { return this.roleId; }
  public UUID getUserId() { return this.userId; }
}