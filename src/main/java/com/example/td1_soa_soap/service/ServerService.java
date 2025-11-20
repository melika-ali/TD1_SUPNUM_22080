package com.example.td1_soa_soap.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.td1_soa_soap.model.Server;
import com.example.td1_soa_soap.repository.ServerRepository;

@Service
public class ServerService {

    private final ServerRepository repository;

    public ServerService(ServerRepository repository) {
        this.repository = repository;
    }

    public Server createServer(Server server) {
        server.setStatus(false);
        return repository.save(server);
    }

    public List<Server> listServers() {
        return repository.findAll();
    }

    public Optional<Server> getServerById(Long id) {
        return repository.findById(id);
    }

    public Server renameServer(Long id, String newName) {
        Server server = repository.findById(id).orElseThrow(() -> new RuntimeException("Server not found"));
        server.setName(newName);
        return repository.save(server);
    }

    public Server startServer(Long id) {
        Server server = repository.findById(id).orElseThrow(() -> new RuntimeException("Server not found"));
        server.setStatus(true);
        return repository.save(server);
    }

    public Server stopServer(Long id) {
        Server server = repository.findById(id).orElseThrow(() -> new RuntimeException("Server not found"));
        server.setStatus(false);
        return repository.save(server);
    }

    public void deleteServer(Long id) {
        Server server = repository.findById(id).orElseThrow(() -> new RuntimeException("Server not found"));
        if (server.getStatus()) {
            throw new RuntimeException("Cannot delete a running server");
        }
        repository.delete(server);
    }
}
