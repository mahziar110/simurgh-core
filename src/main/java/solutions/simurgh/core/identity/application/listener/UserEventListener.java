package solutions.simurgh.core.identity.application.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import solutions.simurgh.core.identity.application.event.user.UserCreatedEvent;
import solutions.simurgh.core.identity.application.event.user.UserDeletedEvent;
import solutions.simurgh.core.identity.application.event.user.UserUpdatedEvent;

@Component
public class UserEventListener {
  private final Logger logger =
          LoggerFactory.getLogger(UserEventListener.class);

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleUserCreated(UserCreatedEvent event) {
    logger.info(
            "User created successfully. userId={}",
            event.userId()
    );
  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleUserUpdated(UserUpdatedEvent event) {
    logger.info(
            "User updated successfully. userId={}",
            event.userId()
    );
  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleUserDeleted(UserDeletedEvent event) {
    logger.info(
            "User deleted successfully. userId={}",
            event.userId()
    );
  }
}