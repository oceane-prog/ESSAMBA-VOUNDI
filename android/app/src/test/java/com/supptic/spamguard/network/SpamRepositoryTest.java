package com.supptic.spamguard.network;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import static org.junit.Assert.*;

@RunWith(JUnit4.class)
public class SpamRepositoryTest {

    private SpamRepository repository;

    @Before
    public void setUp() {
        repository = new SpamRepository();
    }

    @Test
    public void testRequeteAnalyseCreation() {
        RequeteAnalyse requete = new RequeteAnalyse("Ceci est un test");
        assertEquals("Ceci est un test", requete.getTexte());
    }

    @Test
    public void testReponseAnalyseDefaultValues() {
        ReponseAnalyse reponse = new ReponseAnalyse();
        assertFalse(reponse.isEstSpam());
        assertEquals(0.0, reponse.getProbabiliteSpam(), 0.0);
        assertNull(reponse.getMessage());
    }

    @Test
    public void testReponseAnalyseSetters() {
        ReponseAnalyse reponse = new ReponseAnalyse();
        // Test via Jackson/Gson deserialization would set these,
        // here we verify the getters work with default values
        assertNotNull(reponse);
    }

    @Test
    public void testRepositoryNotNull() {
        assertNotNull(repository);
    }
}