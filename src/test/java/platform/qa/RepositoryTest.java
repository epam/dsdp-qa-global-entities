package platform.qa;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import platform.qa.entities.Repository;
import platform.qa.entities.Service;

@SuppressWarnings("findsecbugs:HARD_CODE_PASSWORD")
class RepositoryTest {
    @Test
    @DisplayName("Builder should create Repository with all fields")
    void shouldBuildRepositoryUsingBuilder() {
        Repository repo =
                Repository.builder()
                        .url("https://git.example.com")
                        .tokenName("tokenName")
                        .token("tokenValue")
                        .repoName("my-repo")
                        .branch("main")
                        .tag("v1.0")
                        .build();

        assertThat(repo.getUrl()).isEqualTo("https://git.example.com");
        assertThat(repo.getTokenName()).isEqualTo("tokenName");
        assertThat(repo.getToken()).isEqualTo("tokenValue");
        assertThat(repo.getRepoName()).isEqualTo("my-repo");
        assertThat(repo.getBranch()).isEqualTo("main");
        assertThat(repo.getTag()).isEqualTo("v1.0");
    }

    @Test
    @DisplayName("All-args constructor should set all fields")
    void shouldCreateRepositoryUsingAllArgsConstructor() {
        Repository repo =
                new Repository(
                        "url",
                        "tokenName",
                        "token",
                        "repo",
                        "branch",
                        "tag");

        assertThat(repo)
                .extracting(
                        Repository::getUrl,
                        Repository::getTokenName,
                        Repository::getToken,
                        Repository::getRepoName,
                        Repository::getBranch,
                        Repository::getTag)
                .containsExactly("url", "tokenName", "token", "repo", "branch", "tag");
    }

    @Test
    @DisplayName("No-args constructor and setters should work correctly")
    void shouldCreateRepositoryUsingNoArgsConstructorAndSetters() {
        Repository repo = new Repository();

        repo.setUrl("url");
        repo.setTokenName("login");
        repo.setToken("pass");
        repo.setRepoName("repo");
        repo.setBranch("dev");
        repo.setTag("v2");

        assertThat(repo.getRepoName()).isEqualTo("repo");
        assertThat(repo.getBranch()).isEqualTo("dev");
        assertThat(repo.getTag()).isEqualTo("v2");
    }

    @Test
    @DisplayName("Constructor with Service and repoName + branch should copy service data")
    void shouldCreateRepositoryFromServiceWithRepoAndBranch() {
        Service service = Service.builder()
                .url("https://service.url")
                .login("serviceLogin")
                .password("servicePassword")
                .build();

        Repository repo = new Repository(service, "repo-name", "main");

        assertThat(repo.getUrl()).isEqualTo("https://service.url");
        assertThat(repo.getTokenName()).isEqualTo("serviceLogin");
        assertThat(repo.getToken()).isEqualTo("servicePassword");
        assertThat(repo.getRepoName()).isEqualTo("repo-name");
        assertThat(repo.getBranch()).isEqualTo("main");
    }

    @Test
    @DisplayName("Constructor with Service only should copy auth data")
    void shouldCreateRepositoryFromServiceOnly() {
        Service service = Service.builder()
                .url("https://service.url")
                .login("login")
                .password("password")
                .build();

        Repository repo = new Repository(service);

        assertThat(repo.getUrl()).isEqualTo("https://service.url");
        assertThat(repo.getTokenName()).isEqualTo("login");
        assertThat(repo.getToken()).isEqualTo("password");
        assertThat(repo.getRepoName()).isNull();
        assertThat(repo.getBranch()).isNull();
    }

    @Test
    @DisplayName("Equals and hashCode should work correctly")
    void shouldBeEqualWhenFieldsAreSame() {
        Repository repo1 =
                Repository.builder()
                        .url("url")
                        .tokenName("tokenName")
                        .token("token")
                        .repoName("repo")
                        .branch("main")
                        .tag("v1")
                        .build();

        Repository repo2 =
                Repository.builder()
                        .url("url")
                        .tokenName("tokenName")
                        .token("token")
                        .repoName("repo")
                        .branch("main")
                        .tag("v1")
                        .build();

        assertThat(repo1).isEqualTo(repo2);
        assertThat(repo1.hashCode()).hasSameHashCodeAs(repo2);
    }

    @Test
    @DisplayName("ToString should contain key fields")
    void toStringShouldContainFields() {
        Repository repo =
                Repository.builder()
                        .url("url")
                        .repoName("repo")
                        .branch("main")
                        .build();

        assertThat(repo.toString())
                .contains("url")
                .contains("repo")
                .contains("branch");
    }
}
