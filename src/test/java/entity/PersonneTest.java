package entity;

import org.model.entity.Personne;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PersonneTest {

    private Personne personne;

    // Crée une classe concrète pour tester correctement equals et hashCode
    class PersonneConcrète extends Personne {
        public PersonneConcrète(String nom, String prenom, LocalDate dateDeNaissance, char sexe) {
            super(nom, prenom, dateDeNaissance, sexe);
        }
    }

    @BeforeEach
    void setUp() {
        // Crée une personne avec des données spécifiques
        personne = new PersonneConcrète("Doe", "John", LocalDate.of(1990, 1, 1), 'M');
    }

    @Test
    void testGetters() {
        // Teste les getters pour s'assurer qu'ils retournent les valeurs attendues
        assertEquals("Doe", personne.getNom());
        assertEquals("John", personne.getPrenom());
        assertEquals(LocalDate.of(1990, 1, 1), personne.getDateDeNaissance());
        assertEquals('M', personne.getSexe());
    }

    @Test
    void testSetters() {
        // Modifie les propriétés de la personne en utilisant les setters et vérifie les résultats
        personne.setNom("Smith");
        personne.setPrenom("Jane");
        personne.setDateDeNaissance(LocalDate.of(1992, 5, 15));
        personne.setSexe('F');

        assertEquals("Smith", personne.getNom());
        assertEquals("Jane", personne.getPrenom());
        assertEquals(LocalDate.of(1992, 5, 15), personne.getDateDeNaissance());
        assertEquals('F', personne.getSexe());
    }

    @Test
    void testToString() {
        // Vérifie que la méthode toString génère une chaîne de caractères attendue
        String expected = "Personne{nom='Doe', prenom='John', dateDeNaissance=1990-01-01, sexe=M}";
        assertEquals(expected, personne.toString());
    }

    @Test
    void testEqualsAndHashCode() {
        // Crée deux personnes identiques et une différente
        Personne samePersonne = new PersonneConcrète("Doe", "John", LocalDate.of(1990, 1, 1), 'M');
        Personne differentPersonne = new PersonneConcrète("Doe", "Jane", LocalDate.of(1992, 5, 15), 'F');

        // Teste l'égalité des objets
        assertEquals(personne, samePersonne);
        assertEquals(personne.hashCode(), samePersonne.hashCode());

        // Teste les objets différents
        assertNotEquals(personne, differentPersonne);
        assertNotEquals(personne.hashCode(), differentPersonne.hashCode());
    }
}
