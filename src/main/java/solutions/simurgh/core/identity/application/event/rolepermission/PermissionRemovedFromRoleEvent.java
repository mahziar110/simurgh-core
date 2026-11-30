package solutions.simurgh.core.identity.application.event.rolepermission;

public record PermissionRemovedFromRoleEvent (String permissionCode, String roleCode) {}
