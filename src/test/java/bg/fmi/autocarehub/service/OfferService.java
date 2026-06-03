package bg.fmi.autocarehub.service;

import bg.fmi.autocarehub.model.RepairRequest;
import bg.fmi.autocarehub.model.RepairRequestStatus;
import bg.fmi.autocarehub.model.Role;

public class OfferService {
    public void createOffer(Role role, RepairRequest request, double price) {
        if (role != Role.MECHANIC && role != Role.ADMINISTRATOR) {
            throw new IllegalArgumentException("Only mechanic or administrator can create offer");
        }

        if (request == null) {
            throw new IllegalArgumentException("Repair request is required");
        }

        if (price <= 0) {
            throw new IllegalArgumentException("Offer price must be positive");
        }

        if (request.getStatus() != RepairRequestStatus.NEW) {
            throw new IllegalArgumentException("Offer can be created only for new request");
        }

        request.setOfferPrice(price);
        request.setStatus(RepairRequestStatus.OFFER_CREATED);
    }

    public void acceptOffer(Role role, RepairRequest request) {
        if (role != Role.CLIENT) {
            throw new IllegalArgumentException("Only client can accept offer");
        }

        if (request.getStatus() != RepairRequestStatus.OFFER_CREATED) {
            throw new IllegalArgumentException("Only created offer can be accepted");
        }

        request.setStatus(RepairRequestStatus.OFFER_ACCEPTED);
    }

    public void rejectOffer(Role role, RepairRequest request) {
        if (role != Role.CLIENT) {
            throw new IllegalArgumentException("Only client can reject offer");
        }

        if (request.getStatus() != RepairRequestStatus.OFFER_CREATED) {
            throw new IllegalArgumentException("Only created offer can be rejected");
        }

        request.setStatus(RepairRequestStatus.OFFER_REJECTED);
    }
}
