package com.mycompany.cifradosimetrico;

/**
 *
 * @author wamp9
 */

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;

public class CifradoSimetrico {

    public static void main(String[] args) {
        try {
            // Generar clave secreta para el algoritmo AES de 256 bits
            KeyGenerator generador = KeyGenerator.getInstance("AES");
            generador.init(256); 
            SecretKey claveSecreta = generador.generateKey();

            Cipher cifrador = Cipher.getInstance("AES");

            String textoOriginal = "Documento con datos sensibles";

            // Cifrar texto
            cifrador.init(Cipher.ENCRYPT_MODE, claveSecreta);
            byte[] textoCifrado = cifrador.doFinal(textoOriginal.getBytes());
            String textoCifradoBase64 = Base64.getEncoder().encodeToString(textoCifrado);

            // Descifrar texto
            cifrador.init(Cipher.DECRYPT_MODE, claveSecreta);
            byte[] textoDescifrado = cifrador.doFinal(Base64.getDecoder().decode(textoCifradoBase64));
            String textoDescifradoFinal = new String(textoDescifrado);

            // Imprimir resultados
            System.out.println("Texto original: " + textoOriginal);
            System.out.println("Texto cifrado (Base64): " + textoCifradoBase64);
            System.out.println("Texto descifrado: " + textoDescifradoFinal);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
