package bg.fmi.autocarehub.model;

public class RepairRequest {
    private final int id;
    private final String vehiclePlate;
    private final String description;
    private final String preferredDate;
    private RepairRequestStatus status;
    private String assignedMechanic;
    private String appointmentDate;
    private String appointmentHour;
    private double offerPrice;

    public RepairRequest(int id, String vehiclePlate, String description, String preferredDate) {
        this.id = id;
        this.vehiclePlate = vehiclePlate;
        this.description = description;
        this.preferredDate = preferredDate;
        this.status = RepairRequestStatus.NEW;
    }

    public int getId() {
        return id;
    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

    public String getDescription() {
        return description;
    }

    public String getPreferredDate() {
        return preferredDate;
    }

    public RepairRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RepairRequestStatus status) {
        this.status = status;
    }

    public String getAssignedMechanic() {
        return assignedMechanic;
    }

    public void setAssignedMechanic(String assignedMechanic) {
        this.assignedMechanic = assignedMechanic;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentHour() {
        return appointmentHour;
    }

    public void setAppointmentHour(String appointmentHour) {
        this.appointmentHour = appointmentHour;
    }

    public double getOfferPrice() {
        return offerPrice;
    }

    public void setOfferPrice(double offerPrice) {
        this.offerPrice = offerPrice;
    }
}
