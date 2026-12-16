package model;

import org.junit.jupiter.api.Test;
import vehiculo.exception.PatenteFormatoInvalidoException;
import vehiculo.exception.PatenteNulaException;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class VehiculoUnitTest {

    @Test
    void factory_DeberiaCrearVehiculoCorrectamente() {
        LocalDate fechaIngreso = LocalDate.of(2025, 5, 10);

        Vehiculo vehiculo = Vehiculo.factory(
                "ABC123",
                "Toyota",
                fechaIngreso,
                TipoVehiculo.PICKUP,
                70000
        );

        assertNotNull(vehiculo);
        assertNotNull(vehiculo.getId());
        assertEquals("ABC123", vehiculo.getPatente());
        assertEquals("Toyota", vehiculo.getMarca());
        assertEquals(fechaIngreso, vehiculo.getFechaIngreso());
        assertEquals(TipoVehiculo.PICKUP, vehiculo.getTipo());
        assertEquals(70000, vehiculo.getTarifaDiaria());
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoPatenteEsNula() {
        assertThrows(
                PatenteNulaException.class,
                () -> Vehiculo.factory(
                        null,
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.PICKUP,
                        70000
                )
        );
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoPatenteTieneFormatoInvalido() {
        assertThrows(
                PatenteFormatoInvalidoException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.PICKUP,
                        70000
                )
        );
    }

    // TODO: Agregar tests para cubrir el resto de las restricciones del enunciado:
    // - reconstruir con id nulo
    // - patente vacía / en blanco
    // - marca nula / vacía / longitud menor a 2 caracteres
    // - fecha de ingreso nula / posterior a la actual
    // - tipo de vehículo nulo
    // - tarifa diaria <= 0 y mínimos según tipo (SEDAN: 35000, SUV: 50000, PICKUP: 65000)
}
