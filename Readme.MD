# Ejercicio Cliente - Servidor (Ordenacion de Cadenas)

Para arrancar el programa, hay que seguir estos pasos:

1. Se enciende el servidor:
 - En la carpeta de este ejercicio, abrir una nueva terminal.
 - En la terminal introducir:
   
   java Servidor

2. Se enciende el cliente:
 - En la misma carpeta se abre una nueva terminal.
 - En la terminal introducir:
   
   java Cliente

Ahora que ya tenemos el cliente y el servidor encendidos, podemos hacer peticiones.

Formato de la peticion:
version|comando|cadenas

Ejemplo:
1.0|SORT|Hola mon ahir

Y nos deberia salir:
OK|1.0|ahir Hola mon

Desconectar el cliente:
1.0|QUIT|
