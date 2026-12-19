package model.entities;

import java.time.LocalDateTime;
import java.util.List;

public class Scheduling {
    
    private Integer id;
    private Long clientId;
    private String clientName;
    private Barber barber;
    private List<Service> serviceList;
    private LocalDateTime dateTime;

    public Scheduling(String clientName, Barber barber, List<Service> serviceList, LocalDateTime dateTime) {
        this.clientName = clientName;
        this.barber = barber;
        this.serviceList = serviceList;
        this.dateTime = dateTime;
    }

    public Integer getId() {
        return id;
    }
    
    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public Barber getBarber() {
        return barber;
    }

    public void setBarber(Barber barber) {
        this.barber = barber;
    }

    public List<Service> getServiceList() {
        return serviceList;
    }

    public void setServiceList(List<Service> serviceList) {
        this.serviceList = serviceList;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
    
}
