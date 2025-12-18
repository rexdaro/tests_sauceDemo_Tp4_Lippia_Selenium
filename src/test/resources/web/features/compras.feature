Feature: Compra Completa y Validación de Datos en SauceDemo

  Background: El sistema esta listo para la compra
    Given El cliente ha iniciado sesion y agregado "2" productos al carrito


  @Smoke @Checkout
  Scenario: Checkout - Llenado de datos y Finalización
    When El cliente hace click en el carrito
    And El cliente hace click en el boton "checkout"
    And El cliente completa sus datos personales con Nombre "Manuel", Apellido "Rivas" y Codigo Postal "5504"
    And El cliente hace click en el boton "continue"
    And El cliente hace click en el boton "finish"
    Then El cliente ve el mensaje "Thank you for your order!"


#      --------------IMPORTANTE------------
#    cosas a solucionar:
#    - no puede haber logica en los steps! tengo un swich case y eso no debe estar
#    - tambien se debe hacer verificacion en la pagina "Checkout: Overview" antes de finalizar la compra.

