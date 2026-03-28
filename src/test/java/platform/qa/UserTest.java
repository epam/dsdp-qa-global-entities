package platform.qa;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import platform.qa.entities.Key;
import platform.qa.entities.User;

class UserTest {

  @Test
  void shouldHaveDefaultValuesWhenNotSetInBuilder() {
    User user = User.builder().login("default").password(generateTestPassword()).build();

    assertEquals(0L, user.getTokenExpireTime());
    assertFalse(user.isInitiated());
  }

  @Test
  void shouldCreateUserWithLoginAndPassword() {
    String testPassword = generateTestPassword();
    User user = new User("alice", testPassword);

    assertEquals("alice", user.getLogin());
    assertEquals(testPassword, user.getPassword());
    assertNull(user.getMail());
  }

  @Test
  void shouldCreateUserWithLoginPasswordAndMail() {
    String testPassword = generateTestPassword();
    User user = new User("bob", testPassword, "mail@test.com");

    assertEquals("bob", user.getLogin());
    assertEquals(testPassword, user.getPassword());
    assertEquals("mail@test.com", user.getMail());
  }

  @Test
  void shouldCreateUserWithLoginPasswordAndKey() {
    String testPassword = generateTestPassword();
    Key key = new Key();
    User user = new User("login", testPassword, key);

    assertEquals("login", user.getLogin());
    assertEquals(testPassword, user.getPassword());
    assertSame(key, user.getKey());
  }

  @Test
  void shouldCreateUserWithDefensiveCopyOfAttributes() {
    Map<String, List<String>> attrs = new HashMap<>();
    attrs.put("roles", new ArrayList<>(List.of("admin")));

    User user = new User("user", generateTestPassword(), attrs);

    // verify deep copy created
    assertNotSame(attrs, user.getAttributes());
    assertNotSame(attrs.get("roles"), user.getAttributes().get("roles"));
    assertEquals(attrs, user.getAttributes());

    // mutate original → should not affect user
    attrs.get("roles").add("editor");
    assertFalse(user.getAttributes().get("roles").contains("editor"));
  }

  @Test
  void shouldHandleNullValuesInAttributes() {
    Map<String, List<String>> attrs = new HashMap<>();
    attrs.put("roles", null);

    User user = new User("login", generateTestPassword(), attrs);

    assertTrue(user.getAttributes().containsKey("roles"));
    assertNull(user.getAttributes().get("roles"));
  }

  @Test
  void shouldHandleNullAttributesSafely() {
    User user = new User("cf3e4a4d-a9fa-45b7-be5c-e35d20cbff4a", "login", generateTestPassword(), null);
    assertTrue(user.getAttributes().isEmpty());
  }

  @Test
  void shouldReturnCorrectToString() {
    String testPassword = generateTestPassword();
    User user = new User("cat", testPassword);
    String toString = user.toString();

    assertTrue(toString.contains("cat"));
    assertTrue(toString.contains("User{"));
  }

  @Test
  void shouldUseBuilderAndDefaults() {
    String testPassword = generateTestPassword();
    User user =
        User.builder()
            .login("fox")
            .password(testPassword)
            .isInitiated(true)
            .tokenExpireTime(12345L)
            .build();

    assertEquals("fox", user.getLogin());
    assertTrue(user.isInitiated());
    assertEquals(12345L, user.getTokenExpireTime());
  }

  @Test
  void shouldUseEqualsAndHashCodeProperly() {
    String testPassword = generateTestPassword();
    User u1 = User.builder().login("a").password(testPassword).build();
    User u2 = User.builder().login("a").password(testPassword).build();

    assertEquals(u1, u2);
    assertEquals(u1.hashCode(), u2.hashCode());
  }

  private String generateTestPassword() {
    return "test-" + System.currentTimeMillis();
  }
}
