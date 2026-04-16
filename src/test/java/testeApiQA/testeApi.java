package testeApiQA;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.junit.Test;

import java.sql.SQLOutput;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class testeApi {

    @Test
    public void testeApiPlanets() {

        String url = "https://deploy-backend-challenge-swapi.onrender.com/planets?page=0&size=3&sort=name,ASC";

        RestAssured.given()
                .log().all() //logar toda request
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString("Bespin"));

    }

    @Test
    public void exemplosExtraçãoDeInformacoesJsonPath() {

        String url = "https://deploy-backend-challenge-swapi.onrender.com/planets";

        String planetaTop = RestAssured.given()
                .log().all() //loga request
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract()
                .path("content[0].name");

        System.out.println("Meu planeta é " + planetaTop);

    }

    @Test
    public void exemplosExtraçãoDeInformacoesUtilizandoResponseJsonPath() {

        Response response;

        String url = "https://deploy-backend-challenge-swapi.onrender.com/planets";

        response = RestAssured.given()
                .log().all() //loga request
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract()
                .response();
        String meuPlaneta01, meuPlaneta02, meuPlaneta03, meuPlaneta04;

        meuPlaneta01 = response.path("content[0].name");
        meuPlaneta02 = response.path("content[1].name");
        meuPlaneta03 = response.path("content[2].name");
        meuPlaneta04 = response.path("content[3].name");

        System.out.println("Meu planeta n1 " + meuPlaneta01 );
        System.out.println("Meu planeta n2 " + meuPlaneta02 );
        System.out.println("Meu planeta n2 " + meuPlaneta03 );
        System.out.println("Meu planeta n3 " + meuPlaneta04 );


    }
}
