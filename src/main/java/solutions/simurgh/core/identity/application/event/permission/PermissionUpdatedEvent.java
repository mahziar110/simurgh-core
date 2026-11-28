package solutions.simurgh.core.identity.application.event.permission;

import java.util.UUID;

public record PermissionUpdatedEvent (UUID id, String code) {}
