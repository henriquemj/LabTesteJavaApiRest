package steps;

import io.cucumber.java.pt.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;
import io.restassured.specification.RequestSpecification;
import org.junit.Test;
import pages.PetStoreLogic;
import org.junit.jupiter.api.Assertions;
import java.util.HashMap;
import java.util.Map;
import static io.restassured.RestAssured.given;


public class PetStoreSteps {

    private final PetStoreLogic petStoreLogic = new PetStoreLogic();
    private RequestSpecification request;
    private Response response;
    private String baseUrl = "https://petstore.swagger.io/v2";
    private int petId;
    private String petDeleteId;
    private final Map<String, Object> petData = new HashMap<>();


    @Dado("que eu tenha os dados de um novo pet")
    public void que_eu_tenha_os_dados_de_um_novo_pet() {
        request = given()
                .header("Content-Type", "application/json")
                .body("{ \"id\": 10100, " +
                        "\"name\": \"Tarzan Dog\"," +
                        " \"status\": \"available\" }"
                );
    }

    @Quando("eu enviar a requisição para criar o pet")
    public void eu_enviar_a_requisição_para_criar_o_pet() {
        response = request.when().post(baseUrl + "/pet");
        petId = response.jsonPath().getInt("id");
    }

    @Entao("o pet deve ser criado com sucesso")
    public void o_pet_deve_ser_criado_com_sucesso() {
        Assert.assertEquals(200, response.getStatusCode());
    }


    @Dado("que exista um pet com ID válido")
    public void que_exista_um_pet_com_id_valido() {
        petId = 10100;
    }

    @Quando("eu buscar o pet pelo ID")
    public void eu_buscar_o_pet_pelo_id() {
        response = given()
                .when().get(baseUrl + "/pet/" + petId);
    }

    @Entao("os detalhes do pet devem ser retornados corretamente")
    public void os_detalhes_do_pet_devem_ser_retornados_corretamente() {
        Assert.assertEquals(200, response.getStatusCode());
        Assert.assertEquals("Tarzan Dog", response.jsonPath().getString("name"));
    }

    @Dado("que um pet já esteja cadastrado na loja")
    public void que_um_pet_ja_esteja_cadastrado_na_loja() {
        petId = 10100;
    }

    @Quando("eu enviar a requisição para deletar o pet")
    public void eu_enviar_a_requisicao_para_deletar_o_pet() {
        response = given().when().delete(baseUrl + "/pet/" + petId);
    }

    @E("o pet deve ser removido com sucesso")
    public void o_pet_deve_ser_removido_com_sucesso() {
        Assert.assertEquals(200, response.getStatusCode());
    }

    @Test
    @Dado("que eu crio um pet com id {string} e nome {string}")
    public void que_eu_crio_um_pet_com_id_e_nome(String id, String nome) {
        petStoreLogic.criarPetLogic(id, nome);
        response = petStoreLogic.getResponse();
    }

    @Test
    @Entao("o status code da requisição deve ser {int}")
    public void o_status_code_da_requisição_deve_ser(int statusCode) {
        Assertions.assertEquals(statusCode, response.getStatusCode());
    }

    @Test
    @E("o nome do pet deve ser {string}")
    public void o_nome_do_pet_deve_ser(String nomeEsperado) {
        Assertions.assertEquals(nomeEsperado, response.jsonPath().getString("name"));
    }

    @Test
    @Dado("que eu busco pets com status {string}")
    public void que_eu_busco_pets_com_status(String status) {
        petStoreLogic.buscarPetsPorStatus(status);
        response = petStoreLogic.getResponse();
    }

    @Test
    @E("deve conter um pet com id {string} e nome {string}")
    public void deve_conter_um_pet_com_id_e_nome(String idEsperado, String nomeEsperado) {
        Assertions.assertTrue(response.getBody().asString().contains("\"id\":" + idEsperado));
        Assertions.assertTrue(response.getBody().asString().contains("\"name\":\"" + nomeEsperado + "\""));
    }

    @Test
    @Dado("que eu atualizo um pet com id {string} e nome {string}")
    public void que_eu_atualizo_um_pet_com_id_e_nome(String id, String nome) {
        petStoreLogic.atualizarPetLogic(id, nome);
        response = petStoreLogic.getResponse();
    }

    @Test
    @E("o nome do pet atualizado deve ser {string}")
    public void o_nome_do_pet_atualizado_deve_ser(String nomePetEsperado) {
        String nomePetAtualizado = response.jsonPath().getString("name");
        Assert.assertEquals(nomePetEsperado, nomePetAtualizado);
    }

    @Test
    @Dado("que eu deleto um pet com id {string}")
    public void que_eu_deleto_um_pet_com_id(String petId) {
        petStoreLogic.deletarPetLogic(petId);
        response = petStoreLogic.getResponse();
    }

    @Test
    @E("a mensagem da resposta deve ser {string}")
    public void a_mensagem_da_resposta_deve_ser(String mensagemEsperada) {
        Assertions.assertEquals(mensagemEsperada, response.jsonPath().getString("message"));
    }

    @Test
    @Dado("que eu tenho um ID de pet inexistente")
    public void que_eu_tenho_um_id_de_pet_inexistente() {
        petId = 999999;
    }

    @Test
    @Quando("eu realizo uma requisição GET para {string}")
    public void eu_realizo_uma_requisição_get_para(String string) {
        response = petStoreLogic.buscarPetPorId(petId);
    }

    @Test
    @Entao("o status da resposta deve ser {int}")
    public void o_status_da_resposta_deve_ser(Integer int1) {
        Assert.assertEquals(404, response.getStatusCode());
    }

    @Test
    @Dado("que eu tento deletar um pet com ID inexistente")
    public void que_eu_tento_deletar_um_pet_com_id_inexistente() {
        petId = 999998;
    }

    @Test
    @Quando("eu realizo uma requisição DELETE para {string}")
    public void eu_realizo_uma_requisição_delete_para(String string) {
        //response = petStoreLogic.deletarPetLogic(petId);
    }

    @Test
    @Entao("o corpo da resposta deve conter a mensagem {string}")
    public void o_corpo_da_resposta_deve_conter_a_mensagem(String string) {
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains("Pet not found"));
    }

    @Test
    @Dado("que eu tento criar um pedido para um pet inexistente")
    public void que_eu_tento_criar_um_pedido_para_um_pet_inexistente() {
        petId = 999999;
    }

    @Test
    @Quando("eu realizo uma requisição POST para {string} com um petId inválido")
    public void eu_realizo_uma_requisição_post_para_com_um_pet_id_inválido(String string) {
        String orderJson = String.format(
                "{ \"id\": 1, \"petId\": %d, \"quantity\": 1, \"status\": \"placed\" }",
                petId
        );

        response = RestAssured.given()
                .contentType("application/json")
                .body(orderJson)
                .when()
                .post("https://petstore.swagger.io/v2/store/order");
    }

    @Test
    @Dado("que eu tento atualizar um pet com ID inexistente")
    public void que_eu_tento_atualizar_um_pet_com_id_inexistente() {
        petId = 999999; // ID que não existe
        petData.put("id", petId);
        petData.put("name", "GhostPet");
        petData.put("status", "unavailable");
    }

    @Test
    @Quando("eu realizo uma requisição PUT para {string} com dados inválidos")
    public void eu_realizo_uma_requisição_put_para_com_dados_inválidos(String string) {
        String petJson = String.format(
                "{ \"id\": %d, \"name\": \"%s\", \"status\": \"%s\" }",
                petData.get("id"), petData.get("name"), petData.get("status")
        );

        response = RestAssured.given()
                .contentType("application/json")
                .body(petJson)
                .when()
                .put("https://petstore.swagger.io/v2/pet");
    }
}
