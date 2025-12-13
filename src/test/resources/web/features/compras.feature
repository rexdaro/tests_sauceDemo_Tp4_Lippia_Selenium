Feature: Compra Completa y Validación de Datos en SauceDemo

    Background: Login Exitoso y haber agregado 2 productos al carrito
      Given El cliente esta en la pagina login de sauce
      When Ingreso con el usuario "standard_user" y el password "secret_sauce"
      And Realizo click en el boton login
      And Realizo click en el boton "Add to cart" de Sauce Labs Backpack
      And Realizo click en el boton "Add to cart" de Sauce Labs Bike Light
      Then El contador de productos en el carrito tiene "2" productos


  @Smoke @Checkout
  Scenario: Checkout - Llenado de datos y Finalización
    When El cliente hace click en el carrito
    And El cliente hace click en el boton "checkout"
    And El cliente completa sus datos personales con Nombre "Manuel", Apellido "Rivas" y Codigo Postal "5504"
    And El cliente hace click en el boton "continue"
    And El cliente hace click en el boton "finish"
    Then El cliente ve el mensaje "Thank you for your order!"


