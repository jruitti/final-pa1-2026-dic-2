package ar.edu.undec.adapter.factory;

import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.IntStream;

public class FactoryVehiculoAdapter {

    private FactoryVehiculoAdapter() {
    }

    public static VehiculoEntity sampleEntity(int index) {
        return new VehiculoEntity(
                UUID.randomUUID(),
                String.format("ABC%03d", 100 + index),
                "Toyota",
                LocalDate.of(2025, 3, 15),
                TipoVehiculo.PICKUP,
                70000
        );
    }

    public static List<VehiculoEntity> sampleManyEntity(int cantidad) {
        return IntStream.range(0, cantidad)
                .mapToObj(FactoryVehiculoAdapter::sampleEntity)
                .toList();
    }

    public static VehiculoDTO sampleDTO(int index) {
        return new VehiculoDTO(
                UUID.randomUUID(),
                String.format("ABC%03d", 100 + index),
                "Toyota",
                LocalDate.of(2025, 3, 15),
                TipoVehiculo.PICKUP,
                70000
        );
    }

    public static Vehiculo sampleCore(int index) {
        return Vehiculo.factory(
                String.format("ABC%03d", 100 + index),
                "Toyota",
                LocalDate.of(2025, 3, 15),
                TipoVehiculo.PICKUP,
                70000
        );
    }

    public static List<Vehiculo> sampleManyCore(int cantidad) {
        return IntStream.range(0, cantidad)
                .mapToObj(FactoryVehiculoAdapter::sampleCore)
                .toList();
    }
}
