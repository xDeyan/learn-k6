package bg.dyurukov.learnk6.controller;

import bg.dyurukov.learnk6.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class CustomerApiV1IT {

    @Autowired
    MockMvcTester mockMvcTester;

    @Test
    void shouldCreateCustomer() {
        // given

        // when
        MvcTestResult result = mockMvcTester.post().uri("/api/v1/customers")
                // language=json
                .content("""
                        {
                            "firstName": "Go6o",
                            "lastName": "Lo6o"
                        }
                        """)
                .contentType(APPLICATION_JSON)
                .exchange();

        // then
        result.assertThat().hasStatusOk();
    }
}
