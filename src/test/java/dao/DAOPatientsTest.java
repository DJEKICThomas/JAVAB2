package org.model.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.model.entity.Patient;
import org.model.entity.PatientException;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class DAOPatientsTest {
    private DAOPatients dao;
    private Patient patient1, patient2;

    @BeforeEach
    void setUp() throws PatientException {
        dao = new DAOPatients();
        patient1 = new Patient("123456", "Dupont", "Jean", LocalDate.of(1980, 1, 1), 'M', "Note1");
        patient2 = new Patient("654321", "Durand", "Marie", LocalDate.of(1990, 2, 2), 'F', "Note2");
    }

    @Test
    void testAddPatient() {
        assertEquals(1, dao.addPatient(patient1));
        assertEquals(1, dao.getList().size());
    }

    @Test
    void testUpdatePatient() throws PatientException {
        dao.addPatient(patient1);
        Patient updated = new Patient("123456", "Dupont", "Jean-Pierre", LocalDate.of(1980, 1, 1), 'M', "Note modifiée");
        assertTrue(dao.updatePatient(updated));
        assertEquals("Jean-Pierre", dao.getPatientByNrSis("123456").getPrenom());
    }

    @Test
    void testDeletePatient() {
        dao.addPatient(patient1);
        assertTrue(dao.deletePatient(patient1));
        assertTrue(dao.getList().isEmpty());
    }

    @Test
    void testSaveAndLoad() {
        dao.addPatient(patient1);
        dao.save("testPatients.bin");

        DAOPatients dao2 = new DAOPatients();
        dao2.load("testPatients.bin");
        assertEquals(1, dao2.getList().size());
        assertEquals("Dupont", dao2.getList().get(0).getNom());
    }
}
