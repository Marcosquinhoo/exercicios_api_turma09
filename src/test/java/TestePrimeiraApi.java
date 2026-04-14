import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.Test;

public class TestePrimeiraApi {
    @Test
    public void exercicio01_TesteComSucessoPrimeiraApi() {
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
    @Test
    public void exercicio02_TesteQuaryParamPrimeiraApi() {
        String url = "http://localhost:8080/api/primeiraApiV1";
        String textoQuereyParam = "QA Academy";

        RestAssured.given()
                .queryParam("palavra", textoQuereyParam)
                .log().all() //logar toda request
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString(textoQuereyParam));


    }
    @Test
    public void exercicio03_TestePathParamPrimeiraApi() {

        String textoQuereyParam = "QA Academy";
        String url = "http://localhost:8080/api/primeiraApiV2/"+textoQuereyParam;

        RestAssured.given()
                .log().all() //logar toda request
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString(textoQuereyParam));


    }
}