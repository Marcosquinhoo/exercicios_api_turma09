package testeApiQA;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Test;

public class TestExemploPetStore {

    @Test
    public void adicionarNovoUsuario() {
        String bodyUser = " [{\n" +
                "    \"id\": 3,\n" +
                "    \"username\": \"Marcos\",\n" +
                "    \"firstName\": \"QA\",\n" +
                "    \"lastName\": \"QAAcademy\",\n" +
                "    \"email\": \"MarcosQAgmail.com\",\n" +
                "    \"password\": \"22554433\",\n" +
                "    \"phone\": \"98987676\",\n" +
                "    \"userStatus\": 3\n" +
                "  }]";


        String url = "https://petstore.swagger.io/v2/user/createWithList";

        RestAssured.given()

                .log().all() //loga request
                .header("Content-Type", "application/json")
                .body(bodyUser)
                .when()
                .post(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200);


    }
}
