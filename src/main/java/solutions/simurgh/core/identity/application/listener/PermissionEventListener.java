package solutions.simurgh.core.identity.application.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import solutions.simurgh.core.identity.application.event.permission.PermissionCreatedEvent;
import solutions.simurgh.core.identity.application.event.permission.PermissionDeletedEvent;
import solutions.simurgh.core.identity.application.event.permission.PermissionUpdatedEvent;

@Component
public class PermissionEventListener {
  private final Logger logger =
          LoggerFactory.getLogger(PermissionEventListener.class);

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handlePermissionCreated(PermissionCreatedEvent event) {
    logger.info(
            "Permission created successfully. permissionId: {}, code: {}",
            event.id(),
            event.code()
    );
  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handlePermissionUpdated(PermissionUpdatedEvent event) {
    logger.info(
            "Permission updated successfully. permissionId: {}, code: {}",
            event.id(),
            event.code()
    );
  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handlePermissionDeleted(PermissionDeletedEvent event) {
    logger.info(
            "Permission deleted successfully. permissionId: {}, permissionCode: {}",
            event.id(),
            event.code()
    );
  }
}
