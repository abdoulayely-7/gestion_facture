package org.example;

import org.example.controller.FactureControllerKeyboard;
import org.example.controller.FactureControllerDouchette;
import org.example.controller.FactureControllerWeb;
import org.example.controller.IFactureController;
import org.example.repository.FactureRepositoryMemory;
import org.example.repository.IFactureRepository;
import org.example.service.IFactureService;
import org.example.service.factureserviceNumber;
import org.example.service.FactureServicePrefix;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args )
    {


        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        IFactureController factureController = context.getBean(IFactureController.class);

        factureController.createFacture();
    }

}
