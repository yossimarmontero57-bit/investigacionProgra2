# Investigacion: Pruebas unitarias en Spring Boot utilizando Mockito

Universidad de Costa Rica  
Sede Regional del Pacifico  
TM-3100 Programacion  
I Semestre, 2026

## Objetivo

Comprender los fundamentos, importancia y aplicacion de las pruebas unitarias en aplicaciones Spring Boot, utilizando JUnit 5 y Mockito para verificar componentes de negocio de forma aislada antes del despliegue.

## Concepto de pruebas unitarias

Una prueba unitaria valida una unidad pequena del sistema, normalmente un metodo o clase, de forma aislada. En una API REST con Spring Boot, una prueba unitaria de servicio comprueba que la logica de negocio responde correctamente sin depender de una base de datos real, red, archivos u otros sistemas externos.

En este proyecto se probo la capa de servicio `UserService`, simulando `UserRepository` con Mockito. Asi se valida la logica del servicio sin conectarse a MySQL.

## Diferencias entre tipos de pruebas

Prueba unitaria:
Valida una clase o metodo aislado. Normalmente no usa dependencias reales, sino mocks. Ejemplo: probar `UserService.saveUser()` con `UserRepository` simulado.

Prueba de integracion:
Valida la comunicacion entre varias capas. Puede usar una base de datos de prueba o el contexto de Spring. Ejemplo: levantar Spring Boot con H2 y comprobar que el contexto carga.

Prueba funcional:
Valida un flujo completo desde la perspectiva del usuario o API. Normalmente usa dependencias reales o un entorno muy parecido al real. Ejemplo: enviar una peticion HTTP real a `/api/user/save`.

## Importancia de las pruebas automatizadas

Las pruebas automatizadas ayudan a detectar errores temprano, reducen regresiones cuando se modifica el codigo y aumentan la confianza al entregar software. En desarrollo profesional tambien documentan el comportamiento esperado del sistema, porque cada prueba describe un escenario concreto: exito, error, validacion o excepcion.

## Introduccion a JUnit 5

JUnit 5 es el framework usado para definir y ejecutar pruebas en Java moderno. En este proyecto se usa con Spring Boot mediante `spring-boot-starter-test`.

Elementos usados:

- `@Test`: marca un metodo como caso de prueba.
- `@BeforeEach`: ejecuta preparacion antes de cada prueba.
- `assertNotNull`, `assertNull`, `assertEquals`: verifican resultados esperados.
- `assertThrows`: valida que una operacion lance una excepcion esperada.

## Introduccion a Mockito

Mockito permite crear objetos simulados para reemplazar dependencias reales. En una prueba unitaria de servicio, el repositorio se simula para definir respuestas controladas y verificar interacciones.

Anotaciones usadas:

- `@ExtendWith(MockitoExtension.class)`: habilita Mockito en JUnit 5.
- `@Mock`: crea una dependencia simulada, en este caso `UserRepository`.
- `@InjectMocks`: crea el servicio real e inyecta los mocks necesarios.

Metodos usados:

- `when(...)`: define una llamada esperada al mock.
- `thenReturn(...)`: devuelve un resultado simulado.
- `thenThrow(...)`: lanza una excepcion simulada.
- `verify(...)`: comprueba que un metodo del mock fue invocado.
- `never()`: comprueba que una llamada no ocurrio.

## Buenas practicas para pruebas unitarias

- Probar un comportamiento por caso de prueba.
- Usar nombres descriptivos que expliquen escenario y resultado.
- No depender de bases de datos reales en pruebas unitarias.
- Preparar datos de prueba en `@BeforeEach`.
- Verificar tanto el resultado como las interacciones importantes con `verify()`.
- Incluir escenarios exitosos, fallidos y excepcionales.
- Mantener las pruebas simples y legibles.

## Beneficios y limitaciones de Mockito

Beneficios:

- Permite aislar la logica de negocio.
- Evita conexiones reales a base de datos durante pruebas unitarias.
- Facilita simular errores dificiles de reproducir.
- Hace posible verificar si una dependencia fue llamada correctamente.

Limitaciones:

- No valida que la consulta real del repositorio funcione contra la base de datos.
- Un exceso de mocks puede ocultar problemas de integracion.
- Requiere que las pruebas se mantengan alineadas con el comportamiento real esperado.

## Desarrollo practico aplicado

Modulo seleccionado: Usuarios.  
Capa probada: Servicio.  
Clase probada: `src/test/java/ucr/ac/cr/creativeSpace/UserServiceTest.java`.  
Dependencia simulada: `UserRepository`.

### Preparacion de Mockito

```java
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setup() {
        user = new User();
        user.setId(1);
        user.setName("Josimar");
        user.setEmail("joss@gmail.com");
        user.setPassword("123");
        user.setRol("ADMIN");
    }
}
```

Este bloque prepara un repositorio falso y un servicio real. Antes de cada prueba se crea un usuario base para evitar duplicar configuracion.

### Escenario exitoso

```java
@Test
void saveUser_WhenUserDoesNotExist_ReturnUserDTO() {
    when(userRepository.findById(1)).thenReturn(Optional.empty());
    when(userRepository.save(user)).thenReturn(user);

    UserDTO resultado = userService.saveUser(user);

    assertNotNull(resultado);
    assertEquals("Josimar", resultado.getName());
    verify(userRepository).findById(1);
    verify(userRepository).save(user);
}
```

La prueba simula que el usuario no existe, luego comprueba que el servicio devuelve un `UserDTO` y que el repositorio fue consultado y usado para guardar.

### Escenario de error controlado

```java
@Test
void saveUser_WhenUserAlreadyExists_ReturnNull() {
    when(userRepository.findById(1)).thenReturn(Optional.of(user));

    UserDTO resultado = userService.saveUser(user);

    assertNull(resultado);
    verify(userRepository).findById(1);
    verify(userRepository, never()).save(any(User.class));
}
```

La prueba simula que el usuario ya existe. El servicio devuelve `null` y se verifica que `save()` nunca se invoca.

### Escenario de excepcion

```java
@Test
void saveUser_WhenRepositoryThrowsException_PropagateException() {
    when(userRepository.findById(1)).thenReturn(Optional.empty());
    when(userRepository.save(user)).thenThrow(new RuntimeException("Error al guardar usuario"));

    RuntimeException exception = assertThrows(RuntimeException.class,
            () -> userService.saveUser(user));

    assertEquals("Error al guardar usuario", exception.getMessage());
    verify(userRepository).findById(1);
    verify(userRepository).save(user);
}
```

La prueba usa `thenThrow()` para simular un fallo del repositorio y valida que el servicio propague la excepcion.

## Correcciones aplicadas al proyecto

- `UserService.findByIdUser()` ahora retorna el DTO encontrado.
- `UserService.getById()` ya no lanza excepcion cuando el usuario no existe.
- `UserService.editUser()` conserva el `id` de la ruta al actualizar.
- `CreativeSpaceService.save()` acepta entidades nuevas con `id` nulo.
- `CreativeSpaceService.toDTO()` maneja valores nulos.
- `Reservation` ahora relaciona reservas con usuarios mediante `user_id`.
- `UserController` tiene mapping para editar y eliminar usuarios.
- `SpaceController` asigna el `id` de ruta antes de actualizar.
- Se agrego H2 para ejecutar pruebas sin MySQL real.
- Se reparo `mvnw.cmd` para no fallar al revisar la carpeta `.m2`.

## Evidencia de ejecucion

Comando usado:

```bash
mvn test
```

Resultado obtenido:

```text
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Tambien se verifico el arranque de Spring Boot con perfil de prueba:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=test -Dspring-boot.run.useTestClasspath=true
```

El proceso `CreativeSpaceApplication` quedo corriendo con el perfil `test`, usando H2 en memoria.

## Enlace al repositorio

Pendiente de completar despues de subir el proyecto a GitHub:

```text
https://github.com/usuario/repositorio
```

## Guion breve para video de 5 a 10 minutos

1. Presentar el objetivo: pruebas unitarias en Spring Boot usando Mockito.
2. Explicar diferencia entre pruebas unitarias, integracion y funcionales.
3. Mostrar `UserService` como clase probada.
4. Mostrar `UserServiceTest` y explicar `@Mock`, `@InjectMocks`, `@BeforeEach` y `@Test`.
5. Ejecutar `mvn test`.
6. Mostrar el resultado exitoso.
7. Explicar el escenario exitoso, el escenario donde el usuario ya existe y el escenario con excepcion.
8. Cerrar con beneficios y limitaciones de Mockito.

## Conclusion

Las pruebas unitarias permiten validar la logica de negocio de forma rapida y aislada. En este proyecto, Mockito permitio simular el repositorio de usuarios y JUnit 5 permitio validar resultados exitosos, errores controlados y excepciones. Esto mejora la confiabilidad del codigo antes de probar integraciones con base de datos o endpoints reales.
