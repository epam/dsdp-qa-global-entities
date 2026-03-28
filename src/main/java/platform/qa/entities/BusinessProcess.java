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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
/**
 * Representation of business process with tasks: {@link BusinessProcess.UserTask} {@link
 * BusinessProcess.ServiceTask} {@link BusinessProcess.BusinessRuleTask}
 */
public class BusinessProcess {

  private List<UserTask> userTask;
  private List<ServiceTask> serviceTask;
  private List<BusinessRuleTask> businessRuleTask;
  private String id;
  private String name;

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
