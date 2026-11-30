package solutions.simurgh.core.identity.application.event.rolepermission;

public record PermissionAssignedToRoleEvent(String permissionCode, String roleCode) {}