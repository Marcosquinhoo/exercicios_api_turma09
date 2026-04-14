import io.restassured.RestAssured;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.junit.Test;

public class TestePrimeiraApi {
    @Test
    public void testeComSucessoPrimeiraApi() {
        //chamar url virou o https
        String url = "http://localhost:8080/api/primeiraApi";

        RestAssured.given()
                            .log().all() //logar toda request
                .when()
                        .get(url)
                .then()
                        .log().all()
                        .assertThat()
                        .statusCode(200)
                        .body(Matchers.containsString("Retorno da api com sucesso"));




    }
}
