🧾 README - Cifrado Simétrico en Java (AES)


📘 Descripción del proyecto

Este proyecto demuestra el uso de un criptosistema simétrico o de clave privada mediante el algoritmo AES (Advanced Encryption Standard), desarrollado en Java usando NetBeans.
El objetivo es mostrar cómo proteger la privacidad de la información aplicando técnicas de cifrado y descifrado con una misma clave secreta, como parte del aprendizaje sobre seguridad en el ciclo de vida del desarrollo de software.


🔐 Objetivos

Comprender el funcionamiento del cifrado simétrico.

Implementar un ejemplo práctico de cifrado y descifrado de texto.

Reconocer la importancia de la clave privada en la seguridad de la información.

Aplicar buenas prácticas en el manejo de datos sensibles dentro de aplicaciones Java.


⚙️ Requisitos del entorno

Java JDK 8 o superior.

NetBeans IDE 12 o superior.

Biblioteca estándar de Java Cryptography Extension (JCE) (ya incluida en el JDK).


🧠 Explicación del código:

KeyGenerator crea una clave secreta para el algoritmo AES.

Cipher se usa para realizar las operaciones de cifrado y descifrado.

El texto original se convierte en una versión cifrada ilegible.

Usando la misma clave, se puede recuperar el texto original.

El texto cifrado se codifica en Base64 para poder visualizarlo en consola.
