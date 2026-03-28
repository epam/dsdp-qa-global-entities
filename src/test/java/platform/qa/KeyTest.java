package platform.qa;

import static org.assertj.core.api.Assertions.assertThat;

import jodd.util.Base64;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import platform.qa.entities.Key;

@SuppressWarnings("findsecbugs:HARD_CODE_PASSWORD")
class KeyTest {

  @Test
  @DisplayName("Builder should create Key with all fields")
  void shouldBuildKeyUsingBuilder() {
    Key key =
        Key.builder()
            .name("keyName")
            .password(Base64.encodeToString("secret"))
            .provider("provider")
            .keyIssuer("issuer")
            .serialNumber("12345")
            .build();

    assertThat(key.getName()).isEqualTo("keyName");
    assertThat(key.getProvider()).isEqualTo("provider");
    assertThat(key.getKeyIssuer()).isEqualTo("issuer");
    assertThat(key.getSerialNumber()).isEqualTo("12345");
    assertThat(key.getPassword()).isEqualTo("secret");
  }

  @Test
  @DisplayName("All-args constructor should set all fields")
  void shouldCreateKeyUsingAllArgsConstructor() {
    Key key = new Key("name", Base64.encodeToString("pwd"), "provider", "issuer", "sn");

    assertThat(key.getName()).isEqualTo("name");
    assertThat(key.getPassword()).isEqualTo("pwd");
    assertThat(key.getProvider()).isEqualTo("provider");
    assertThat(key.getKeyIssuer()).isEqualTo("issuer");
    assertThat(key.getSerialNumber()).isEqualTo("sn");
  }

  @Test
  @DisplayName("Custom constructor should set name, password and provider")
  void shouldCreateKeyUsingCustomConstructor() {
    String encodedPassword = Base64.encodeToString("pass");

    Key key = new Key("myKey", encodedPassword, "myProvider");

    assertThat(key.getName()).isEqualTo("myKey");
    assertThat(key.getProvider()).isEqualTo("myProvider");
    assertThat(key.getPassword()).isEqualTo("pass");
    assertThat(key.getKeyIssuer()).isNull();
    assertThat(key.getSerialNumber()).isNull();
  }

  @Test
  @DisplayName("getPassword should return empty string when password is null")
  void shouldReturnEmptyPasswordWhenNull() {
    Key key = new Key();
    key.setPassword(null);

    assertThat(key.getPassword()).isEmpty();
  }

  @Test
  @DisplayName("getPassword should return empty string when password is empty")
  void shouldReturnEmptyPasswordWhenEmpty() {
    Key key = new Key();
    key.setPassword("");

    assertThat(key.getPassword()).isEmpty();
  }

  @Test
  @DisplayName("Equals and hashCode should work correctly")
  void shouldBeEqualWhenAllFieldsMatch() {
    String encoded = Base64.encodeToString("pwd");

    Key key1 =
        Key.builder()
            .name("key")
            .password(encoded)
            .provider("prov")
            .keyIssuer("issuer")
            .serialNumber("sn")
            .build();

    Key key2 =
        Key.builder()
            .name("key")
            .password(encoded)
            .provider("prov")
            .keyIssuer("issuer")
            .serialNumber("sn")
            .build();

    assertThat(key1).isEqualTo(key2);
    assertThat(key1.hashCode()).hasSameHashCodeAs(key2);
  }

  @Test
  @DisplayName("ToString should contain key fields")
  void toStringShouldContainFields() {
    Key key = Key.builder().name("key").provider("provider").serialNumber("sn").build();

    assertThat(key.toString()).contains("key").contains("provider").contains("sn");
  }
}
