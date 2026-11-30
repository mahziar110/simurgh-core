package solutions.simurgh.core.identity.application.exception.userrole;

import java.util.UUID;

public class UserRoleAlreadyAssignedException extends RuntimeException {
  private final UUID roleId;
  private final UUID userId;

  public UserRoleAlreadyAssignedException(UUID userId, UUID roleId) {
    super(
            "Role '" + roleId + "' is already assigned to user '" + userId + "'."
    );

    this.roleId = roleId;
    this.userId = userId;
  }

  public UUID getRoleId() { return roleId; }
  public UUID getUserId() { return userId; }
}