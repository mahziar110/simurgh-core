package solutions.simurgh.core.identity.application.event.user;

import java.util.UUID;

public record UserDeletedEvent (UUID userId) {}
