package model.entities;

public class Service {
    
    private Long id;
    private String serviceName;
    private Double serviceValeu;
    private Integer serviceDuration;

    public Service(Long id, String serviceName, Double serviceValeu, Integer serviceDuration) {
        this.id = id;
        this.serviceName = serviceName;
        this.serviceValeu = serviceValeu;
        this.serviceDuration = serviceDuration;
    }

    public Long getId() {
        return id;
    }
    
    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public Double getServiceValeu() {
        return serviceValeu;
    }

    public void setServiceValeu(Double serviceValeu) {
        this.serviceValeu = serviceValeu;
    }

    public Integer getServiceDuration() {
        return serviceDuration;
    }

    public void setServiceDuration(Integer serviceDuration) {
        this.serviceDuration = serviceDuration;
    }
    
}
