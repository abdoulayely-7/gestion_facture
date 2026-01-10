package org.example.service;

import org.example.entity.Facture;
import org.example.repository.IFactureRepository;

public class factureserviceNumber implements IFactureService{
    public IFactureRepository getFactureRepository() {
        return factureRepository;
    }

    public void setFactureRepository(IFactureRepository factureRepository) {
        this.factureRepository = factureRepository;
    }

    private static long numberOfFactures = 0L;
    private IFactureRepository factureRepository ;
    public  void createFacture(Facture facture) {
        facture.setNumber(String.valueOf(++numberOfFactures));
        factureRepository.create(facture);
    }
}
