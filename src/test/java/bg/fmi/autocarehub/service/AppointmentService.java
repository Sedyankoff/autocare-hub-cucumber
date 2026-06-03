package bg.fmi.autocarehub.service;

import bg.fmi.autocarehub.model.RepairRequest;
import bg.fmi.autocarehub.model.RepairRequestStatus;
import bg.fmi.autocarehub.model.Role;

import java.util.HashSet;
import java.util.Set;

public class AppointmentService {
    private final Set<String> occupiedSlots = new HashSet<>();

    public void planAppointment(Role role, RepairRequest request, String mechanicName, String date, String hour, String servicePlace) {
        if (role != Role.ADMINISTRATOR) {
            throw new IllegalArgumentException("Only administrator can plan appointment");
        }

        if (request.getStatus() != RepairRequestStatus.OFFER_ACCEPTED) {
            throw new IllegalArgumentException("Appointment can be planned only after accepted offer");
        }

        if (mechanicName == null || mechanicName.isBlank()) {
            throw new IllegalArgumentException("Mechanic is required");
        }

        if (date == null || date.isBlank() || hour == null || hour.isBlank()) {
            throw new IllegalArgumentException("Date and hour are required");
        }

        if (servicePlace == null || servicePlace.isBlank()) {
            throw new IllegalArgumentException("Service place is required");
        }

        String slotKey = mechanicName + "|" + date + "|" + hour;
        if (occupiedSlots.contains(slotKey)) {
            throw new IllegalArgumentException("Mechanic already has appointment in this time slot");
        }

        occupiedSlots.add(slotKey);
        request.setAssignedMechanic(mechanicName);
        request.setAppointmentDate(date);
        request.setAppointmentHour(hour);
        request.setStatus(RepairRequestStatus.PLANNED);
    }
}
