package pages;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;


public class PetStorePage {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";
    private Response response;

    public Response criarPet(String body) {
        RequestSpecification request = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(body);
        return request.post(BASE_URL + "/pet");
    }

    public Response buscarPetPorId(int petId) {
        return RestAssured.given().get(BASE_URL + "/pet/" + petId);
    }

    public Response deletarPet(int petId) {
        return RestAssured.given().delete(BASE_URL + "/pet/" + petId);
    }

}
