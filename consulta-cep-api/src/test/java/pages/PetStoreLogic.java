package pages;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.given;

public class PetStoreLogic {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";
    private Response response;

    private RequestSpecification requestSpec() {
        return RestAssured.given()
                .contentType(ContentType.JSON);
    }

    public void criarPetLogic(String id, String nome) {
        String jsonBody = """
            {
              "id": %s,
              "category": { "id": 123, "name": "%s" },
              "name": "%s",
              "photoUrls": ["string"],
              "tags": [{ "id": 123, "name": "string" }],
              "status": "available"
            }
            """.formatted(id, nome, nome);

        response = given()
                .contentType("application/json")
                .body(jsonBody)
                .when()
                .post(BASE_URL + "/pet");
    }

    public void buscarPetsPorStatus(String status) {
        response = given()
                .queryParam("status", status)
                .when()
                .get(BASE_URL + "/pet/findByStatus");
    }

    public void atualizarPetLogic(String id, String nome) {
        String jsonBody = """
            {
              "id": %s,
              "category": { "id": 50, "name": "%s" },
              "name": "%s",
              "photoUrls": ["string"],
              "tags": [{ "id": 50, "name": "string" }],
              "status": "available"
            }
            """.formatted(id, nome, nome);

        response = given()
                .contentType("application/json")
                .body(jsonBody)
                .when()
                .put(BASE_URL + "/pet");
    }

    public void deletarPetLogic(String petId) {
        response = given()
                .when()
                .delete(BASE_URL + "/pet/" + petId);
    }

    public Response getResponse() {
        return response;
    }

    public Response buscarPetPorId(int petId) {
        return requestSpec()
                .get(BASE_URL + "/pet/" + petId);
    }
}
