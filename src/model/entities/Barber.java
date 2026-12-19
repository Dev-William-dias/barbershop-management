package model.entities;

import model.enums.BarberStatus;

public class Barber {
    
    private Long id;
    private String name;
    private String contact;
    private BarberStatus status;

    public Barber(Long id, String name, String contact, BarberStatus status) {
        this.id = id;
        this.name = name;
        this.contact = contact;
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

    public BarberStatus getStatus() {
        return status;
    }

    public void setStatus(BarberStatus status) {
        this.status = status;
    }
    
}
