package gestCltient.backEnd.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import gestCltient.backEnd.exception.ClientNotFoundException;
import gestCltient.backEnd.model.Client;
import gestCltient.backEnd.service.ClientService;

import java.util.List;

@RestController

public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping("/client")
    public Client newClient(@RequestBody Client newClient) {
        return clientService.save(newClient);
    }

    @GetMapping("/clients")
    public List<Client> getAllClients() {
        return clientService.findAll();
    }

    @GetMapping("/clients/{id}")
    public Client getClientById(@PathVariable Long id) {
        return clientService.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));
    }

    @PutMapping("/client/{id}")
    public Client updateClient(@RequestBody Client newClient, @PathVariable Long id) {
        return clientService.findById(id)
                .map(client -> {
                    client.setNom(newClient.getNom());
                    client.setAdresse(newClient.getAdresse());
                    client.setNumTel(newClient.getNumTel());
                    return clientService.save(client);
                }).orElseThrow(() -> new ClientNotFoundException(id));
    }

    @DeleteMapping("/client/{id}")
    public String deleteClient(@PathVariable Long id) {
        if (clientService.findById(id).isEmpty()) {
            throw new ClientNotFoundException(id);
        }
        clientService.deleteById(id);
        return "Client with id " + id + " has been deleted successfully.";
    }
}
