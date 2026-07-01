package org.model;

import org.model.entity.Patient;
import java.util.ArrayList;

public interface DataAccessLayer {

    int addPatient(Patient patient); // retourne un code de succès

    boolean updatePatient(Patient patient);

    boolean deletePatient(Patient p); // supprime un patient

    ArrayList<Patient> getList(); // renvoie une copie des patients

    void load(String filePath);

    void save(String filePath);




    Patient getPatientByNrSis(String NrSis); // rechercher par numéro SIS
}
