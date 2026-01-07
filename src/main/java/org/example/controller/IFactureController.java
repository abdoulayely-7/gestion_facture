package org.example.controller;

import org.example.service.IFactureService;

public interface IFactureController {
    void createFacture();
    void setFactureService(IFactureService factureService);


}
