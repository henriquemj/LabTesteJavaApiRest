#language: pt
#encoding: utf-8

Funcionalidade: PetStore API Automation Sucesso

  @allTests @test02
  Cenario: Criar um pet
    Dado que eu crio um pet com id "123" e nome "Tarzan Dog"
    Quando o status code da requisição deve ser 200
    E o nome do pet deve ser "Tarzan Dog"

  @allTests @test02
  Cenario: Buscar pets disponíveis
    Dado que eu busco pets com status "available"
    Quando o status code da requisição deve ser 200
    E deve conter um pet com id "9223372036854774974" e nome "fish"

  @allTests @test02
    Cenario: Atualizar um pet existente
    Dado que eu atualizo um pet com id "321" e nome "Tarzan Dog Put"
    Quando o status code da requisição deve ser 200
    E o nome do pet atualizado deve ser "Tarzan Dog Put"

  @allTests @test02
  Cenario: Buscar pets pendentes
    Dado que eu busco pets com status "pending"
    Quando o status code da requisição deve ser 200
    E deve conter um pet com id "9223372036854774916" e nome "buff"

  @allTests @test02
  Cenario: Deletar um pet
    Dado que eu deleto um pet com id "321"
    Quando o status code da requisição deve ser 200
    E a mensagem da resposta deve ser "321"