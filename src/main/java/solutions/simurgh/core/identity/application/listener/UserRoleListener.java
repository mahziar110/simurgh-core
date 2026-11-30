package solutions.simurgh.core.identity.application.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import solutions.simurgh.core.identity.application.event.userrole.RoleAssignedToUserEvent;
import solutions.simurgh.core.identity.application.event.userrole.RoleRemovedFromUserEvent;

@Component
public class UserRoleListener {
  private final Logger logger =
          LoggerFactory.getLogger(UserRoleListener.class);

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleRoleRemovedFromUserEvent(RoleRemovedFromUserEvent event) {
    logger.info(
            "Role '{}' removed from user '{}'.",
            event.code(),
            event.username()
    );
  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleRoleAssignedToUserEvent(RoleAssignedToUserEvent event) {
    logger.info(
            "Role '{}' assigned to user '{}'",
            event.code(),
            event.username()
    );
  }
}
