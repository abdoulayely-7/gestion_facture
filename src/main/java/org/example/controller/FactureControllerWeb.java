package org.example.controller;

import org.example.entity.Facture;
import org.example.service.IFactureService;

public class FactureControllerWeb implements IFactureController {

    private IFactureService factureService;

    public IFactureService getFactureService() {
        return factureService;
    }

    public void setFactureService(IFactureService factureService) {
        this.factureService = factureService;
    }

    public void createFacture() {

        String customerName = "TOTO";
        Facture facture = new Facture();
        facture.setCustomerName(customerName);

        factureService.createFacture(facture);
    }
}
