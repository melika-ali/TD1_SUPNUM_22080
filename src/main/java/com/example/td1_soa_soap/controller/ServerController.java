package com.example.td1_soa_soap.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.td1_soa_soap.model.Server;
import com.example.td1_soa_soap.service.ServerService;

@RestController
@RequestMapping("/api/servers")
public class ServerController {

    private final ServerService service;

    public ServerController(ServerService service) {
        this.service = service;
    }

    @PostMapping
    public Server createServer(@RequestBody Server server) {
        return service.createServer(server);
    }

    @GetMapping
    public List<Server> listServers() {
        return service.listServers();
    }

    @GetMapping("/{id}/status")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable Long id) {
        return service.getServerById(id)
                .map(server -> ResponseEntity.ok(server.getStatus()))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/rename")
    public Server renameServer(@PathVariable Long id, @RequestParam String name) {
        return service.renameServer(id, name);
    }

    @PutMapping("/{id}/start")
    public Server startServer(@PathVariable Long id) {
        return service.startServer(id);
    }

    @PutMapping("/{id}/stop")
    public Server stopServer(@PathVariable Long id) {
        return service.stopServer(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteServer(@PathVariable Long id) {
        try {
            service.deleteServer(id);
            return ResponseEntity.ok("Server deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
