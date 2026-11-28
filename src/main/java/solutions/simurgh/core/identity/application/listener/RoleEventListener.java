package solutions.simurgh.core.identity.application.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import solutions.simurgh.core.identity.application.event.role.RoleCreatedEvent;
import solutions.simurgh.core.identity.application.event.role.RoleDeletedEvent;
import solutions.simurgh.core.identity.application.event.role.RoleUpdatedEvent;


@Component
public class RoleEventListener {
  private final Logger logger =
          LoggerFactory.getLogger(RoleEventListener.class);

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleRoleCreated(RoleCreatedEvent event) {
    logger.info(
            "Role created successfully. roleId={}, roleCode={}",
            event.id(),
            event.code()
    );

  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleRoleUpdated(RoleUpdatedEvent event) {
    logger.info(
            "Role updated successfully. Role ID: {}, Code: {}",
            event.id(),
            event.code()
    );
  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleRoleDeleted(RoleDeletedEvent event) {
    logger.info(
            "Role deleted successfully. Role ID: {}, Code: {}",
            event.id(),
            event.code()
    );
  }
}
