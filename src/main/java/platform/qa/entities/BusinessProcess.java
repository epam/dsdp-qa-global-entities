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

package platform.qa.entities;

import java.util.List;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BusinessProcess {

  private List<UserTask> userTask;
  private List<ServiceTask> serviceTask;
  private List<BusinessRuleTask> businessRuleTask;
  private String id;
  private String name;

  /** Locale code (e.g. "en", "uk", "az") to translated {@link #name}, optional. */
  private Map<String, String> translations;

  /**
   * @param locale locale code to look up, e.g. "uk"
   * @return translated name for the given locale, falling back to {@link #getName()}
   */
  public String getName(String locale) {
    return LocalizedText.resolve(name, translations, locale);
  }

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  @Builder
  public static class UserTask {
    private String id;
    private String name;
    private String formKey;
    private String formTitle;
    private String assignee;

    /** Locale code (e.g. "en", "uk", "az") to translated {@link #formTitle}, optional. */
    private Map<String, String> formTitleTranslations;

    /**
     * @param locale locale code to look up, e.g. "az"
     * @return translated form title for the given locale, falling back to {@link #getFormTitle()}
     */
    public String getFormTitle(String locale) {
      return LocalizedText.resolve(formTitle, formTitleTranslations, locale);
    }
  }

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  @Builder
  public static class ServiceTask {
    private String id;
    private String name;
  }

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  @Builder
  public static class BusinessRuleTask {
    private String id;
    private String name;
    private String decisionRef;
    private String decisionName;
  }
}
