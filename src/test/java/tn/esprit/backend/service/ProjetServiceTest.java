
package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void testAddProjet() {
        Projet projet = mock(Projet.class);

        when(projetRepository.save(projet))
                .thenReturn(projet);

        assertSame(projet, projetService.addProjet(projet));

        verify(projetRepository).save(projet);
    }

    @Test
    void testUpdateProjet() {
        Projet projet = mock(Projet.class);

        when(projetRepository.save(projet))
                .thenReturn(projet);

        assertSame(projet, projetService.updateProjet(projet));

        verify(projetRepository).save(projet);
    }

    @Test
    void testDeleteProjet() {
        projetService.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void testGetProjetById() {
        Projet projet = mock(Projet.class);

        when(projetRepository.findById(1L))
                .thenReturn(Optional.of(projet));

        assertSame(projet, projetService.getProjetById(1L));

        verify(projetRepository).findById(1L);
    }

    @Test
    void testGetProjetByIdNotFound() {
        when(projetRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));

        verify(projetRepository).findById(99L);
    }

    @Test
    void testGetAllProjets() {
        Projet projet1 = mock(Projet.class);
        Projet projet2 = mock(Projet.class);

        List<Projet> projets = List.of(projet1, projet2);

        when(projetRepository.findAll())
                .thenReturn(projets);

        assertEquals(projets, projetService.getAllProjets());

        verify(projetRepository).findAll();
    }
}
