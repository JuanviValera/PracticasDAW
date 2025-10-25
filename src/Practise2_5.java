/* 
a) Escriu un programa que llig les hores treballades i la tarifa per hora, i calcule el salari brut (sense hores extres).
b) Amplia-lo perquè les hores que passen de 35 es paguen a 1,5 × tarifa.
c) Afig-hi el càlcul d'impostos segons trams:
    Primers 500 €: 0 %
    Següents 400 €: 25 %
    Resta: 45 %
d) Finalment, imprimeix nom, salari brut, total d'impostos i salari net, amb missatges clars. */

import java.util.Scanner;

public class Practise2_5 {
    public static void main (String[] args){
        System.out.println("Introduzca el número de horas trabajadas:");
        Scanner entry = new Scanner(System.in);
        int hours = entry.nextInt();
        System.out.println("Introduzca la tarifa por hora:");
        Scanner entry2 = new Scanner(System.in);
        int fee = entry2.nextInt();

        System.out.println("Se han trabajado " + hours +" horas con una tarifa de " + fee + " euros la hora");

        int salary = (hours * fee);
        double hoursPlus = (salary * 1.5);
        double salaryPlus1
        
        if (hours > 35){
            System.out.println("El salario bruto es de " + hoursPlus + " euros");
        } else {
        System.out.println("El salario bruto es de " + salary + " euros");
        }


        


    }

}
