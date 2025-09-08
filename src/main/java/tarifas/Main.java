package tarifas;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        CalculadoraTarifas calculadora = new CalculadoraTarifas();

        calculadora.agregarTramo(0, new BigDecimal("5.00"));     // hasta 999 kg
        calculadora.agregarTramo(1000, new BigDecimal("10.00")); // 1000 - 1999 kg
        calculadora.agregarTramo(2000, new BigDecimal("20.00")); // 2000 - 2999 kg
        calculadora.agregarTramo(3000, new BigDecimal("35.00")); // 3000+ kg

        calculadora.mostrarTramos();

        int[] pesos = {800, 1500, 2500, 3500};
        for (int peso : pesos) {
            System.out.println("Vehículo " + peso + " kg -> tarifa: $" + calculadora.calcularTarifa(peso));
        }
    }
}

