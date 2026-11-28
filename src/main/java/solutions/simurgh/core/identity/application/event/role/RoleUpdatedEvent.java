package solutions.simurgh.core.identity.application.event.role;

import java.util.UUID;

public record RoleUpdatedEvent (UUID id, String code) {}
