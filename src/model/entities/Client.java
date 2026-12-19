package model.entities;

import model.enums.ClientStatus;

public class Client {
    
    private Long id;
    private String name;
    private String contact;
    private String observation;
    private ClientStatus status;

    public Client(Long id, String name, String contact, String observation, ClientStatus status) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.observation = observation;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public ClientStatus getStatus() {
        return status;
    }

    public void setStatus(ClientStatus status) {
        this.status = status;
    }
    
}
