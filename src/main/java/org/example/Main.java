package org.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

       Scanner leerTeclado= new Scanner(System.in);
       String azul="\u001B[34m";
       String rojo="\u001B[31m";
        System.out.println(rojo+"***** Discoteca Perro Negro*****");
        System.out.println("Bienvenido:👩🏻‍");
        System.out.println("****************************");

        System.out.println(azul+"Gracias por visitar comensaremos la reserva:");
        System.out.println(azul+" Digita tu documento de identidad");
        String documento=leerTeclado.nextLine();

        System.out.println("digite año de nacimiento");
        Integer año=leerTeclado.nextInt();
        System.out.println("digite su mese de nacimiento");
        Integer mes=leerTeclado.nextInt();
        System.out.println("digite su dia de nacimiento");
        Integer dia=leerTeclado.nextInt();




        //Programando fechas:
        LocalDate fechaNacimiento=LocalDate.of(2024,02,23);
        LocalDate fechaHoy=LocalDate.now();
        Long dias =ChronoUnit.DAYS.between(fechaNacimiento,fechaHoy);
        Long meses =ChronoUnit.MONTHS.between(fechaNacimiento,fechaHoy);
        Long años =ChronoUnit.YEARS.between(fechaNacimiento,fechaHoy);

        System.out.println("Nacio en:"+fechaNacimiento);
        System.out.println("Hoy es:"+fechaHoy);
        System.out.println("En meses usted tiene:"+meses);
        System.out.println("En dias usted tiene:"+dias);
        System.out.println("En años usted tiene:"+años);


    }
}
