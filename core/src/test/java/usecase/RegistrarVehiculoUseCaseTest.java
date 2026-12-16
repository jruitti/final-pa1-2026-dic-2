package usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.RegistrarVehiculoRepository;
import vehiculo.usecase.RegistrarVehiculoUseCase;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RegistrarVehiculoUseCaseTest {

    @Mock
    private RegistrarVehiculoRepository registrarVehiculoRepository;

    @InjectMocks
    private RegistrarVehiculoUseCase registrarVehiculoUseCase;

    @Test
    void registrar_DeberiaRegistrarVehiculoCuandoPatenteNoExiste() {
        Vehiculo vehiculo = Vehiculo.factory(
                "ABC123",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.PICKUP,
                70000
        );

        when(registrarVehiculoRepository.existsByPatente("ABC123")).thenReturn(false);
        when(registrarVehiculoRepository.guardar(any(Vehiculo.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Vehiculo resultado = registrarVehiculoUseCase.registrar(vehiculo);

        assertNotNull(resultado);
        assertEquals("ABC123", resultado.getPatente());
        verify(registrarVehiculoRepository, times(1)).existsByPatente("ABC123");
        verify(registrarVehiculoRepository, times(1)).guardar(vehiculo);
    }

    // TODO: Agregar test para el caso de patente duplicada (VehiculoDuplicadoException)
    // y crear las clases de test para ListarVehiculosUseCase y BuscarVehiculoPorPatenteUseCase.
}
