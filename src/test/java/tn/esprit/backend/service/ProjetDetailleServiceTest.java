
package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void testAddProjetDetaille() {
        ProjetDetaille detail = mock(ProjetDetaille.class);

        when(projetDetailleRepository.save(detail))
                .thenReturn(detail);

        assertSame(detail,
                projetDetailleService.addProjetDetaille(detail));

        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetaille detail = mock(ProjetDetaille.class);

        when(projetDetailleRepository.save(detail))
                .thenReturn(detail);

        assertSame(detail,
                projetDetailleService.updateProjetDetaille(detail));

        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void testDeleteProjetDetaille() {
        projetDetailleService.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void testGetProjetDetailleById() {
        ProjetDetaille detail = mock(ProjetDetaille.class);

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));

        assertSame(detail,
                projetDetailleService.getProjetDetailleById(1L));

        verify(projetDetailleRepository).findById(1L);
    }

    @Test
    void testGetProjetDetailleByIdNotFound() {
        when(projetDetailleRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertNull(
                projetDetailleService.getProjetDetailleById(99L));

        verify(projetDetailleRepository).findById(99L);
    }

    @Test
    void testGetAllProjetsDetailles() {
        ProjetDetaille detail1 = mock(ProjetDetaille.class);
        ProjetDetaille detail2 = mock(ProjetDetaille.class);

        List<ProjetDetaille> details =
                List.of(detail1, detail2);

        when(projetDetailleRepository.findAll())
                .thenReturn(details);

        assertEquals(details,
                projetDetailleService.getAllProjetsDetailles());

        verify(projetDetailleRepository).findAll();
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        ProjetDetaille detail = mock(ProjetDetaille.class);

        when(projetDetailleRepository.findByProjetId(1L))
                .thenReturn(List.of(detail));

        List<ProjetDetaille> result =
                projetDetailleService.getProjetDetaillesByProjet(1L);

        assertEquals(1, result.size());
        assertSame(detail, result.get(0));

        verify(projetDetailleRepository).findByProjetId(1L);
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        ProjetDetaille detail = mock(ProjetDetaille.class);
        Projet projet = mock(Projet.class);

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));

        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));

        when(projetDetailleRepository.save(detail))
                .thenReturn(detail);

        ProjetDetaille result =
                projetDetailleService
                        .assignProjetDetailleToProjet(1L, 2L);

        assertSame(detail, result);

        verify(detail).setProjet(projet);
        verify(projetDetailleRepository).save(detail);
    }
}
