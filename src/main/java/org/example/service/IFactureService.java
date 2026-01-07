package org.example.service;

import org.example.entity.Facture;
import org.example.repository.IFactureRepository;

public interface IFactureService {
    void createFacture(Facture facture) ;

    void setFactureRepository(IFactureRepository factureRepository);
}
