package org.example.controller;

import org.example.entity.Facture;
import org.example.service.IFactureService;

import java.util.Scanner;

public class FactureControllerKeyboard implements IFactureController{

    private IFactureService factureService;

    public IFactureService getFactureService() {
        return factureService;
    }

    public void setFactureService(IFactureService factureService) {
        this.factureService = factureService;
    }

    public void createFacture() {
        System.out.println( "What is the custemer name ?" );
        Scanner sc = new Scanner(System.in);
        String customerName = sc.nextLine();
        Facture facture = new Facture();
        facture.setCustomerName(customerName);

        factureService.createFacture(facture);
    }
}
