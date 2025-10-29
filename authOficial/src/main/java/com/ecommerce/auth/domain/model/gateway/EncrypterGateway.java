package com.ecommerce.auth.domain.model.gateway;

public interface EncrypterGateway {
    //metodos que se va implementar de infraestructura a Dominio
    //Metodos de encriptar y desencriptar

    String encrypt (String password);//encriptacion

    Boolean checkPass  (String passUser, String passBD);//verificacion que esten iguales las contraseñas en la BD

}
