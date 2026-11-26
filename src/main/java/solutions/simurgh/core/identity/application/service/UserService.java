
package solutions.simurgh.core.identity.application.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import solutions.simurgh.core.identity.application.event.user.UserCreatedEvent;
import solutions.simurgh.core.identity.application.event.user.UserDeletedEvent;
import solutions.simurgh.core.identity.application.event.user.UserUpdatedEvent;
import solutions.simurgh.core.identity.application.exception.user.EmailAlreadyExistsException;
import solutions.simurgh.core.identity.application.exception.user.UserNotFoundException;
import solutions.simurgh.core.identity.application.exception.user.UsernameAlreadyExistsException;
import solutions.simurgh.core.identity.domain.model.User;
import solutions.simurgh.core.identity.domain.repository.UserRepository;

import java.util.Locale;
import java.util.UUID;

@Service
@Transactional
public class UserService {
  private static final Logger logger =
          LoggerFactory.getLogger(UserService.class);
  private final PasswordService passwordService;
  private final UserRepository repository;
  private final ApplicationEventPublisher eventPublisher;

  @Autowired
  public UserService(
          UserRepository repository,
          PasswordService passwordService,
          ApplicationEventPublisher eventPublisher
  ) {
    this.repository = repository;
    this.passwordService = passwordService;
    this.eventPublisher = eventPublisher;
  }

  public User createUser(
          String email,
          String username,
          String firstname,
          String lastname,
          String password
  ) {
    logger.debug("Creating user. username={}", username);
    if (repository.existsByUsername(username)) {
      logger.warn("User creation rejected. Duplicate username. username={}", username);
      throw new UsernameAlreadyExistsException(username);
    }
    if (repository.existsByEmail(email)) {
      logger.warn("User creation rejected. Duplicate email. email={}", email);
      throw new EmailAlreadyExistsException(email);
    }
    String encodedPassword = passwordService.encode(password);
    User user = new User(
            username,
            email,
            firstname,
            lastname,
            encodedPassword
    );
    User savedUser = repository.save(user);
    eventPublisher.publishEvent(
            new UserCreatedEvent(savedUser.getId())
    );
    return savedUser;
  }

  @Transactional(readOnly = true)
  public User getUserByUsername(String username) {
    String normalizedUsername = normalize(username);
    return repository.findByUsername(normalizedUsername)
            .orElseThrow(() ->
                    new UserNotFoundException(username)
            );
  }

  @Transactional(readOnly = true)
  public Page<User> getAllUsers(Pageable pageable) {
    return repository.findAll(pageable);
  }

  public User updateUser(
          UUID id,
          String username,
          String email,
          String firstname,
          String lastname
  ) {
    logger.debug("Updating user. userId={}", id);
    User user = this.getUserById(id);

    if (
            username != null
            && !username.isBlank()
    ) {
      throwErrorIfExistsByUsernameAndIdNot(username, id);
      user.setUsername(username);
    }

    if (
            email != null
            && !email.isBlank()
    ) {
      throwErrorIfExistsByEmailAndIdNot(email, id);
      user.setEmail(email);
    }


    if (
            firstname != null
            && !firstname.isBlank()
    )
      user.setFirstName(firstname);
    if (
            lastname != null
            && !lastname.isBlank()
    )
      user.setLastname(lastname);
    eventPublisher.publishEvent(
            new UserUpdatedEvent(user.getId())
    );
    return user;
  }

  public void deleteUser(UUID id) {
    logger.debug("Deleting user. userId={}", id);
    User user = this.getUserById(id);
    repository.delete(user);
    eventPublisher.publishEvent(
            new UserDeletedEvent(user.getId())
    );
  }

  public User activateUser(UUID id) {
    logger.debug("Activating user. userId={}", id);
    User user = this.getUserById(id);
    user.activate();
    logger.info("User activated successfully. userId={}", id);
    return user;
  }

  public User lockUser(UUID id) {
    logger.debug("Locking user. userId={}", id);
    User user = this.getUserById(id);
    user.lock();
    logger.info("User locked successfully. userId={}", id);
    return user;
  }

  public User unlockUser(UUID id) {
    logger.debug("Unlocking user. userId={}", id);
    User user = this.getUserById(id);
    user.unlock();
    logger.info("User unlocked successfully. userId={}", id);
    return user;
  }

  public User disableUser(UUID id) {
    logger.debug("Disabling user. userId={}", id);
    User user = this.getUserById(id);
    user.disable();
    logger.info("User disabled successfully. userId={}", id);
    return user;
  }

  @Transactional(readOnly = true)
  public User getUserById(UUID id) {
    return repository.findById(id)
            .orElseThrow(() ->
                    new UserNotFoundException(id)
            );
  }

  private String normalize(String value) {
    if (value == null || value.isBlank())
      throw new IllegalArgumentException("Value cannot be empty.");
    return value.trim().toLowerCase(Locale.ROOT);
  }


  private void throwErrorIfExistsByUsernameAndIdNot(String username, UUID id) {
    String normalizedUsername = username.trim().toLowerCase(Locale.ROOT);
    if (
            repository.existsByUsernameAndIdNot(normalizedUsername, id)
    ) {
      logger.warn("User update rejected. Username already exists. userId={}", id);
      throw new UsernameAlreadyExistsException(username);
    }
  }

  private void throwErrorIfExistsByEmailAndIdNot(String email, UUID id) {
    String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
    if (
            repository.existsByEmailAndIdNot(normalizedEmail, id)
    ) {
      logger.warn("User update rejected. Email already exists. userId={}", id);
      throw new EmailAlreadyExistsException(email);
    }
  }
}
