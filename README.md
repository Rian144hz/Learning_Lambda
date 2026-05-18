# As Três Engrenagens Principais & Aplicação Prática

No Java funcional, o pacote `java.util.function` se baseia em três pilares fundamentais. Veja a definição dos três juntos e como eles se aplicam diretamente na linha de produção da **Stream API**.

---

## 🛠️ 1. Os Três Pilares (Definição Lateral)

* **`Predicate<T>` (O Filtro):** Recebe um valor e avalia uma condição. Retorna estritamente um booleano (`true` ou `false`). É o método `.test()`.
* **`Function<T, R>` (O Transformador):** Recebe um valor do tipo `T` e transforma em um resultado do tipo `R`. É o método `.apply()`.
* **`Consumer<T>` (O Consumidor):** Recebe o valor, executa uma ação final com ele (como um print) e não retorna nada (`void`). É o método `.accept()`.

---

## 2. Como Aplicar Tudo Junto na Esteira (`Stream`)

Na **Stream API**, esses três pilares entram em ação de forma encadeada. O `Predicate` filtra, a `Function` transforma o que sobrou, e o `Consumer` finaliza e fecha a esteira:

```java
package application;

import java.util.Arrays;
import java.util.List;

public class TestEsteira {
    public static void main(String[] args) {
        // Dados brutos entrando na linha de produção
        List<Double> viagens = Arrays.asList(50.0, 120.0, 80.0, 300.0, 150.0);

        System.out.println("------ PROCESSANDO DADOS ------");

        viagens.stream()
            // 1. PREDICATE (Filtro): Só deixa passar KMs maiores que 100
            .filter(km -> km > 100) 
            
            // 2. FUNCTION (Transformador): Pega o número e converte em texto (Double -> String)
            .map(km -> "Rota longa detectada: " + km + " KM") 
            
            // 3. CONSUMER (Consumidor): Pega o texto e faz a ação final de printar (void)
            .forEach(rota -> System.out.println(rota)); 
    }
}

[ Dados Brutos ] -> [ 50.0, 120.0, 80.0, 300.0, 150.0 ]
                           |
     .filter(...)          -> PREDICATE  (Barra o 50.0 e o 80.0)
                           |
     .map(...)             -> FUNCTION   (Converte os números restantes em Strings)
                           |
     .forEach(...)         -> CONSUMER   (Printa na tela e FECHA a esteira)
