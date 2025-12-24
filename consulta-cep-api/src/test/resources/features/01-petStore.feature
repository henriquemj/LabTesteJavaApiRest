#language: pt
#encoding: utf-8

Funcionalidade: Testes da API Petstore

  @allTests @test01
  Cenario: Criar um novo animal na loja
    Dado que eu tenha os dados de um novo pet
    Quando eu enviar a requisição para criar o pet
    Então o pet deve ser criado com sucesso

  @allTests @test01
  Cenario: Buscar um pet por ID
    Dado que exista um pet com ID válido
    Quando eu buscar o pet pelo ID
    Então os detalhes do pet devem ser retornados corretamente

  @allTests @test01
  Cenario: Deletar um pet
    Dado que um pet já esteja cadastrado na loja
    Quando eu enviar a requisição para deletar o pet
    Então o pet deve ser removido com sucesso
