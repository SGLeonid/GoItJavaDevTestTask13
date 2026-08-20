package hibernatecrudservice;

import hibernatecrudservice.data.Client;
import hibernatecrudservice.data.Planet;
import hibernatecrudservice.data.Ticket;
import hibernatecrudservice.services.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        // Do database migrations

        try {
            DatabaseInitService.init();
        } catch (DatabaseException e) {
            LOGGER.severe(e.getMessage());
            return;
        }
        LOGGER.info("Migration complete");

        ClientCrudService clientService = new ClientCrudService();
        PlanetCrudService planetService = new PlanetCrudService();
        TicketCrudService ticketService = new TicketCrudService();

        // Test ClientCrudService

        try {
            // Create new client

            Client client = new Client();
            client.setName("TestClient2");
            long id = clientService.create(client);

            // Read client

            client = clientService.read(id);
            LOGGER.info("Created and read Client " + id + ": " + client);

            // Update client

            client.setName("TestClientUpdated");
            clientService.update(client);
            client = clientService.findByName("TestClientUpdated");
            LOGGER.info("Updated and read Client " + id + ": " + client);

            // Delete client

            clientService.delete(client);
            List<Client> clients = clientService.findAll();
            LOGGER.info("Clients after delete: " + clients);
        } catch (DatabaseException e) {
            LOGGER.severe(e.getMessage());
        }

        // Test PlanetCrudService

        try {
            // Create new planet

            Planet planet = new Planet("PROXIMA", "Proxima Centauri B");
            String planetId = planetService.create(planet);

            // Read planet

            planet = planetService.read(planetId);
            LOGGER.info("Created and read Planet " + planetId + ": " + planet);

            // Update planet

            planet.setName("Proxima Centauri B Updated");
            planetService.update(planet);
            planet = planetService.findByName("Proxima Centauri B Updated");
            LOGGER.info("Updated and read Planet " + planetId + ": " + planet);

            // Delete planet

            planetService.delete(planet);
            List<Planet> planets = planetService.findAll();
            LOGGER.info("Clients after delete: " + planets);
        } catch (DatabaseException e) {
            LOGGER.severe(e.getMessage());
        }

        // Test TicketCrudService

        try {
            // Create new ticket

            Ticket ticket = new Ticket();
            ticket.setCreatedAt(OffsetDateTime.now(ZoneId.of("UTC")));
            ticket.setClient(clientService.read(1L));
            ticket.setFromPlanet(planetService.read("S2398BC"));
            ticket.setToPlanet(planetService.read("K218B"));
            Long ticketId = ticketService.create(ticket);

            // Read ticket

            ticket = ticketService.read(ticketId);
            LOGGER.info("Created and read ticket " + ticketId + ": " + ticket);

            // Update ticket

            ticket.setToPlanet(planetService.read("GJ3378B"));
            ticketService.update(ticket);
            ticket = ticketService.read(ticketId);
            LOGGER.info("Updated and read ticket " + ticketId + ": " + ticket);

            // Delete ticket

            ticketService.delete(ticket);
            LOGGER.info("Tickets after delete: " + ticketService.findAll());

            // Find client tickets by ID
            OffsetDateTime timestamp = OffsetDateTime.parse("2079-09-10T11:51:55Z");
            LOGGER.info("Tickets of client 1: " + ticketService.findByClientId(1L));
            LOGGER.info("Tickets created at 2079-09-10T11:51:55Z: " + ticketService.findByCreatedAt(timestamp));
            LOGGER.info("Tickets from K218B: " + ticketService.findByFromPlanet("K218B"));
            LOGGER.info("Tickets to K218B: " + ticketService.findByToPlanet("K218B"));

        } catch (DatabaseException e) {
            LOGGER.severe(e.getMessage());
        }

        LOGGER.info("DONE");
    }
}
