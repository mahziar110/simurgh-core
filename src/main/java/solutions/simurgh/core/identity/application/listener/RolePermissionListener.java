package solutions.simurgh.core.identity.application.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import solutions.simurgh.core.identity.application.event.rolepermission.PermissionAssignedToRoleEvent;
import solutions.simurgh.core.identity.application.event.rolepermission.PermissionRemovedFromRoleEvent;

@Component
public class RolePermissionListener {
  private final Logger logger =
          LoggerFactory.getLogger(RolePermissionListener.class);

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handlePermissionAssignedToRole(PermissionAssignedToRoleEvent event) {
    logger.info(
            "Permission '{}' assigned to role '{}'.",
            event.permissionCode(),
            event.roleCode()
    );
  }

  @TransactionalEventListener(
          phase = TransactionPhase.AFTER_COMMIT
  )
  public void handlePermissionRemovedFromRole(PermissionRemovedFromRoleEvent event) {
    logger.info(
            "Permission '{}' removed from role '{}'.",
            event.permissionCode(),
            event.roleCode()
    );
  }
}
