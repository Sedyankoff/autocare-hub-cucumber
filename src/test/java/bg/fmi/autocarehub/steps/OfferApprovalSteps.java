package bg.fmi.autocarehub.steps;

import bg.fmi.autocarehub.model.RepairRequest;
import bg.fmi.autocarehub.model.RepairRequestStatus;
import bg.fmi.autocarehub.model.Role;
import bg.fmi.autocarehub.service.OfferService;
import bg.fmi.autocarehub.service.RepairRequestService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class OfferApprovalSteps {
    private final RepairRequestService requestService = new RepairRequestService();
    private final OfferService offerService = new OfferService();

    private RepairRequest request;
    private Exception error;

    @Given("there is a new repair request")
    public void thereIsANewRepairRequest() {
        request = requestService.createRequest(Role.CLIENT, "CA1234AA", "Noise from front suspension", "2026-06-10");
        error = null;
    }

    @Given("there is a repair request with created offer of {double} BGN")
    public void thereIsRepairRequestWithCreatedOffer(double price) {
        request = requestService.createRequest(Role.CLIENT, "CA1234AA", "Oil leak", "2026-06-10");
        offerService.createOffer(Role.MECHANIC, request, price);
        error = null;
    }

    @Given("there is a repair request with accepted offer")
    public void thereIsRepairRequestWithAcceptedOffer() {
        request = requestService.createRequest(Role.CLIENT, "CA1234AA", "Brake problem", "2026-06-10");
        offerService.createOffer(Role.MECHANIC, request, 260.00);
        offerService.acceptOffer(Role.CLIENT, request);
        error = null;
    }

    @When("a mechanic creates an offer with price {double} BGN")
    public void mechanicCreatesOffer(double price) {
        try {
            offerService.createOffer(Role.MECHANIC, request, price);
        } catch (Exception ex) {
            error = ex;
        }
    }

    @When("an administrator creates an offer with price {double} BGN")
    public void administratorCreatesOffer(double price) {
        try {
            offerService.createOffer(Role.ADMINISTRATOR, request, price);
        } catch (Exception ex) {
            error = ex;
        }
    }

    @When("a client creates an offer with price {double} BGN")
    public void clientCreatesOffer(double price) {
        try {
            offerService.createOffer(Role.CLIENT, request, price);
        } catch (Exception ex) {
            error = ex;
        }
    }

    @When("the client accepts the offer")
    public void clientAcceptsOffer() {
        try {
            offerService.acceptOffer(Role.CLIENT, request);
        } catch (Exception ex) {
            error = ex;
        }
    }

    @When("the client rejects the offer")
    public void clientRejectsOffer() {
        try {
            offerService.rejectOffer(Role.CLIENT, request);
        } catch (Exception ex) {
            error = ex;
        }
    }

    @When("a mechanic accepts the offer")
    public void mechanicAcceptsOffer() {
        try {
            offerService.acceptOffer(Role.MECHANIC, request);
        } catch (Exception ex) {
            error = ex;
        }
    }

    @Then("the offer price should be {double} BGN")
    public void offerPriceShouldBe(double price) {
        assertNull(error);
        assertEquals(price, request.getOfferPrice());
    }

    @Then("the offer status should be {string}")
    public void offerStatusShouldBe(String status) {
        assertEquals(RepairRequestStatus.valueOf(status), request.getStatus());
    }

    @Then("the offer operation should fail with message {string}")
    public void offerOperationShouldFail(String message) {
        assertNotNull(error);
        assertEquals(message, error.getMessage());
    }
}
