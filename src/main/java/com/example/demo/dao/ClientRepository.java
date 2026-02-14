package com.example.demo.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entities.Client;

@Repository
public interface ClientRepository extends CrudRepository<Client, String>, IClientRepository {
	
	@Override
	default Client addClient(Client client) {
		return save(client);
	}
}