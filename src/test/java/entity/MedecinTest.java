package entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.model.entity.Medecin;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MedecinTest {

    private Medecin medecin;

    @BeforeEach
    void setUp() {
        medecin = new Medecin(
                "Dupont",
                "Jean",
                LocalDate.of(1980, 5, 15),
                'M',
                "123456",
                "Cardiologue",
                "Très expérimenté"
        );
    }

    @Test
    void testGetters() {
        // Vérifie que les getters retournent les bonnes valeurs
        assertEquals("Dupont", medecin.getNom());
        assertEquals("Jean", medecin.getPrenom());
        assertEquals(LocalDate.of(1980, 5, 15), medecin.getDateDeNaissance());
        assertEquals('M', medecin.getSexe());
        assertEquals("123456", medecin.getNrInami());
        assertEquals("Cardiologue", medecin.getSpecialite());
        assertEquals("Très expérimenté", medecin.getNotes());
    }

    @Test
    void testSetters() {
        // Modifie les attributs via les setters
        medecin.setNom("Smith");
        medecin.setPrenom("Jane");
        medecin.setDateDeNaissance(LocalDate.of(1992, 5, 15));
        medecin.setSexe('F');
        medecin.setNrInami("999999");
        medecin.setSpecialite("Dermatologue");
        medecin.setNotes("Nouvelle recrue");

        // Vérifie les nouvelles valeurs
        assertEquals("Smith", medecin.getNom());
        assertEquals("Jane", medecin.getPrenom());
        assertEquals(LocalDate.of(1992, 5, 15), medecin.getDateDeNaissance());
        assertEquals('F', medecin.getSexe());
        assertEquals("999999", medecin.getNrInami());
        assertEquals("Dermatologue", medecin.getSpecialite());
        assertEquals("Nouvelle recrue", medecin.getNotes());
    }

    @Test
    void testToString() {
        String expected = "Medecin{nrInami='123456', specialite='Cardiologue', notes='Très expérimenté'}";
        assertEquals(expected, medecin.toString());
    }

    @Test
    void testEqualsAndHashCode() {
        Medecin sameMedecin = new Medecin(
                "Dupont",
                "Jean",
                LocalDate.of(1980, 5, 15),
                'M',
                "123456",
                "Cardiologue",
                "Très expérimenté"
        );

        Medecin differentMedecin = new Medecin(
                "Smith",
                "Alice",
                LocalDate.of(1995, 8, 20),
                'F',
                "654321",
                "Pédiatre",
                "Nouvelle venue"
        );

        assertEquals(medecin, sameMedecin);
        assertEquals(medecin.hashCode(), sameMedecin.hashCode());
        assertNotEquals(medecin, differentMedecin);
    }
}
