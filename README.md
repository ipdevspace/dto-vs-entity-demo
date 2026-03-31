# DTO vs. Entity — ¿Por qué NO debes exponer entidades en tus APIs?

Este proyecto demuestra un problema muy común en backend:

> ❌ Exponer entidades JPA directamente en un endpoint  
> ✅ Usar DTOs para controlar datos, mejorar rendimiento y seguridad

Desarrollado para **IPDev Space**, este repositorio compara el rendimiento y la seguridad entre el uso de Entidades puras y el patrón **DTO (Data Transfer Object)**.

---

## 🧠 El problema

Cuando devolvemos entidades directamente:

- Se filtran datos sensibles (como passwords)
- Se incluyen relaciones innecesarias
- El JSON crece demasiado
- Aparecen problemas de lazy loading (`HibernateLazyInitializer`)

---

## ✅ La solución: DTO (Data Transfer Object)

El uso de DTOs nos permite:

- Controlar exactamente qué datos se exponen
- Reducir el tamaño de la respuesta
- Mejorar el rendimiento
- Evitar exponer la estructura interna del modelo

## 📊 Resultados del Benchmark

En las pruebas realizadas con **Postman**, optimizamos una consulta de 10 registros con relaciones `@ManyToOne` y `@OneToMany`:

| Método | Tiempo de Respuesta | Tamaño de Respuesta | Seguridad |
| :--- | :--- | :--- | :--- |
| **Direct Entity** | **17 ms** | **3.4 KB** | ❌ Expone datos demás |
| **DTO + Mapper** | **13 ms** | **913 B** | ✅ Solo datos necesarios |

> **Impacto:** Una mejora del **23.5% en latencia** y una reducción del **73% en el peso del payload**. Eliminación total de exposición de datos sensibles.

---

## 🛠️ Tecnologías Utilizadas

* **Java 21** 
* **Spring Boot 3.x**
* **Spring Data JPA** (Hibernate)
* **H2 Database** (In-memory para pruebas rápidas)
* **Lombok** (Para un código más limpio con `@Builder` y `@RequiredArgsConstructor`)

---

## 🏗️ Arquitectura del Proyecto

El proyecto sigue una arquitectura por capas limpia:
1. **Controller:** Define los endpoints `/api/v1/orders/full` (Entity) y `/api/v1/orders/dto` (DTO).
2. **Service:** Lógica de negocio y orquestación.
3. **Mapper:** Clase utilitaria que transforma de forma estática las Entidades a DTOs usando el patrón **Builder**.
4. **Model:** Entidades JPA con relaciones configuradas.

---

## 🔐 Mejora en Seguridad

Al implementar el `OrderDTO`, evitamos filtrar información del objeto `User` (como el `password` o `username`) que normalmente se arrastraría al serializar la entidad `Client` asociada a la orden.

```java
public static OrderDTO toOrderDTO(Order entity) {
    return OrderDTO.builder()
            .id(entity.getId())
            .total(entity.getTotal())
            .date(entity.getDate().toString())
            .clientName(entity.getClient().getName()) 
            .build();
}
```

---

## 🚀 Cómo ejecutarlo

1. **Clona el repositorio:**
   `git clone git@github.com-ipdevspace:ipdevspace/dto-vs-entity-demo.git`

2. **Ejecuta con Maven:**
   `./mvnw spring-boot:run`

> La base de datos H2 se inicializa automáticamente con datos de prueba gracias a `DataInitializer`.

---

## 👨‍💻 Autor

Desarrollado por **Iván — IPDev Space**
