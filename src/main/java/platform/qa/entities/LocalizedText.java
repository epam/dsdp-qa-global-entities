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

import java.util.Map;

/**
 * Resolves a locale-specific value with fallback to a default one. Used by entities that need to
 * expose a translatable field (e.g. {@link BusinessProcess#getName(String)}) without changing the
 * type of the existing default field, so existing builders/getters keep working as before.
 */
public final class LocalizedText {

  private LocalizedText() {}

  /**
   * @param defaultValue value to return when no translation is found for the given locale
   * @param translations locale code (e.g. "en", "uk", "az") to value map, may be {@code null}
   * @param locale locale code to look up, may be {@code null}
   * @return the translation for {@code locale} if present, otherwise {@code defaultValue}
   */
  public static String resolve(
      String defaultValue, Map<String, String> translations, String locale) {
    if (translations == null || locale == null || !translations.containsKey(locale)) {
      return defaultValue;
    }
    return translations.get(locale);
  }
}
