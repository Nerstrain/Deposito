package cuentas;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
public class Main {

    public static void main(String[] args) {

        CCuenta Cuenta1;
        double saldoActual;

        Cuenta1 = new CCuenta(
                "Antonio López",
                "1000-2365-85-1230456789",
                2500,
                0
        );

        saldoActual = Cuenta1.estado();

        System.out.println(
                "El saldo actual es " + saldoActual);


        operaciones(Cuenta1);

        saldoActual = Cuenta1.estado();

        System.out.println(
                "El saldo actual es " + saldoActual);
        
        System.out.println("Programa de gestión bancaria");
    }

    private static void operaciones(CCuenta Cuenta1) {
        // Operaciones de ingreso y retiro
        
        Cuenta1.retirar(2300);
        Cuenta1.ingresar(685);
        
    }
}