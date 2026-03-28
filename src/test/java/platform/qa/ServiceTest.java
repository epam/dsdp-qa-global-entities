package platform.qa;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import platform.qa.entities.Service;
import platform.qa.entities.User;

@SuppressWarnings("findsecbugs:HARD_CODE_PASSWORD")
class ServiceTest {

  @Test
  @DisplayName("Builder should create Service with all fields")
  void shouldBuildServiceUsingBuilder() {
    User user = User.builder().login("login").password("password").build();

    Service service =
        Service.builder()
            .url("https://service.url")
            .user(user)
            .login("login")
            .password("password")
            .token("token123")
            .build();

    assertThat(service.getUrl()).isEqualTo("https://service.url");
    assertThat(service.getUser()).isEqualTo(user);
    assertThat(service.getLogin()).isEqualTo("login");
    assertThat(service.getPassword()).isEqualTo("password");
    assertThat(service.getToken()).isEqualTo("token123");
  }

  @Test
  @DisplayName("All-args constructor should set all fields")
  void shouldCreateServiceUsingAllArgsConstructor() {
    User user = new User("login", "password");

    Service service = new Service("url", user, "login", "password", "token");

    assertThat(service.getUrl()).isEqualTo("url");
    assertThat(service.getUser()).isEqualTo(user);
    assertThat(service.getLogin()).isEqualTo("login");
    assertThat(service.getPassword()).isEqualTo("password");
    assertThat(service.getToken()).isEqualTo("token");
  }

  @Test
  @DisplayName("No-args constructor and setters should work correctly")
  void shouldCreateServiceUsingNoArgsConstructorAndSetters() {
    Service service = new Service();

    service.setUrl("url");
    service.setLogin("login");
    service.setPassword("password");
    service.setToken("token");

    assertThat(service.getUrl()).isEqualTo("url");
    assertThat(service.getLogin()).isEqualTo("login");
    assertThat(service.getPassword()).isEqualTo("password");
    assertThat(service.getToken()).isEqualTo("token");
  }

  @Test
  @DisplayName("Constructor with url only should set url")
  void shouldCreateServiceWithUrlOnly() {
    Service service = new Service("https://only.url");

    assertThat(service.getUrl()).isEqualTo("https://only.url");
    assertThat(service.getUser()).isNull();
    assertThat(service.getLogin()).isNull();
    assertThat(service.getPassword()).isNull();
    assertThat(service.getToken()).isNull();
  }

  @Test
  @DisplayName("Constructor with url and User should copy credentials from user")
  void shouldCreateServiceFromUser() {
    User user = User.builder().login("userLogin").password("userPassword").build();

    Service service = new Service("https://service.url", user);

    assertThat(service.getUrl()).isEqualTo("https://service.url");
    assertThat(service.getUser()).isEqualTo(user);
    assertThat(service.getLogin()).isEqualTo("userLogin");
    assertThat(service.getPassword()).isEqualTo("userPassword");
  }

  @Test
  @DisplayName("Constructor with url and token should set token")
  void shouldCreateServiceWithToken() {
    Service service = new Service("https://service.url", "token-xyz");

    assertThat(service.getUrl()).isEqualTo("https://service.url");
    assertThat(service.getToken()).isEqualTo("token-xyz");
    assertThat(service.getUser()).isNull();
  }

  @Test
  @DisplayName("Equals and hashCode should work correctly")
  void shouldBeEqualWhenAllFieldsMatch() {
    Service s1 =
        Service.builder().url("url").login("login").password("password").token("token").build();

    Service s2 =
        Service.builder().url("url").login("login").password("password").token("token").build();

    assertThat(s1).isEqualTo(s2);
    assertThat(s1.hashCode()).hasSameHashCodeAs(s2);
  }

  @Test
  @DisplayName("ToString should contain key fields")
  void toStringShouldContainFields() {
    Service service = Service.builder().url("url").login("login").token("token").build();

    assertThat(service.toString()).contains("url").contains("login").contains("token");
  }
}
