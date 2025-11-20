package com.example.td1_soap.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.td1_soap.model.Server;
import com.example.td1_soap.repository.ServerRepository;

@Service
public class ServerService {

    private final ServerRepository repository;

    public ServerService(ServerRepository repository) {
        this.repository = repository;
    }

    public Server createServer(Server server) {
        return repository.save(server);
    }

    public List<Server> listServers() {
        return repository.findAll();
    }

    public Server getServerStatus(Long id) {
        Optional<Server> s = repository.findById(id);
        return s.orElse(null);
    }

    public Server startServer(Long id) {
        Optional<Server> s = repository.findById(id);
        if (s.isPresent()) {
            Server server = s.get();
            server.setStatus(true);
            return repository.save(server);
        }
        return null;
    }

    public Server stopServer(Long id) {
        Optional<Server> s = repository.findById(id);
        if (s.isPresent()) {
            Server server = s.get();
            server.setStatus(false);
            return repository.save(server);
        }
        return null;
    }

    public boolean deleteServer(Long id) {
        Optional<Server> s = repository.findById(id);
        if (s.isPresent() && !s.get().getStatus()) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
