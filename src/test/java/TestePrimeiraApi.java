import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.junit.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

public class TestePrimeiraApi {
    String url = "http://localhost:8080/api";
    RequestSpecification requestSpecification = new RequestSpecBuilder().setBaseUri(url).build();

    @Test
    public void exercicio01_TesteComSucessoPrimeiraApi() {
        //chamar url virou o https
        String path = "/primeiraApi";

                 given()
                .spec(requestSpecification)
                .log().all()
                .when()
                .get(path)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(containsString("Retorno da api com sucesso"));

    }

    @Test
    public void exercicio02_TesteQuaryParamPrimeiraApi() {
        String path = "/primeiraApiV1";
        String textoQuereyParam = "QA Academy";

                 given()
                .spec(requestSpecification)
                .queryParam("palavra", textoQuereyParam)
                .log().all() //logar toda request
                .when()
                .get(path)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(containsString(textoQuereyParam));


    }
    @Test
    public void exercicio03_TestePathParamPrimeiraApi() {

        String textoQuereyParam = "QA Academy";
        String path = "primeiraApiV2/"+textoQuereyParam;

                 given()
                .spec(requestSpecification)
                .log().all() //logar toda request
                .when()
                .get(path)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(containsString(textoQuereyParam));


    }
}