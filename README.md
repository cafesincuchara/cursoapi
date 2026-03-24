                               
                               
                               
                               
🔹 Listar todos los cursos (GET)

Endpoint: http://localhost:8080/api/v1/cursos

Descripción: Obtiene la colección completa de cursos almacenados en el sistema (incluye la carga inicial de 10 cursos).

<img width="1160" height="832" alt="image" src="https://github.com/user-attachments/assets/71bb9322-90b6-46ad-8416-ae8e8495152d" />

                               
                               
                               
                               

🔹 Obtener modalidades disponibles (GET)

Endpoint: http://localhost:8080/api/v1/cursos/modalidades

Descripción: Retorna las opciones de dictación permitidas: PRESENCIAL, ONLINE e HIBRIDO.

<img width="1188" height="753" alt="image" src="https://github.com/user-attachments/assets/628ba44c-f74c-4e2b-bba8-dc247d413e2e" />
                               
                               
                               
                               


🔹 Crear un nuevo curso (POST)

Endpoint: http://localhost:8080/api/v1/cursos

Descripción: Registra un nuevo curso enviando un cuerpo JSON. El sistema valida que los campos no sean nulos ni vacíos.

Ejemplo de Body:
JSON


  {
      "id": 1000,
      "nombre": "CURSO AGREGADO",
      "docente": "NUEVO PROFESOR",
      "horas": 99999
  }

<img width="1210" height="794" alt="image" src="https://github.com/user-attachments/assets/c7336108-190c-46d5-9c8a-e1184fc7f4b3" />
                               
                               
                               
                               


🔹Error por nombre vacío

{
  "id": 11,
  "nombre": "",
  "docente": "Marcelo",
  "horas": 30
}

<img width="1153" height="794" alt="image" src="https://github.com/user-attachments/assets/123acf97-8abf-4ed2-9d84-197bf980ec6d" />
                               
                               
                               
                               


🔹Error por horas nulas

{
  "id": 12,
  "nombre": "API REST",
  "docente": "Marcelo",
  "horas": null
}

<img width="1221" height="820" alt="image" src="https://github.com/user-attachments/assets/183b585a-98e5-4861-8443-ac80f744b775" />
                               
                               
                               
                               


¿Qué hace @RequestBody?
  - Espera una respuesta para el cuerpo de nuestra peticion.
    
¿Para qué sirve @Valid?
  - Funciona para validar las anotacion que usamos en nuestra entidad.
    
Diferencia entre @NotNull y @NotBlank
  - @NotNull no permite valores nulos en nuestras atributos.
  - @NotBlank no permite que el atributo sea vacio.
    
¿Por qué usamos List en vez de arreglos?
  - Usamos List para poder agregar usuarios cursos constantemente, ya que si usamos arreglos tenemos que definir cuantos curso tendremos.



    Resultado esperado: error 400

