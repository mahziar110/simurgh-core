package solutions.simurgh.core.identity.application.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import solutions.simurgh.core.identity.application.event.user.*;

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

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleUserActivated(UserActivatedEvent event) {
    logger.info(
            "User activated successfully. userId={}",
            event.id()
    );
  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleUserLocked(UserLockedEvent event) {
    logger.info(
            "User locked successfully. userId={}",
            event.id()
    );
  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleUserUnlocked(UserUnlockedEvent event) {
    logger.info(
            "User unlocked successfully. userId={}",
            event.id()
    );
  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handleUserDisabled(UserDisabledEvent event) {
    logger.info(
            "User disabled successfully. userId={}",
            event.id()
    );
  }
}