package solutions.simurgh.core.identity.application.event.role;

import java.util.UUID;

public record RoleDeletedEvent (UUID id, String code) {}
