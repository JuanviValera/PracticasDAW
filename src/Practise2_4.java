
/* Exercici 4
En el departament de secretaria t'han demanat un programa per convertir notes numèriques en valoracions alfabètiques.
a) El programa llig una nota (0–10) i escriu la corresponent valoració:
    0–2: Molt deficient
    3–4: Insuficient
    5–6: Bé
    7–8: Notable
    9–10: Excel·lent
b) Si la nota està fora de l'interval 0–10, ha de mostrar "Error: nota invàlida".
c) Afig una felicitació addicional: si la qualificació és exactament 10, també mostrarà "Felicitats! Tens matrícula d'honor!". */
import java.util.Scanner;

public class Practise2_4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca la nota final del alumno: ");
        float grade = entrada.nextFloat();
        if (grade < 0 || grade > 10) {
            System.out.println("Error: introduzca una nota válida");
        } else if (grade <= 2) {
            System.out.println("La valoración final es: muy deficiente.");
        } else if (grade <= 4) {
            System.out.println("La valoración final es: insuficiente.");
        } else if (grade <= 6) {
            System.out.println("La valoración final es: buena.");
        } else if (grade <= 8) {
            System.out.println("La valoración final es: notable.");
        } else {
            System.out.println("La valoración final es: excelente.");
        }
        if (grade == 10) {
            System.out.println("¡Enhorabuena, tienes una matrícula de honor!");
            
        }

        entrada.close();
    }

}
