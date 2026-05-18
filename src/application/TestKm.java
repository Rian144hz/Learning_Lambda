package application;

import java.util.function.Predicate;

public class TestKm {
    public static void main(String[] args) {

           //predicate é uma função boleana, onde retorna true ou false, onde passamos uma condição, igualmente o if else.
            Predicate<Integer> rotaLonga = km -> km > 100;

                    //função principal é o teste(T t)
                    System.out.println(rotaLonga.test(50));
            System.out.println(rotaLonga.test(120));
        }
    }

