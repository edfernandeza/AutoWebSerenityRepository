Feature: Login en oficina virtual

  @Login @regresion @OV_TC19
  Scenario Outline: Login Exitoso
    Given el usuario navega a la pagina OV
    Then el usuario ingresa las credenciales para autenticacion "<email>"

    Examples:
      | email   |
      | a@prueba.com |
