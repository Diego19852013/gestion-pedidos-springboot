package com.diegoveliz.gestionpedidos.service;

import com.diegoveliz.gestionpedidos.exception.ClienteNotFoundException;
import com.diegoveliz.gestionpedidos.model.Cliente;
import com.diegoveliz.gestionpedidos.repository.ClienteRepository;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    public Cliente guardar(Cliente cliente){
        return clienteRepository.save(cliente);
    }

    public List<Cliente> obtenerTodos(){
        return clienteRepository.findAll();
    }

    public Cliente obtenerPorId(Long id){
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente  no encontrado con id: "));
    }

    public Cliente actualizar(Long id, Cliente clienteActualizado){
        Cliente cliente = obtenerPorId(id);

        cliente.setNombre(clienteActualizado.getNombre());
        cliente.setEmail(clienteActualizado.getEmail());

        return clienteRepository.save(cliente);
    }

    public void eliminar(Long id){
        Cliente cliente = obtenerPorId(id);
        clienteRepository.delete(cliente);
    }

}
