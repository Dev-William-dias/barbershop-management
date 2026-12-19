package model.entities;

import java.util.Date;
import java.util.List;
import model.enums.PaymentMethod;

public class ServicePerformed {
    
    private Long clientId;
    private Long barberId;
    private List<Service> service;
    private Date dateOfService;
    private PaymentMethod method;

    public ServicePerformed(Long clientId, Long barberId, List<Service> service, Date dateOfService, PaymentMethod method) {
        this.clientId = clientId;
        this.barberId = barberId;
        this.service = service;
        this.dateOfService = dateOfService;
        this.method = method;
    }

    public List<Service> getService() {
        return service;
    }

    public void setService(List<Service> service) {
        this.service = service;
    }

    public Date getDateOfService() {
        return dateOfService;
    }

    public void setDateOfService(Date dateOfService) {
        this.dateOfService = dateOfService;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }
    
}
