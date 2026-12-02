package com.supptic.spamguard.network;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import static org.junit.Assert.*;

@RunWith(JUnit4.class)
public class ModeleRepositoryTest {

    private ModeleRepository repository;

    @Before
    public void setUp() {
        repository = new ModeleRepository();
    }

    @Test
    public void testRepositoryNotNull() {
        assertNotNull(repository);
    }

    @Test
    public void testModeleMetriquesDefaultValues() {
        ModeleMetriques metriques = new ModeleMetriques();
        // Vérifier que l'objet se crée sans erreur (les getters retournent les valeurs par défaut)
        assertNotNull(metriques.getAlgorithme());
        assertNotNull(metriques.getDateEntrainement());
    }
}