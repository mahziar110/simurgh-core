package solutions.simurgh.core.identity.application.event.permission;

import java.util.UUID;

public record PermissionDeletedEvent(UUID id, String code) {}
