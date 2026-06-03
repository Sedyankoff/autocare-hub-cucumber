package bg.fmi.autocarehub.steps;

import bg.fmi.autocarehub.model.RepairRequest;
import bg.fmi.autocarehub.model.RepairRequestStatus;
import bg.fmi.autocarehub.model.Role;
import bg.fmi.autocarehub.service.AppointmentService;
import bg.fmi.autocarehub.service.OfferService;
import bg.fmi.autocarehub.service.RepairRequestService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class AppointmentPlanningSteps {
    private final RepairRequestService requestService = new RepairRequestService();
    private final OfferService offerService = new OfferService();
    private final AppointmentService appointmentService = new AppointmentService();

    private RepairRequest request;
    private Exception error;

    @Given("there is a repair request ready for planning")
    public void repairRequestReadyForPlanning() {
        request = requestService.createRequest(Role.CLIENT, "CA5555BB", "Engine warning light", "2026-06-15");
        offerService.createOffer(Role.MECHANIC, request, 180.00);
        offerService.acceptOffer(Role.CLIENT, request);
        error = null;
    }

    @Given("there is a repair request without accepted offer")
    public void repairRequestWithoutAcceptedOffer() {
        request = requestService.createRequest(Role.CLIENT, "CA5555BB", "Engine warning light", "2026-06-15");
        error = null;
    }

    @Given("mechanic {string} is already booked on {string} at {string}")
    public void mechanicAlreadyBooked(String mechanic, String date, String hour) {
        RepairRequest firstRequest = requestService.createRequest(Role.CLIENT, "CB7777CC", "Broken headlight", date);
        offerService.createOffer(Role.MECHANIC, firstRequest, 90.00);
        offerService.acceptOffer(Role.CLIENT, firstRequest);
        appointmentService.planAppointment(Role.ADMINISTRATOR, firstRequest, mechanic, date, hour, "Lift 1");
        error = null;
    }

    @When("the administrator plans appointment with mechanic {string} on {string} at {string} in {string}")
    public void administratorPlansAppointment(String mechanic, String date, String hour, String place) {
        try {
            appointmentService.planAppointment(Role.ADMINISTRATOR, request, mechanic, date, hour, place);
        } catch (Exception ex) {
            error = ex;
        }
    }

    @When("the mechanic plans appointment with mechanic {string} on {string} at {string} in {string}")
    public void mechanicPlansAppointment(String mechanic, String date, String hour, String place) {
        try {
            appointmentService.planAppointment(Role.MECHANIC, request, mechanic, date, hour, place);
        } catch (Exception ex) {
            error = ex;
        }
    }

    @Then("the appointment should be planned")
    public void appointmentShouldBePlanned() {
        assertNull(error);
        assertEquals(RepairRequestStatus.PLANNED, request.getStatus());
        assertNotNull(request.getAssignedMechanic());
        assertNotNull(request.getAppointmentDate());
        assertNotNull(request.getAppointmentHour());
    }

    @Then("the assigned mechanic should be {string}")
    public void assignedMechanicShouldBe(String mechanic) {
        assertEquals(mechanic, request.getAssignedMechanic());
    }

    @Then("the appointment operation should fail with message {string}")
    public void appointmentOperationShouldFail(String message) {
        assertNotNull(error);
        assertEquals(message, error.getMessage());
    }
}
