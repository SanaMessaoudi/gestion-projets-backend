
package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    @Test
    void testAddEntreprise() {
        Entreprise entreprise = new Entreprise();

        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        Entreprise result = entrepriseService.addEntreprise(entreprise);

        assertNotNull(result);
        assertEquals(entreprise, result);
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testUpdateEntreprise() {
        Entreprise entreprise = new Entreprise();

        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        Entreprise result = entrepriseService.updateEntreprise(entreprise);

        assertNotNull(result);
        assertEquals(entreprise, result);
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testDeleteEntreprise() {
        Long id = 1L;

        entrepriseService.deleteEntreprise(id);

        verify(entrepriseRepository).deleteById(id);
    }

    @Test
    void testGetEntrepriseById() {
        Long id = 1L;
        Entreprise entreprise = new Entreprise();

        when(entrepriseRepository.findById(id))
                .thenReturn(Optional.of(entreprise));

        Entreprise result = entrepriseService.getEntrepriseById(id);

        assertNotNull(result);
        assertEquals(entreprise, result);
        verify(entrepriseRepository).findById(id);
    }

    @Test
    void testGetEntrepriseByIdNotFound() {
        Long id = 99L;

        when(entrepriseRepository.findById(id))
                .thenReturn(Optional.empty());

        Entreprise result = entrepriseService.getEntrepriseById(id);

        assertNull(result);
        verify(entrepriseRepository).findById(id);
    }

    @Test
    void testGetAllEntreprises() {
        Entreprise entreprise1 = new Entreprise();
        Entreprise entreprise2 = new Entreprise();

        when(entrepriseRepository.findAll())
                .thenReturn(List.of(entreprise1, entreprise2));

        List<Entreprise> result = entrepriseService.getAllEntreprises();

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(entrepriseRepository).findAll();
    }
}
