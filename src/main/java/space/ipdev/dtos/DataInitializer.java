package space.ipdev.dtos;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import space.ipdev.dtos.model.Client;
import space.ipdev.dtos.model.Address;
import space.ipdev.dtos.model.Order;
import space.ipdev.dtos.model.User;
import space.ipdev.dtos.repository.ClientRepository;
import space.ipdev.dtos.repository.AddressRepository;
import space.ipdev.dtos.repository.OrderRepository;
import space.ipdev.dtos.repository.UserRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ClientRepository clientRepository;
    private final AddressRepository addressRepository;
    private final OrderRepository orderRepository;

    @Override
    public void run(String... args) throws Exception {
        // 1. Crear Usuario
        User user = new User();
        user.setUsername("ipdev");
        user.setPassword("esta contraseña es de prueba");
        userRepository.save(user);

        // 2. Crear Direcciones
        Address d1 = new Address(); d1.setStreet("Av. 1"); d1.setCity("Mexico");
        Address d2 = new Address(); d2.setStreet("Calle 5"); d2.setCity("Mexico");
        Address d3 = new Address(); d3.setStreet("Calle 4"); d3.setCity("Mexico");
        Address d4 = new Address(); d4.setStreet("Ave. 2"); d4.setCity("Mexico");
        addressRepository.saveAll(List.of(d1, d2, d3, d4));

        // 3. Crear Cliente y asociar
        Client client = new Client();
        client.setName("IPDev Space");
        client.setUser(user);
        client.setAddresses(List.of(d1, d2));
        clientRepository.save(client);

        // 4. Crear varios Pedidos para que se vea como una lista real
        for (int i = 1; i <= 10; i++) {
            Order p = new Order();
            BigDecimal total = BigDecimal.valueOf(150).multiply(BigDecimal.valueOf(i));
            p.setTotal(total);
            p.setDate(LocalDate.now().minusDays(i));
            p.setClient(client);
            orderRepository.save(p);
        }

        System.out.println("Base de datos H2 inicializada para IPDev Space");
    }
}
