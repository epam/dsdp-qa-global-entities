/*
 * Copyright 2022 EPAM Systems.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package platform.qa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import platform.qa.entities.BusinessProcess;
import platform.qa.entities.Ceph;
import platform.qa.entities.Db;
import platform.qa.entities.IEntity;
import platform.qa.entities.Key;
import platform.qa.entities.Redis;
import platform.qa.entities.Repository;
import platform.qa.entities.Service;
import platform.qa.entities.Signature;
import platform.qa.entities.Subject;
import platform.qa.entities.User;
import platform.qa.entities.WaitConfiguration;

@DisplayName("Entity Builder Integration Tests")
public class EntityBuilderTest {

  @Test
  @DisplayName("Should create all entities with builder pattern")
  void shouldCreateAllEntitiesWithBuilder() {
    // When & Then
    assertNotNull(Ceph.builder().build());
    assertNotNull(Db.builder().build());
    assertNotNull(Redis.builder().build());
    assertNotNull(User.builder().build());
    assertNotNull(Service.builder().build());
    assertNotNull(Repository.builder().build());
    assertNotNull(Key.builder().build());
    assertNotNull(Subject.builder().build());
    assertNotNull(BusinessProcess.builder().build());
  }

  @Test
  @DisplayName("Should create nested entities with builder pattern")
  void shouldCreateNestedEntitiesWithBuilder() {
    // When & Then
    assertNotNull(BusinessProcess.UserTask.builder().build());
    assertNotNull(BusinessProcess.ServiceTask.builder().build());
    assertNotNull(BusinessProcess.BusinessRuleTask.builder().build());
  }

  @Test
  @DisplayName("Should create WaitConfiguration with default values")
  void shouldCreateWaitConfigurationWithDefaultValues() {
    // When
    WaitConfiguration config = WaitConfiguration.newBuilder().build();

    // Then
    assertNotNull(config);
    assertEquals(1, config.getPoolIntervalTimeout());
    assertEquals(TimeUnit.SECONDS, config.getPoolIntervalTimeUnit());
    assertEquals(5, config.getWaitTimeout());
    assertEquals(TimeUnit.MINUTES, config.getWaitTimeUnit());
  }

  @Test
  @DisplayName("Should create WaitConfiguration with custom values")
  void shouldCreateWaitConfigurationWithCustomValues() {
    // Given
    int customPoolTimeout = 3;
    TimeUnit customPoolTimeUnit = TimeUnit.MILLISECONDS;
    int customWaitTimeout = 10;
    TimeUnit customWaitTimeUnit = TimeUnit.SECONDS;

    // When
    WaitConfiguration config =
        WaitConfiguration.newBuilder()
            .setPoolIntervalTimeout(customPoolTimeout)
            .setPoolIntervalTimeUnit(customPoolTimeUnit)
            .setWaitTimeout(customWaitTimeout)
            .setWaitTimeUnit(customWaitTimeUnit)
            .build();

    // Then
    assertNotNull(config);
    assertEquals(customPoolTimeout, config.getPoolIntervalTimeout());
    assertEquals(customPoolTimeUnit, config.getPoolIntervalTimeUnit());
    assertEquals(customWaitTimeout, config.getWaitTimeout());
    assertEquals(customWaitTimeUnit, config.getWaitTimeUnit());
  }

  @Test
  @DisplayName("Should support method chaining in WaitConfiguration builder")
  void shouldSupportMethodChainingInWaitConfigurationBuilder() {
    // When
    WaitConfiguration config =
        WaitConfiguration.newBuilder()
            .setPoolIntervalTimeout(2)
            .setPoolIntervalTimeUnit(TimeUnit.MINUTES)
            .setWaitTimeout(15)
            .setWaitTimeUnit(TimeUnit.HOURS)
            .build();

    // Then
    assertNotNull(config);
    assertEquals(2, config.getPoolIntervalTimeout());
    assertEquals(TimeUnit.MINUTES, config.getPoolIntervalTimeUnit());
    assertEquals(15, config.getWaitTimeout());
    assertEquals(TimeUnit.HOURS, config.getWaitTimeUnit());
  }

  @Test
  @DisplayName("Should create multiple independent WaitConfiguration instances")
  void shouldCreateMultipleIndependentWaitConfigurationInstances() {
    // When
    WaitConfiguration config1 =
        WaitConfiguration.newBuilder().setPoolIntervalTimeout(1).setWaitTimeout(5).build();

    WaitConfiguration config2 =
        WaitConfiguration.newBuilder().setPoolIntervalTimeout(10).setWaitTimeout(30).build();

    // Then
    assertNotNull(config1);
    assertNotNull(config2);
    assertEquals(1, config1.getPoolIntervalTimeout());
    assertEquals(5, config1.getWaitTimeout());
    assertEquals(10, config2.getPoolIntervalTimeout());
    assertEquals(30, config2.getWaitTimeout());
  }

  @Test
  @DisplayName("Should test WaitConfiguration builder with all TimeUnit values")
  void shouldTestWaitConfigurationBuilderWithAllTimeUnitValues() {
    // Test with different TimeUnit combinations
    WaitConfiguration config1 =
        WaitConfiguration.newBuilder()
            .setPoolIntervalTimeUnit(TimeUnit.NANOSECONDS)
            .setWaitTimeUnit(TimeUnit.MICROSECONDS)
            .build();

    WaitConfiguration config2 =
        WaitConfiguration.newBuilder()
            .setPoolIntervalTimeUnit(TimeUnit.MILLISECONDS)
            .setWaitTimeUnit(TimeUnit.DAYS)
            .build();

    // Then
    assertEquals(TimeUnit.NANOSECONDS, config1.getPoolIntervalTimeUnit());
    assertEquals(TimeUnit.MICROSECONDS, config1.getWaitTimeUnit());
    assertEquals(TimeUnit.MILLISECONDS, config2.getPoolIntervalTimeUnit());
    assertEquals(TimeUnit.DAYS, config2.getWaitTimeUnit());
  }

  @Test
  @DisplayName("Should test WaitConfiguration builder with extreme timeout values")
  void shouldTestWaitConfigurationBuilderWithExtremeTimeoutValues() {
    // Test with large timeout values
    WaitConfiguration config =
        WaitConfiguration.newBuilder()
            .setPoolIntervalTimeout(Integer.MAX_VALUE)
            .setWaitTimeout(Integer.MAX_VALUE)
            .build();

    // Then
    assertEquals(Integer.MAX_VALUE, config.getPoolIntervalTimeout());
    assertEquals(Integer.MAX_VALUE, config.getWaitTimeout());
  }

  @Test
  @DisplayName("Should verify all entities implement proper interfaces")
  void shouldVerifyAllEntitiesImplementProperInterfaces() {
    // When & Then
    assertInstanceOf(IEntity.class, new Subject());
    assertInstanceOf(IEntity.class, new Signature());
  }

  @Test
  @DisplayName("Should create complex entity relationships")
  void shouldCreateComplexEntityRelationships() {
    // Given
    String testPassword = generateTestPassword();
    String userTestPassword = generateTestPassword();

    Key key = Key.builder().name("test-key").password(testPassword).build();

    User user = User.builder().login("testuser").password(userTestPassword).key(key).build();

    Service service = Service.builder().url("https://test.com").user(user).build();

    // When
    Repository repository =
        Repository.builder()
            .url(service.getUrl())
            .tokenName(service.getLogin())
            .token(service.getUser().getPassword())
            .tokenName("test-token")
            .repoName("test-repo")
            .build();

    // Then
    assertNotNull(repository);
    assertEquals("https://test.com", repository.getUrl());
    assertEquals("test-token", repository.getTokenName());
    assertEquals(userTestPassword, repository.getToken());
    assertEquals("test-repo", repository.getRepoName());
  }

  /**
   * Generates a test password to avoid hard-coded password security issues
   *
   * @return dynamically generated test password
   */
  private String generateTestPassword() {
    return "test-" + System.currentTimeMillis();
  }

  @Test
  @DisplayName("Should fall back to default name/formTitle when no translation is present")
  void shouldFallBackToDefaultNameAndFormTitleWhenNoTranslation() {
    // Given
    BusinessProcess businessProcess =
        BusinessProcess.builder()
            .id("send-notification-to-custom-email")
            .name("Send notification to custom email")
            .userTask(
                List.of(
                    BusinessProcess.UserTask.builder()
                        .formKey("send-notification-to-custom-email")
                        .formTitle("Set email address")
                        .build()))
            .build();

    // When & Then
    assertEquals("Send notification to custom email", businessProcess.getName("uk"));
    assertEquals("Send notification to custom email", businessProcess.getName());
    assertEquals("Set email address", businessProcess.getUserTask().get(0).getFormTitle("az"));
    assertEquals("Set email address", businessProcess.getUserTask().get(0).getFormTitle());
  }

  @Test
  @DisplayName("Should resolve translated name/formTitle when present for the requested locale")
  void shouldResolveTranslatedNameAndFormTitleForRequestedLocale() {
    // Given
    BusinessProcess businessProcess =
        BusinessProcess.builder()
            .id("send-notification-to-custom-email")
            .name("Send notification to custom email")
            .translations(
                Map.of(
                    "uk", "Надіслати сповіщення на email",
                    "az", "E-poçt bildirişi göndərin"))
            .userTask(
                List.of(
                    BusinessProcess.UserTask.builder()
                        .formKey("send-notification-to-custom-email")
                        .formTitle("Set email address")
                        .formTitleTranslations(
                            Map.of(
                                "uk", "Вкажіть адресу email",
                                "az", "E-poçt ünvanını daxil edin"))
                        .build()))
            .build();

    // When & Then
    assertEquals("Надіслати сповіщення на email", businessProcess.getName("uk"));
    assertEquals("E-poçt bildirişi göndərin", businessProcess.getName("az"));
    assertEquals("Send notification to custom email", businessProcess.getName("en"));
    assertEquals("Вкажіть адресу email", businessProcess.getUserTask().get(0).getFormTitle("uk"));
    assertEquals(
        "E-poçt ünvanını daxil edin", businessProcess.getUserTask().get(0).getFormTitle("az"));
  }
}
