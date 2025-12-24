#language: pt
#encoding: utf-8

Funcionalidade: Testes de Insucesso da API PetStore

  @allTests @test03
  Cenario: Criar um pedido com pet inexistente
    Dado que eu tento criar um pedido para um pet inexistente
    Quando eu realizo uma requisição POST para "/store/order" com um petId inválido
    Entao o status da resposta deve ser 404
    E o corpo da resposta deve conter a mensagem "Pet not found"

  @allTests @test03
  Cenario: Buscar um pet inexistente
    Dado que eu tenho um ID de pet inexistente
    Quando eu realizo uma requisição GET para "/pet/{id}"
    Entao o status da resposta deve ser 404
    E o corpo da resposta deve conter a mensagem "Pet not found"

  @allTests @test03
  Cenario: Atualizar um pet inexistente
    Dado que eu tento atualizar um pet com ID inexistente
    Quando eu realizo uma requisição PUT para "/pet/{id}" com dados inválidos
    Entao o status da resposta deve ser 404
    E o corpo da resposta deve conter a mensagem "Pet not found"

  @allTests @test03
  Cenario: Deletar um pet inexistente
    Dado que eu tento deletar um pet com ID inexistente
    Quando eu realizo uma requisição DELETE para "/pet/{id}"
    Entao o status da resposta deve ser 404
    E o corpo da resposta deve conter a mensagem "Pet not found"