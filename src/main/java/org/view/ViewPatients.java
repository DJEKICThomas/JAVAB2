package org.view;

import org.controller.Controller;
import org.model.entity.Patient;
import java.util.ArrayList;

public interface ViewPatients {
    Patient promptForPatient();
    Patient promptForUpdatePatient(Patient p);
    Patient promptForAddPatient();
    void showMessage(String message);
    void showErrorMessage(String message);
    void displayPatients(ArrayList<Patient> patients);

    void run();
    void setController(Controller c);
}
