import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.Test;

public class TesteExercicios {

    @Test
    public void exercicio04_TesteParOuImpar() {
        String url = "http://localhost:8080/exercicios/parOuImpar";
        String msgResponseBody = "O numero 2 é par";

        RestAssured.given()
                .queryParam("numero", 2)
                .log().all() //logar toda request
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString(msgResponseBody));
        //.body(Matchers.equalToIgnoringCase(msgResponseBody)); ignora se for tudo minusculo.
    }

    @Test
    public void exercicio05_TesteSalario() {

        String pathParamSalario = "3000";
        String url = "http://localhost:8080/exercicios/calculaSalario/"+ pathParamSalario;

        RestAssured.given()
                .log().all() //logar toda request
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString("Salario liquido = 2050.6516"));

    }

    @Test
    public void exercicio06_TesteValidaCpf() {

        String cpf = "04207192026";
        String url = "http://localhost:8080/exercicios/validarCpf";

        RestAssured.given()
                .log().all() //logar toda request
                .queryParam("cpf", cpf)
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.equalTo("CPF Valido"));

    }

}