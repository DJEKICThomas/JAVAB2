package entity;

import org.model.entity.Patient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.model.entity.PatientException;

import java.time.LocalDate;


import static org.junit.jupiter.api.Assertions.*;

class PatientTest {

    private Patient patient;

    @BeforeEach
    void setUp() throws PatientException {
        patient = new Patient("123456789", "Doe", "John", LocalDate.of(1990, 5, 10), 'M', "Allergique au pollen");
    }

    @Test
    void testGetters() {
        assertEquals("123456789", patient.getNrSis());
        assertEquals("Doe", patient.getNom());
        assertEquals("John", patient.getPrenom());
        assertEquals(LocalDate.of(1990, 5, 10), patient.getDateDeNaissance());
        assertEquals('M', patient.getSexe());
        assertEquals("Allergique au pollen", patient.getNote());
    }

    @Test
    void testSetters() {
        patient.setNrSis("123456789");
        patient.setNom("Doe");
        patient.setPrenom("John");
        patient.setDateDeNaissance(LocalDate.of(1990, 5, 10));
        patient.setSexe('M');
        patient.setNote("Allergique au pollen");

        assertEquals("123456789", patient.getNrSis());
        assertEquals("Doe", patient.getNom());
        assertEquals("John", patient.getPrenom());
        assertEquals(LocalDate.of(1990, 5, 10), patient.getDateDeNaissance());
        assertEquals('M', patient.getSexe());
        assertEquals("Allergique au pollen", patient.getNote());
    }

    @Test
    void testToString() {
        String expected = "Personne{nom='Doe', prenom='John', dateDeNaissance=1990-05-10, sexe=M}, nrSis='123456789', note='Allergique au pollen'";
        assertEquals(expected, patient.toString());
    }


    @Test
    void testEqualsAndHashCode() throws PatientException {
        Patient samePatient = new Patient("123456789", "Doe", "John", LocalDate.of(1990, 5, 10),'M', "Allergique au pollen");
        Patient differentPatient = new Patient("123456789", "Poof", "John", LocalDate.of(1990, 5, 10),'M', "Allergique au pollen");

        assertEquals(patient, samePatient);
        assertEquals(patient.hashCode(), samePatient.hashCode());

        assertNotEquals(patient, differentPatient);
    }
}

