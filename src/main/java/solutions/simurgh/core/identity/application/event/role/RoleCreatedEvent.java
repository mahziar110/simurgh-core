package solutions.simurgh.core.identity.application.event.role;

import java.util.UUID;

public record RoleCreatedEvent (UUID id, String code) {}
