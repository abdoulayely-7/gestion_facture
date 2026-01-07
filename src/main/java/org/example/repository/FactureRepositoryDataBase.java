package org.example.repository;

import org.example.entity.Facture;

import java.util.ArrayList;
import java.util.List;

public class FactureRepositoryDataBase implements IFactureRepository{
    private static List<Facture> factures = new ArrayList<>();
    public void create(Facture facture) {
        factures.add(facture);
        System.out.println("Facture with number " + facture.getNumber() + " saved for " + facture.getCustomerName() +".");
    }
}
