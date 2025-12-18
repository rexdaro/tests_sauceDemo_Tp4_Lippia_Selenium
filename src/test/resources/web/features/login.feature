Feature: Autenticacion en la pagina de sauce

  @Smoke @Login
  Scenario Outline: Login de usuario con múltiples credenciales
    Given El cliente esta en la pagina login de sauce
    When Ingreso con el usuario "<user>" y el password "<password>"
    And Realizo click en el boton login
    Then El cliente ve la pagina "<pagina>"

    Examples:
      | user                    | password     | pagina    |
      | standard_user           | secret_sauce | productos |
      | problem_user            | secret_sauce | productos |
      | error_user              | secret_sauce | productos |
      | performance_glitch_user | secret_sauce | productos |
      | visual_user             | secret_sauce | productos |
      | locked_out_user         | secret_sauce | lockedOut |
      | pepe                    | pepe         | error     |
      | manu                    | manu         | error     |

