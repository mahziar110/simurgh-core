package solutions.simurgh.core.identity.application.event.permission;

import java.util.UUID;

public record PermissionCreatedEvent (UUID id, String code) {}
