package bg.fmi.autocarehub.service;

import bg.fmi.autocarehub.model.RepairRequest;
import bg.fmi.autocarehub.model.Role;

import java.util.ArrayList;
import java.util.List;

public class RepairRequestService {
    private final List<RepairRequest> requests = new ArrayList<>();
    private int nextId = 1;

    public RepairRequest createRequest(Role role, String vehiclePlate, String description, String preferredDate) {
        if (role != Role.CLIENT && role != Role.ADMINISTRATOR) {
            throw new IllegalArgumentException("Only client or administrator can create repair request");
        }

        if (vehiclePlate == null || vehiclePlate.isBlank()) {
            throw new IllegalArgumentException("Vehicle plate is required");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Problem description is required");
        }

        if (preferredDate == null || preferredDate.isBlank()) {
            throw new IllegalArgumentException("Preferred date is required");
        }

        RepairRequest request = new RepairRequest(nextId++, vehiclePlate, description, preferredDate);
        requests.add(request);
        return request;
    }

    public RepairRequest findById(int id) {
        return requests.stream()
                .filter(request -> request.getId() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Repair request not found"));
    }

    public int count() {
        return requests.size();
    }
}
