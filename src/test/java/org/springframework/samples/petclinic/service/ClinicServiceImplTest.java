package org.springframework.samples.petclinic.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.*;
import org.springframework.samples.petclinic.repository.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClinicServiceImplTest {

    @Mock
    private PetRepository petRepository;
    @Mock
    private VetRepository vetRepository;
    @Mock
    private OwnerRepository ownerRepository;
    @Mock
    private VisitRepository visitRepository;
    @Mock
    private SpecialtyRepository specialtyRepository;
    @Mock
    private PetTypeRepository petTypeRepository;

    @InjectMocks
    private ClinicServiceImpl service;

    private Owner owner;
    private Pet pet;
    private PetType petType;
    private Vet vet;
    private Visit visit;
    private Specialty specialty;

    @BeforeEach
    void setUp() {
        owner = new Owner();
        owner.setId(1);
        owner.setFirstName("George");
        owner.setLastName("Franklin");
        owner.setAddress("110 W. Liberty St.");
        owner.setCity("Madison");
        owner.setTelephone("6085551023");

        petType = new PetType();
        petType.setId(1);
        petType.setName("cat");

        pet = new Pet();
        pet.setId(1);
        pet.setName("Leo");
        pet.setType(petType);

        vet = new Vet();
        vet.setId(1);
        vet.setFirstName("James");
        vet.setLastName("Carter");

        visit = new Visit();
        visit.setId(1);
        visit.setDescription("checkup");

        specialty = new Specialty();
        specialty.setId(1);
        specialty.setName("radiology");
    }

    // --- Pet methods ---

    @Test
    void findAllPets_returnsPets() {
        List<Pet> pets = List.of(pet);
        when(petRepository.findAll()).thenReturn(pets);
        Collection<Pet> result = service.findAllPets();
        assertEquals(1, result.size());
        verify(petRepository).findAll();
    }

    @Test
    void findAllPets_returnsEmpty() {
        when(petRepository.findAll()).thenReturn(Collections.emptyList());
        Collection<Pet> result = service.findAllPets();
        assertTrue(result.isEmpty());
    }

    @Test
    void findPetById_found() {
        when(petRepository.findById(1)).thenReturn(pet);
        Pet result = service.findPetById(1);
        assertEquals("Leo", result.getName());
    }

    @Test
    void findPetById_notFound_objectRetrievalFailure() {
        when(petRepository.findById(99)).thenThrow(new ObjectRetrievalFailureException(Pet.class, 99));
        Pet result = service.findPetById(99);
        assertNull(result);
    }

    @Test
    void findPetById_notFound_emptyResult() {
        when(petRepository.findById(99)).thenThrow(new EmptyResultDataAccessException(1));
        Pet result = service.findPetById(99);
        assertNull(result);
    }

    @Test
    void savePet_delegates() {
        when(petTypeRepository.findById(1)).thenReturn(petType);
        service.savePet(pet);
        verify(petRepository).save(pet);
    }

    @Test
    void deletePet_delegates() {
        service.deletePet(pet);
        verify(petRepository).delete(pet);
    }

    // --- Visit methods ---

    @Test
    void findAllVisits_returnsVisits() {
        when(visitRepository.findAll()).thenReturn(List.of(visit));
        assertEquals(1, service.findAllVisits().size());
    }

    @Test
    void findAllVisits_returnsEmpty() {
        when(visitRepository.findAll()).thenReturn(Collections.emptyList());
        assertTrue(service.findAllVisits().isEmpty());
    }

    @Test
    void findVisitById_found() {
        when(visitRepository.findById(1)).thenReturn(visit);
        Visit result = service.findVisitById(1);
        assertEquals("checkup", result.getDescription());
    }

    @Test
    void findVisitById_notFound_objectRetrievalFailure() {
        when(visitRepository.findById(99)).thenThrow(new ObjectRetrievalFailureException(Visit.class, 99));
        assertNull(service.findVisitById(99));
    }

    @Test
    void findVisitById_notFound_emptyResult() {
        when(visitRepository.findById(99)).thenThrow(new EmptyResultDataAccessException(1));
        assertNull(service.findVisitById(99));
    }

    @Test
    void saveVisit_delegates() {
        service.saveVisit(visit);
        verify(visitRepository).save(visit);
    }

    @Test
    void deleteVisit_delegates() {
        service.deleteVisit(visit);
        verify(visitRepository).delete(visit);
    }

    @Test
    void findVisitsByPetId_delegates() {
        when(visitRepository.findByPetId(1)).thenReturn(List.of(visit));
        assertEquals(1, service.findVisitsByPetId(1).size());
    }

    // --- Vet methods ---

    @Test
    void findAllVets_returnsVets() {
        when(vetRepository.findAll()).thenReturn(List.of(vet));
        assertEquals(1, service.findAllVets().size());
    }

    @Test
    void findAllVets_returnsEmpty() {
        when(vetRepository.findAll()).thenReturn(Collections.emptyList());
        assertTrue(service.findAllVets().isEmpty());
    }

    @Test
    void findVetById_found() {
        when(vetRepository.findById(1)).thenReturn(vet);
        assertEquals("James", service.findVetById(1).getFirstName());
    }

    @Test
    void findVetById_notFound_objectRetrievalFailure() {
        when(vetRepository.findById(99)).thenThrow(new ObjectRetrievalFailureException(Vet.class, 99));
        assertNull(service.findVetById(99));
    }

    @Test
    void findVetById_notFound_emptyResult() {
        when(vetRepository.findById(99)).thenThrow(new EmptyResultDataAccessException(1));
        assertNull(service.findVetById(99));
    }

    @Test
    void findVets_delegates() {
        when(vetRepository.findAll()).thenReturn(List.of(vet));
        assertEquals(1, service.findVets().size());
    }

    @Test
    void saveVet_delegates() {
        service.saveVet(vet);
        verify(vetRepository).save(vet);
    }

    @Test
    void deleteVet_delegates() {
        service.deleteVet(vet);
        verify(vetRepository).delete(vet);
    }

    // --- Owner methods ---

    @Test
    void findAllOwners_returnsOwners() {
        when(ownerRepository.findAll()).thenReturn(List.of(owner));
        assertEquals(1, service.findAllOwners().size());
    }

    @Test
    void findAllOwners_returnsEmpty() {
        when(ownerRepository.findAll()).thenReturn(Collections.emptyList());
        assertTrue(service.findAllOwners().isEmpty());
    }

    @Test
    void findOwnerById_found() {
        when(ownerRepository.findById(1)).thenReturn(owner);
        assertEquals("George", service.findOwnerById(1).getFirstName());
    }

    @Test
    void findOwnerById_notFound_objectRetrievalFailure() {
        when(ownerRepository.findById(99)).thenThrow(new ObjectRetrievalFailureException(Owner.class, 99));
        assertNull(service.findOwnerById(99));
    }

    @Test
    void findOwnerById_notFound_emptyResult() {
        when(ownerRepository.findById(99)).thenThrow(new EmptyResultDataAccessException(1));
        assertNull(service.findOwnerById(99));
    }

    @Test
    void saveOwner_delegates() {
        service.saveOwner(owner);
        verify(ownerRepository).save(owner);
    }

    @Test
    void deleteOwner_delegates() {
        service.deleteOwner(owner);
        verify(ownerRepository).delete(owner);
    }

    @Test
    void findOwnerByLastName_delegates() {
        when(ownerRepository.findByLastName("Franklin")).thenReturn(List.of(owner));
        assertEquals(1, service.findOwnerByLastName("Franklin").size());
    }

    @Test
    void findOwnerByLastName_empty() {
        when(ownerRepository.findByLastName("Unknown")).thenReturn(Collections.emptyList());
        assertTrue(service.findOwnerByLastName("Unknown").isEmpty());
    }

    // --- PetType methods ---

    @Test
    void findPetTypeById_found() {
        when(petTypeRepository.findById(1)).thenReturn(petType);
        assertEquals("cat", service.findPetTypeById(1).getName());
    }

    @Test
    void findPetTypeById_notFound_objectRetrievalFailure() {
        when(petTypeRepository.findById(99)).thenThrow(new ObjectRetrievalFailureException(PetType.class, 99));
        assertNull(service.findPetTypeById(99));
    }

    @Test
    void findPetTypeById_notFound_emptyResult() {
        when(petTypeRepository.findById(99)).thenThrow(new EmptyResultDataAccessException(1));
        assertNull(service.findPetTypeById(99));
    }

    @Test
    void findAllPetTypes_returnsPetTypes() {
        when(petTypeRepository.findAll()).thenReturn(List.of(petType));
        assertEquals(1, service.findAllPetTypes().size());
    }

    @Test
    void findPetTypes_delegates() {
        when(petRepository.findPetTypes()).thenReturn(List.of(petType));
        assertEquals(1, service.findPetTypes().size());
    }

    @Test
    void savePetType_delegates() {
        service.savePetType(petType);
        verify(petTypeRepository).save(petType);
    }

    @Test
    void deletePetType_delegates() {
        service.deletePetType(petType);
        verify(petTypeRepository).delete(petType);
    }

    // --- Specialty methods ---

    @Test
    void findSpecialtyById_found() {
        when(specialtyRepository.findById(1)).thenReturn(specialty);
        assertEquals("radiology", service.findSpecialtyById(1).getName());
    }

    @Test
    void findSpecialtyById_notFound_objectRetrievalFailure() {
        when(specialtyRepository.findById(99)).thenThrow(new ObjectRetrievalFailureException(Specialty.class, 99));
        assertNull(service.findSpecialtyById(99));
    }

    @Test
    void findSpecialtyById_notFound_emptyResult() {
        when(specialtyRepository.findById(99)).thenThrow(new EmptyResultDataAccessException(1));
        assertNull(service.findSpecialtyById(99));
    }

    @Test
    void findAllSpecialties_returnsSpecialties() {
        when(specialtyRepository.findAll()).thenReturn(List.of(specialty));
        assertEquals(1, service.findAllSpecialties().size());
    }

    @Test
    void saveSpecialty_delegates() {
        service.saveSpecialty(specialty);
        verify(specialtyRepository).save(specialty);
    }

    @Test
    void deleteSpecialty_delegates() {
        service.deleteSpecialty(specialty);
        verify(specialtyRepository).delete(specialty);
    }

    @Test
    void findSpecialtiesByNameIn_found() {
        Set<String> names = Set.of("radiology");
        when(specialtyRepository.findSpecialtiesByNameIn(names)).thenReturn(List.of(specialty));
        List<Specialty> result = service.findSpecialtiesByNameIn(names);
        assertEquals(1, result.size());
    }

    @Test
    void findSpecialtiesByNameIn_notFound_objectRetrievalFailure() {
        Set<String> names = Set.of("unknown");
        when(specialtyRepository.findSpecialtiesByNameIn(names)).thenThrow(new ObjectRetrievalFailureException(Specialty.class, "unknown"));
        assertNull(service.findSpecialtiesByNameIn(names));
    }

    @Test
    void findSpecialtiesByNameIn_notFound_emptyResult() {
        Set<String> names = Set.of("unknown");
        when(specialtyRepository.findSpecialtiesByNameIn(names)).thenThrow(new EmptyResultDataAccessException(1));
        assertNull(service.findSpecialtiesByNameIn(names));
    }
}
