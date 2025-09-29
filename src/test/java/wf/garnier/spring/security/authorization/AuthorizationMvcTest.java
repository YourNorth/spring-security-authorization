package wf.garnier.spring.security.authorization;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@SpringBootTest()
@AutoConfigureMockMvc
public class AuthorizationMvcTest {

  @Autowired
  private MockMvcTester mvc;

  @Test
  void loginJosh() {
    var response = this.mvc
        .post()
        .uri("/login")
        .param("username", "josh")
        .param("password", "p")
        .with(csrf())
        .exchange();

    assertThat(response).hasStatus(HttpStatus.FOUND).hasRedirectedUrl("/private");
  }

  @Test
  void loginFailed() {
    var response = this.mvc
        .post()
        .uri("/login")
        .param("username", "daniel")
        .param("password", "wrong-password")
        .with(csrf())
        .exchange();
    assertThat(response).hasStatus(HttpStatus.FOUND).hasRedirectedUrl("/login?error");
  }
}
