Feature: Registro en uTest
  Como candidato a tester
  Quiero crear una cuenta en uTest
  Para unirme a la comunidad de pruebas

  Scenario: Completar el formulario de registro de uTest
    Given que "Alex" desea unirse a la comunidad de uTest
    When completa el formulario de registro de uTest con datos validos
    Then deberia ver el mensaje de confirmacion de registro