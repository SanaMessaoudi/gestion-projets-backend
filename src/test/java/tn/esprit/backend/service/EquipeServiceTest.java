
package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void testAddEquipe() {
        Equipe equipe = mock(Equipe.class);

        when(equipeRepository.save(equipe))
                .thenReturn(equipe);

        assertSame(equipe, equipeService.addEquipe(equipe));

        verify(equipeRepository).save(equipe);
    }

    @Test
    void testUpdateEquipe() {
        Equipe equipe = mock(Equipe.class);

        when(equipeRepository.save(equipe))
                .thenReturn(equipe);

        assertSame(equipe, equipeService.updateEquipe(equipe));

        verify(equipeRepository).save(equipe);
    }

    @Test
    void testDeleteEquipe() {
        equipeService.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void testGetEquipeById() {
        Equipe equipe = mock(Equipe.class);

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        assertSame(equipe, equipeService.getEquipeById(1L));
    }

    @Test
    void testGetEquipeByIdNotFound() {
        when(equipeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void testGetAllEquipes() {
        Equipe equipe1 = mock(Equipe.class);
        Equipe equipe2 = mock(Equipe.class);

        List<Equipe> equipes = List.of(equipe1, equipe2);

        when(equipeRepository.findAll())
                .thenReturn(equipes);

        assertEquals(equipes, equipeService.getAllEquipes());

        verify(equipeRepository).findAll();
    }

    @Test
    void testGetEquipesByEntreprise() {
        Equipe equipe = mock(Equipe.class);

        when(equipeRepository.findByEntrepriseId(1L))
                .thenReturn(List.of(equipe));

        List<Equipe> result =
                equipeService.getEquipesByEntreprise(1L);

        assertEquals(1, result.size());
        assertSame(equipe, result.get(0));

        verify(equipeRepository).findByEntrepriseId(1L);
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Equipe equipe = mock(Equipe.class);
        Entreprise entreprise = mock(Entreprise.class);

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.of(entreprise));

        when(equipeRepository.save(equipe))
                .thenReturn(equipe);

        Equipe result =
                equipeService.assignEquipeToEntreprise(1L, 2L);

        assertSame(equipe, result);

        verify(equipe).setEntreprise(entreprise);
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testAssignEquipeToProjet() {
        Equipe equipe = mock(Equipe.class, RETURNS_DEEP_STUBS);
        Projet projet = mock(Projet.class);

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));

        when(equipeRepository.save(equipe))
                .thenReturn(equipe);

        Equipe result =
                equipeService.assignEquipeToProjet(1L, 2L);

        assertSame(equipe, result);

        verify(equipe.getProjets()).add(projet);
        verify(equipeRepository).save(equipe);
    }
}
