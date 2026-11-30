package solutions.simurgh.core.common.api.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import solutions.simurgh.core.common.api.dto.ApiError;
import solutions.simurgh.core.common.api.enums.ErrorCode;
import solutions.simurgh.core.common.logging.access.HttpAccessLogAttributes;
import solutions.simurgh.core.identity.application.exception.permission.PermissionAlreadyExistsException;
import solutions.simurgh.core.identity.application.exception.permission.PermissionNotFoundException;
import solutions.simurgh.core.identity.application.exception.permission.SystemPermissionModificationException;
import solutions.simurgh.core.identity.application.exception.role.RoleAlreadyExistsException;
import solutions.simurgh.core.identity.application.exception.role.RoleNotFoundException;
import solutions.simurgh.core.identity.application.exception.role.SystemRoleModificationException;
import solutions.simurgh.core.identity.application.exception.rolepermission.RolePermissionAlreadyAssignedException;
import solutions.simurgh.core.identity.application.exception.rolepermission.RolePermissionNotAssignedException;
import solutions.simurgh.core.identity.application.exception.user.EmailAlreadyExistsException;
import solutions.simurgh.core.identity.application.exception.user.UserNotFoundException;
import solutions.simurgh.core.identity.application.exception.user.UsernameAlreadyExistsException;
import solutions.simurgh.core.identity.application.exception.userrole.UserRoleAlreadyAssignedException;
import solutions.simurgh.core.identity.application.exception.userrole.UserRoleNotAssignedException;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
  private final Logger logger =
          LoggerFactory.getLogger(GlobalExceptionHandler.class);

  @ExceptionHandler(EmailAlreadyExistsException.class)
  public ResponseEntity<ApiError> handleEmailAlreadyExists(
          EmailAlreadyExistsException ex,
          HttpServletRequest request
  ) {
    logger.warn("User creation rejected. Duplicate email. email={}", ex.getEmail());
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.EMAIL_ALREADY_EXISTS
    );
    return buildError(
            HttpStatus.CONFLICT,
            ErrorCode.EMAIL_ALREADY_EXISTS,
            ex.getMessage()
    );
  }

  @ExceptionHandler(UsernameAlreadyExistsException.class)
  public ResponseEntity<ApiError> handleUsernameAlreadyExists(
          UsernameAlreadyExistsException ex,
          HttpServletRequest request
  ) {
    if (ex.getId() == null)
      logger.warn("User creation rejected. Duplicate username. username={}", ex.getUsername());
    else
      logger.warn(
              "User update rejected. Username already exists. username={} userId={}",
              ex.getUsername(),
              ex.getId()
      );
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.USERNAME_ALREADY_EXISTS
    );
    return buildError(
            HttpStatus.CONFLICT,
            ErrorCode.USERNAME_ALREADY_EXISTS,
            ex.getMessage()
    );
  }

  @ExceptionHandler(UserNotFoundException.class)
  public ResponseEntity<ApiError> handleUserNotFound(
          UserNotFoundException ex,
          HttpServletRequest request
  ) {
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.USER_NOT_FOUND
    );
    return buildError(
            HttpStatus.NOT_FOUND,
            ErrorCode.USER_NOT_FOUND,
            ex.getMessage()
    );
  }

  @ExceptionHandler(RoleAlreadyExistsException.class)
  public ResponseEntity<ApiError> handleRoleAlreadyExists(
          RoleAlreadyExistsException ex,
          HttpServletRequest request
  ) {
    logger.warn("Role creation rejected. Duplicate role name. role={}", ex.getCodeOrName());
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.ROLE_NOT_FOUND
    );
    return buildError(
            HttpStatus.CONFLICT,
            ErrorCode.ROLE_NOT_FOUND,
            ex.getMessage()
    );
  }

  @ExceptionHandler(RoleNotFoundException.class)
  public ResponseEntity<ApiError> handleRoleNotFound(
          RoleNotFoundException ex,
          HttpServletRequest request
  ) {
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.ROLE_NOT_FOUND
    );
    return buildError(
            HttpStatus.NOT_FOUND,
            ErrorCode.ROLE_NOT_FOUND,
            ex.getMessage()
    );
  }

  @ExceptionHandler(SystemRoleModificationException.class)
  public ResponseEntity<ApiError> handleSystemRoleModification(
          SystemRoleModificationException ex,
          HttpServletRequest request
  ) {
    logger.warn(
            "Role modification rejected. system roles cannot be modified. permission={}",
            ex.getCode()
    );
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.SYSTEM_ROLE_MODIFICATION
    );
    return buildError(
            HttpStatus.FORBIDDEN,
            ErrorCode.SYSTEM_ROLE_MODIFICATION,
            ex.getMessage()
    );
  }

  @ExceptionHandler(PermissionAlreadyExistsException.class)
  public ResponseEntity<ApiError> handlePermissionAlreadyExists(
          PermissionAlreadyExistsException ex,
          HttpServletRequest request
  ) {
    logger.warn(
            "Permission creation rejected. Permission already exists. permission={}",
            ex.getCodeOrName()
    );
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.PERMISSION_ALREADY_EXISTS
    );
    return buildError(
            HttpStatus.CONFLICT,
            ErrorCode.PERMISSION_ALREADY_EXISTS,
            ex.getMessage()
    );
  }

  @ExceptionHandler(PermissionNotFoundException.class)
  public ResponseEntity<ApiError> handlePermissionNotFound(
          PermissionNotFoundException ex,
          HttpServletRequest request
  ) {
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.PERMISSION_NOT_FOUND
    );
    return buildError(
            HttpStatus.NOT_FOUND,
            ErrorCode.PERMISSION_NOT_FOUND,
            ex.getMessage()
    );
  }

  @ExceptionHandler(SystemPermissionModificationException.class)
  public ResponseEntity<ApiError> handleSystemPermissionModification(
          SystemPermissionModificationException ex,
          HttpServletRequest request
  ) {
    logger.warn(
            "Permission modification rejected. system permissions cannot be modified. permission={}",
            ex.getCode()
    );
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.SYSTEM_PERMISSION_MODIFICATION
    );
    return buildError(
            HttpStatus.FORBIDDEN,
            ErrorCode.SYSTEM_PERMISSION_MODIFICATION,
            ex.getMessage()
    );
  }

  @ExceptionHandler(UserRoleAlreadyAssignedException.class)
  public ResponseEntity<ApiError> handleUserRoleAlreadyAssigned(
          UserRoleAlreadyAssignedException ex,
          HttpServletRequest request
  ) {
    logger.warn(
            "Role assigning to user rejected. Role already assigned to user. roleId={} userId={}",
            ex.getUserId(),
            ex.getRoleId()
    );
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.USER_ROLE_ALREADY_ASSIGNED
    );
    return buildError(
            HttpStatus.CONFLICT,
            ErrorCode.USER_ROLE_ALREADY_ASSIGNED,
            ex.getMessage()
    );
  }

  @ExceptionHandler(UserRoleNotAssignedException.class)
  public ResponseEntity<ApiError> handleUserRoleNotAssigned(
          UserRoleNotAssignedException ex,
          HttpServletRequest request
  ) {
    logger.warn(
            "Role removal rejected: user does not have the specified role. userId={}, roleId={}",
            ex.getUserId(),
            ex.getRoleId()
    );
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.USER_ROLE_NOT_ASSIGNED
    );
    return buildError(
            HttpStatus.CONFLICT,
            ErrorCode.USER_ROLE_NOT_ASSIGNED,
            ex.getMessage()
    );
  }

  @ExceptionHandler(RolePermissionAlreadyAssignedException.class)
  public ResponseEntity<ApiError> handleRolePermissionAlreadyAssigned(
          RolePermissionAlreadyAssignedException ex,
          HttpServletRequest request
  ) {
    logger.warn(
            "Role permission assignment rejected. Permission already assigned to role. roleId={} permissionId={}",
            ex.getRoleId(),
            ex.getPermissionId()
    );
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.ROLE_PERMISSION_ALREADY_ASSIGNED
    );
    return buildError(
            HttpStatus.CONFLICT,
            ErrorCode.ROLE_PERMISSION_ALREADY_ASSIGNED,
            ex.getMessage()
    );
  }

  @ExceptionHandler(RolePermissionNotAssignedException.class)
  public ResponseEntity<ApiError> handleRolePermissionNotAssigned(
          RolePermissionNotAssignedException ex,
          HttpServletRequest request
  ) {
    logger.warn(
            "Role permission removal rejected. Permission is not assigned to role. roleId={} permissionId={}",
            ex.getRoleId(),
            ex.getPermissionId()
    );
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.ROLE_PERMISSION_NOT_ASSIGNED
    );
    return buildError(
            HttpStatus.CONFLICT,
            ErrorCode.ROLE_PERMISSION_NOT_ASSIGNED,
            ex.getMessage()
    );
  }


  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiError> handleValidationException(
          MethodArgumentNotValidException ex,
          HttpServletRequest request
  ) {
    String message = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error ->
                    error.getField() + ": " + error.getDefaultMessage()
            )
            .collect(Collectors.joining(", "));
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.VALIDATION_ERROR
    );
    return buildError(
            HttpStatus.BAD_REQUEST,
            ErrorCode.VALIDATION_ERROR,
            message
    );
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiError> handleUnexpectedException(
          Exception ex,
          HttpServletRequest request
  ) {
    logger.error("Unexpected exception happen: {}", ex.getMessage());
    sendErrorCodeToPutInLog(
            request,
            ErrorCode.INTERNAL_SERVER_ERROR
    );
    return buildError(
            HttpStatus.INTERNAL_SERVER_ERROR,
            ErrorCode.INTERNAL_SERVER_ERROR,
            "An unexpected error occurred."
    );
  }

  private void sendErrorCodeToPutInLog(
          HttpServletRequest request,
          ErrorCode errorCode
  ) {
    request.setAttribute(
            HttpAccessLogAttributes.ERROR_CODE,
            errorCode.toString()
    );
  }

  private ResponseEntity<ApiError> buildError(
          HttpStatus status,
          ErrorCode code,
          String message
  ) {
    ApiError apiError = new ApiError(
            false,
            code,
            message
    );
    return ResponseEntity.status(status).body(apiError);
  }
}
