package org.example.service;

import org.example.entity.Facture;
import org.example.repository.IFactureRepository;

public class FactureServicePrefix implements IFactureService {

    private static long numberOfFactures = 112L;

    public IFactureRepository getFactureRepository() {
        return factureRepository;
    }

    public void setFactureRepository(IFactureRepository factureRepository) {
        this.factureRepository = factureRepository;
    }

    private IFactureRepository factureRepository ;
    public  void createFacture(Facture facture) {
        facture.setNumber(String.valueOf("INV_"+( ++numberOfFactures)));
        factureRepository.create(facture);
    }
}
