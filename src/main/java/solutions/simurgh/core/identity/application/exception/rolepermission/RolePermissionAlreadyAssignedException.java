package solutions.simurgh.core.identity.application.exception.rolepermission;

import java.util.UUID;

public class RolePermissionAlreadyAssignedException extends RuntimeException {
  private final UUID roleId;
  private final UUID permissionId;

  public RolePermissionAlreadyAssignedException(
          UUID roleId,
          UUID permissionId
  ) {
    super("Permission '" + permissionId + "' is already assigned to role '" + roleId + "'.");

    this.roleId = roleId;
    this.permissionId = permissionId;
  }

  public UUID getRoleId() { return roleId; }
  public UUID getPermissionId() { return permissionId; }
}