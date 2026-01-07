package org.example.controller;

import org.example.entity.Facture;
import org.example.service.IFactureService;

public class FactureControllerDouchette implements IFactureController{

	public IFactureService getFactureService() {
		return factureService;
	}

	public void setFactureService(IFactureService factureService) {
		this.factureService = factureService;
	}

	private IFactureService factureService;
	@Override
	public void createFacture() {
		System.out.println("Usage of a scanner ");

		Facture f = new Facture();
		f.setCustomerName("Customer from CHambouleTout");
		factureService.createFacture(f);

	}
}
