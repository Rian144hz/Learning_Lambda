# Learning Lambda & Java Stream API

Repositório dedicado ao estudo e consolidação dos pilares da **Programação Funcional** no Java. Aqui estão contidos os testes práticos desenvolvidos para compreender o funcionamento das **Expressões Lambda**, das **Interfaces Funcionais (`Predicate`, `Function`, `Consumer`)** e da esteira de processamento de dados **`Stream API`**.

---

## As Três Engrenagens Principais

O Java moderno se apoia em três interfaces funcionais nativas (pacote `java.util.function`) para operar dentro dos fluxos de dados. Cada uma possui um papel cirúrgico:

### 1. Predicate (O Filtro/Sensor)
* **O que faz:** Recebe um valor, avalia uma condição e retorna estritamente um booleano (`true` ou `false`). Funciona como um `if/else` encapsulado.
* **Método principal:** `.test(T t)`
* **Onde roda no Stream:** Dentro do método `.filter()`.

  ```java
// Exemplo prático de validação de placas desenvolvido nos testes:
Predicate<String> placa = p -> p.startsWith("P");
System.out.println(placa.test("ABC-1234")); // Retorna false
System.out.println(placa.test("PBC-1234")); // Retorna true

  ### 1. Function (O Transformador/mapador)
* **O que faz:** Recebe um valor(t), e transforma em um (r)
* **Método principal:** `.apply(t)
* **Onde roda no Stream:** Dentro do método `.map()`.




