package org.springframework.samples.petclinic.mapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.model.*;
import org.springframework.samples.petclinic.rest.dto.*;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MapperNullInputTest {

    @Mock
    private PetMapper petMapperDep;
    @Mock
    private VisitMapper visitMapperDep;
    @Mock
    private SpecialtyMapper specialtyMapperDep;

    @InjectMocks
    private OwnerMapperImpl ownerMapper;
    @InjectMocks
    private PetMapperImpl petMapper;
    @InjectMocks
    private VetMapperImpl vetMapper;
    @InjectMocks
    private VisitMapperImpl visitMapper;
    @InjectMocks
    private SpecialtyMapperImpl specialtyMapper;
    @InjectMocks
    private PetTypeMapperImpl petTypeMapper;
    @InjectMocks
    private UserMapperImpl userMapper;

    // --- OwnerMapper ---

    @Test
    void ownerMapper_toOwnerDto_null() {
        assertNull(ownerMapper.toOwnerDto(null));
    }

    @Test
    void ownerMapper_toOwner_fromDto_null() {
        assertNull(ownerMapper.toOwner((OwnerDto) null));
    }

    @Test
    void ownerMapper_toOwner_fromFieldsDto_null() {
        assertNull(ownerMapper.toOwner((OwnerFieldsDto) null));
    }

    @Test
    void ownerMapper_toOwnerDtoCollection_null() {
        assertNull(ownerMapper.toOwnerDtoCollection(null));
    }

    @Test
    void ownerMapper_toOwners_null() {
        assertNull(ownerMapper.toOwners(null));
    }

    @Test
    void ownerMapper_toOwnerDto_withNullPets() {
        Owner owner = new Owner();
        owner.setId(1);
        owner.setFirstName("Test");
        owner.setLastName("Owner");
        owner.setAddress("addr");
        owner.setCity("city");
        owner.setTelephone("1234567890");
        OwnerDto dto = ownerMapper.toOwnerDto(owner);
        assertNotNull(dto);
        assertEquals("Test", dto.getFirstName());
    }

    @Test
    void ownerMapper_toOwner_fromDto_withNullPets() {
        OwnerDto dto = new OwnerDto();
        dto.setId(1);
        dto.setFirstName("Test");
        dto.setLastName("Owner");
        dto.setAddress("addr");
        dto.setCity("city");
        dto.setTelephone("1234567890");
        Owner owner = ownerMapper.toOwner(dto);
        assertNotNull(owner);
    }

    @Test
    void ownerMapper_toOwnerDtoCollection_nonEmpty() {
        Owner owner = new Owner();
        owner.setId(1);
        owner.setFirstName("Test");
        owner.setLastName("Owner");
        owner.setAddress("addr");
        owner.setCity("city");
        owner.setTelephone("1234567890");
        List<OwnerDto> result = ownerMapper.toOwnerDtoCollection(List.of(owner));
        assertEquals(1, result.size());
    }

    @Test
    void ownerMapper_toOwners_nonEmpty() {
        OwnerDto dto = new OwnerDto();
        dto.setId(1);
        dto.setFirstName("Test");
        dto.setLastName("Owner");
        dto.setAddress("addr");
        dto.setCity("city");
        dto.setTelephone("1234567890");
        Collection<Owner> result = ownerMapper.toOwners(List.of(dto));
        assertEquals(1, result.size());
    }

    // --- PetMapper ---

    @Test
    void petMapper_toPetDto_null() {
        assertNull(petMapper.toPetDto(null));
    }

    @Test
    void petMapper_toPet_fromDto_null() {
        assertNull(petMapper.toPet((PetDto) null));
    }

    @Test
    void petMapper_toPet_fromFieldsDto_null() {
        assertNull(petMapper.toPet((PetFieldsDto) null));
    }

    @Test
    void petMapper_toPetsDto_null() {
        assertNull(petMapper.toPetsDto(null));
    }

    @Test
    void petMapper_toPets_null() {
        assertNull(petMapper.toPets(null));
    }

    @Test
    void petMapper_toPetTypeDto_null() {
        assertNull(petMapper.toPetTypeDto(null));
    }

    @Test
    void petMapper_toPetType_null() {
        assertNull(petMapper.toPetType(null));
    }

    @Test
    void petMapper_toPetTypeDtos_null() {
        assertNull(petMapper.toPetTypeDtos(null));
    }

    @Test
    void petMapper_toPetDto_withFields() {
        Pet pet = new Pet();
        pet.setId(1);
        pet.setName("Buddy");
        pet.setBirthDate(LocalDate.of(2020, 1, 1));
        PetType type = new PetType();
        type.setId(1);
        type.setName("dog");
        pet.setType(type);
        Owner owner = new Owner();
        owner.setId(1);
        pet.setOwner(owner);
        PetDto dto = petMapper.toPetDto(pet);
        assertNotNull(dto);
        assertEquals("Buddy", dto.getName());
    }

    @Test
    void petMapper_toPetDto_withNullOwner() {
        Pet pet = new Pet();
        pet.setId(1);
        pet.setName("Buddy");
        pet.setBirthDate(LocalDate.of(2020, 1, 1));
        PetType type = new PetType();
        type.setId(1);
        type.setName("dog");
        pet.setType(type);
        PetDto dto = petMapper.toPetDto(pet);
        assertNotNull(dto);
        assertNull(dto.getOwnerId());
    }

    @Test
    void petMapper_toPetDto_withNullType() {
        Pet pet = new Pet();
        pet.setId(1);
        pet.setName("Buddy");
        pet.setBirthDate(LocalDate.of(2020, 1, 1));
        PetDto dto = petMapper.toPetDto(pet);
        assertNotNull(dto);
        assertNull(dto.getType());
    }

    @Test
    void petMapper_toPet_withNullOwnerId() {
        PetDto dto = new PetDto();
        dto.setId(1);
        dto.setName("Buddy");
        dto.setBirthDate(LocalDate.of(2020, 1, 1));
        PetTypeDto typeDto = new PetTypeDto();
        typeDto.setId(1);
        typeDto.setName("dog");
        dto.setType(typeDto);
        Pet pet = petMapper.toPet(dto);
        assertNotNull(pet);
    }

    @Test
    void petMapper_toPetsDto_nonEmpty() {
        Pet pet = new Pet();
        pet.setId(1);
        pet.setName("Buddy");
        pet.setBirthDate(LocalDate.of(2020, 1, 1));
        PetType type = new PetType();
        type.setId(1);
        type.setName("dog");
        pet.setType(type);
        Collection<PetDto> result = petMapper.toPetsDto(List.of(pet));
        assertEquals(1, result.size());
    }

    @Test
    void petMapper_toPets_nonEmpty() {
        PetDto dto = new PetDto();
        dto.setId(1);
        dto.setName("Buddy");
        dto.setBirthDate(LocalDate.of(2020, 1, 1));
        PetTypeDto typeDto = new PetTypeDto();
        typeDto.setId(1);
        typeDto.setName("dog");
        dto.setType(typeDto);
        Collection<Pet> result = petMapper.toPets(List.of(dto));
        assertEquals(1, result.size());
    }

    @Test
    void petMapper_toPetType_nonNull() {
        PetTypeDto dto = new PetTypeDto();
        dto.setId(1);
        dto.setName("cat");
        PetType result = petMapper.toPetType(dto);
        assertEquals("cat", result.getName());
    }

    @Test
    void petMapper_toPetTypeDto_nonNull() {
        PetType type = new PetType();
        type.setId(1);
        type.setName("cat");
        PetTypeDto result = petMapper.toPetTypeDto(type);
        assertEquals("cat", result.getName());
    }

    @Test
    void petMapper_toPetTypeDtos_nonEmpty() {
        PetType type = new PetType();
        type.setId(1);
        type.setName("cat");
        Collection<PetTypeDto> result = petMapper.toPetTypeDtos(List.of(type));
        assertEquals(1, result.size());
    }

    // --- VetMapper ---

    @Test
    void vetMapper_toVetDto_null() {
        assertNull(vetMapper.toVetDto(null));
    }

    @Test
    void vetMapper_toVet_fromDto_null() {
        assertNull(vetMapper.toVet((VetDto) null));
    }

    @Test
    void vetMapper_toVetDtos_null() {
        assertNull(vetMapper.toVetDtos(null));
    }

    @Test
    void vetMapper_toVetDto_nonNull() {
        Vet vet = new Vet();
        vet.setId(1);
        vet.setFirstName("James");
        vet.setLastName("Carter");
        VetDto dto = vetMapper.toVetDto(vet);
        assertNotNull(dto);
        assertEquals("James", dto.getFirstName());
    }

    @Test
    void vetMapper_toVetDtos_nonEmpty() {
        Vet vet = new Vet();
        vet.setId(1);
        vet.setFirstName("James");
        vet.setLastName("Carter");
        Collection<VetDto> result = vetMapper.toVetDtos(List.of(vet));
        assertEquals(1, result.size());
    }

    // --- VisitMapper ---

    @Test
    void visitMapper_toVisitDto_null() {
        assertNull(visitMapper.toVisitDto(null));
    }

    @Test
    void visitMapper_toVisit_fromDto_null() {
        assertNull(visitMapper.toVisit((VisitDto) null));
    }

    @Test
    void visitMapper_toVisit_fromFieldsDto_null() {
        assertNull(visitMapper.toVisit((VisitFieldsDto) null));
    }

    @Test
    void visitMapper_toVisitsDto_null() {
        assertNull(visitMapper.toVisitsDto(null));
    }

    @Test
    void visitMapper_toVisitDto_nonNull() {
        Visit visit = new Visit();
        visit.setId(1);
        visit.setDate(LocalDate.now());
        visit.setDescription("checkup");
        Pet pet = new Pet();
        pet.setId(1);
        visit.setPet(pet);
        VisitDto dto = visitMapper.toVisitDto(visit);
        assertNotNull(dto);
        assertEquals(1, dto.getPetId());
    }

    @Test
    void visitMapper_toVisitDto_nullPet() {
        Visit visit = new Visit();
        visit.setId(1);
        visit.setDate(LocalDate.now());
        visit.setDescription("checkup");
        VisitDto dto = visitMapper.toVisitDto(visit);
        assertNotNull(dto);
        assertNull(dto.getPetId());
    }

    @Test
    void visitMapper_toVisit_fromDto_nonNull() {
        VisitDto dto = new VisitDto();
        dto.setId(1);
        dto.setDate(LocalDate.now());
        dto.setDescription("checkup");
        dto.setPetId(1);
        Visit visit = visitMapper.toVisit(dto);
        assertNotNull(visit);
    }

    @Test
    void visitMapper_toVisit_fromDto_nullPetId() {
        VisitDto dto = new VisitDto();
        dto.setId(1);
        dto.setDate(LocalDate.now());
        dto.setDescription("checkup");
        Visit visit = visitMapper.toVisit(dto);
        assertNotNull(visit);
    }

    @Test
    void visitMapper_toVisitsDto_nonEmpty() {
        Visit visit = new Visit();
        visit.setId(1);
        visit.setDate(LocalDate.now());
        visit.setDescription("checkup");
        Pet pet = new Pet();
        pet.setId(1);
        visit.setPet(pet);
        Collection<VisitDto> result = visitMapper.toVisitsDto(List.of(visit));
        assertEquals(1, result.size());
    }

    // --- SpecialtyMapper ---

    @Test
    void specialtyMapper_toSpecialtyDto_null() {
        assertNull(specialtyMapper.toSpecialtyDto(null));
    }

    @Test
    void specialtyMapper_toSpecialty_null() {
        assertNull(specialtyMapper.toSpecialty(null));
    }

    @Test
    void specialtyMapper_toSpecialtyDtos_null() {
        assertNull(specialtyMapper.toSpecialtyDtos(null));
    }

    @Test
    void specialtyMapper_toSpecialtys_null() {
        assertNull(specialtyMapper.toSpecialtys(null));
    }

    @Test
    void specialtyMapper_toSpecialtyDto_nonNull() {
        Specialty s = new Specialty();
        s.setId(1);
        s.setName("radiology");
        SpecialtyDto dto = specialtyMapper.toSpecialtyDto(s);
        assertEquals("radiology", dto.getName());
    }

    @Test
    void specialtyMapper_toSpecialty_nonNull() {
        SpecialtyDto dto = new SpecialtyDto();
        dto.setId(1);
        dto.setName("radiology");
        Specialty s = specialtyMapper.toSpecialty(dto);
        assertEquals("radiology", s.getName());
    }

    @Test
    void specialtyMapper_toSpecialtyDtos_nonEmpty() {
        Specialty s = new Specialty();
        s.setId(1);
        s.setName("radiology");
        Collection<SpecialtyDto> result = specialtyMapper.toSpecialtyDtos(List.of(s));
        assertEquals(1, result.size());
    }

    @Test
    void specialtyMapper_toSpecialtys_nonEmpty() {
        SpecialtyDto dto = new SpecialtyDto();
        dto.setId(1);
        dto.setName("radiology");
        Collection<Specialty> result = specialtyMapper.toSpecialtys(List.of(dto));
        assertEquals(1, result.size());
    }

    // --- PetTypeMapper ---

    @Test
    void petTypeMapper_toPetTypeDto_null() {
        assertNull(petTypeMapper.toPetTypeDto(null));
    }

    @Test
    void petTypeMapper_toPetType_fromDto_null() {
        assertNull(petTypeMapper.toPetType((PetTypeDto) null));
    }

    @Test
    void petTypeMapper_toPetType_fromFieldsDto_null() {
        assertNull(petTypeMapper.toPetType((PetTypeFieldsDto) null));
    }

    @Test
    void petTypeMapper_toPetTypeDtos_null() {
        assertNull(petTypeMapper.toPetTypeDtos(null));
    }

    @Test
    void petTypeMapper_toPetTypeDto_nonNull() {
        PetType type = new PetType();
        type.setId(1);
        type.setName("cat");
        PetTypeDto dto = petTypeMapper.toPetTypeDto(type);
        assertEquals("cat", dto.getName());
    }

    @Test
    void petTypeMapper_toPetType_nonNull() {
        PetTypeDto dto = new PetTypeDto();
        dto.setId(1);
        dto.setName("cat");
        PetType type = petTypeMapper.toPetType(dto);
        assertEquals("cat", type.getName());
    }

    @Test
    void petTypeMapper_toPetType_fromFieldsDto_nonNull() {
        PetTypeFieldsDto dto = new PetTypeFieldsDto();
        dto.setName("cat");
        PetType type = petTypeMapper.toPetType(dto);
        assertEquals("cat", type.getName());
    }

    @Test
    void petTypeMapper_toPetTypeDtos_nonEmpty() {
        PetType type = new PetType();
        type.setId(1);
        type.setName("cat");
        List<PetTypeDto> result = petTypeMapper.toPetTypeDtos(List.of(type));
        assertEquals(1, result.size());
    }

    // --- UserMapper ---

    @Test
    void userMapper_toUser_null() {
        assertNull(userMapper.toUser(null));
    }

    @Test
    void userMapper_toUserDto_null() {
        assertNull(userMapper.toUserDto(null));
    }

    @Test
    void userMapper_toUser_nonNull() {
        UserDto dto = new UserDto();
        dto.setUsername("admin");
        dto.setPassword("secret");
        dto.setEnabled(true);
        User user = userMapper.toUser(dto);
        assertEquals("admin", user.getUsername());
    }

    @Test
    void userMapper_toUserDto_nonNull() {
        User user = new User();
        user.setUsername("admin");
        user.setPassword("secret");
        user.setEnabled(true);
        UserDto dto = userMapper.toUserDto(user);
        assertEquals("admin", dto.getUsername());
    }

    @Test
    void userMapper_toRole_null() {
        assertNull(userMapper.toRole(null));
    }

    @Test
    void userMapper_toRoleDto_null() {
        assertNull(userMapper.toRoleDto(null));
    }

    @Test
    void userMapper_toRoleDtos_null() {
        assertNull(userMapper.toRoleDtos(null));
    }

    @Test
    void userMapper_toRoles_null() {
        assertNull(userMapper.toRoles(null));
    }

    @Test
    void userMapper_toRole_nonNull() {
        RoleDto dto = new RoleDto();
        dto.setName("ROLE_ADMIN");
        Role role = userMapper.toRole(dto);
        assertEquals("ROLE_ADMIN", role.getName());
    }

    @Test
    void userMapper_toRoleDto_nonNull() {
        Role role = new Role();
        role.setName("ROLE_ADMIN");
        RoleDto dto = userMapper.toRoleDto(role);
        assertEquals("ROLE_ADMIN", dto.getName());
    }

    @Test
    void userMapper_toRoleDtos_nonEmpty() {
        Role role = new Role();
        role.setName("ROLE_ADMIN");
        Collection<RoleDto> result = userMapper.toRoleDtos(List.of(role));
        assertEquals(1, result.size());
    }

    @Test
    void userMapper_toRoles_nonEmpty() {
        RoleDto dto = new RoleDto();
        dto.setName("ROLE_ADMIN");
        Collection<Role> result = userMapper.toRoles(List.of(dto));
        assertEquals(1, result.size());
    }

    @Test
    void userMapper_toUser_withRoles() {
        UserDto dto = new UserDto();
        dto.setUsername("admin");
        dto.setPassword("secret");
        dto.setEnabled(true);
        RoleDto roleDto = new RoleDto();
        roleDto.setName("ROLE_ADMIN");
        dto.setRoles(List.of(roleDto));
        User user = userMapper.toUser(dto);
        assertEquals("admin", user.getUsername());
        assertNotNull(user.getRoles());
        assertEquals(1, user.getRoles().size());
    }

    @Test
    void userMapper_toUserDto_withRoles() {
        User user = new User();
        user.setUsername("admin");
        user.setPassword("secret");
        user.setEnabled(true);
        Role role = new Role();
        role.setName("ROLE_ADMIN");
        user.setRoles(java.util.Set.of(role));
        UserDto dto = userMapper.toUserDto(user);
        assertEquals("admin", dto.getUsername());
        assertNotNull(dto.getRoles());
    }

    // --- VetMapper additional tests ---

    @Test
    void vetMapper_toVet_fromFieldsDto_null() {
        assertNull(vetMapper.toVet((VetFieldsDto) null));
    }

    @Test
    void vetMapper_toVet_fromDto_nonNull() {
        VetDto dto = new VetDto();
        dto.setId(1);
        dto.setFirstName("James");
        dto.setLastName("Carter");
        dto.setSpecialties(Collections.emptyList());
        Vet vet = vetMapper.toVet(dto);
        assertNotNull(vet);
        assertEquals("James", vet.getFirstName());
    }

    @Test
    void vetMapper_toVet_fromDto_withNullSpecialties() {
        VetDto dto = new VetDto();
        dto.setId(1);
        dto.setFirstName("James");
        dto.setLastName("Carter");
        Vet vet = vetMapper.toVet(dto);
        assertNotNull(vet);
    }

    @Test
    void vetMapper_toVet_fromFieldsDto_nonNull() {
        VetFieldsDto dto = new VetFieldsDto();
        dto.setFirstName("James");
        dto.setLastName("Carter");
        dto.setSpecialties(Collections.emptyList());
        Vet vet = vetMapper.toVet(dto);
        assertNotNull(vet);
        assertEquals("James", vet.getFirstName());
    }

    @Test
    void vetMapper_toVetDto_withNullSpecialties() {
        Vet vet = new Vet();
        vet.setId(1);
        vet.setFirstName("James");
        vet.setLastName("Carter");
        VetDto dto = vetMapper.toVetDto(vet);
        assertNotNull(dto);
    }

    // --- PetMapper with visits/owner sub-collections ---

    @Test
    void petMapper_toPetDto_withVisits() {
        Pet pet = new Pet();
        pet.setId(1);
        pet.setName("Buddy");
        pet.setBirthDate(LocalDate.of(2020, 1, 1));
        PetType type = new PetType();
        type.setId(1);
        type.setName("dog");
        pet.setType(type);
        Owner owner = new Owner();
        owner.setId(1);
        pet.setOwner(owner);
        Visit v = new Visit();
        v.setId(1);
        v.setDate(LocalDate.now());
        v.setDescription("check");
        pet.addVisit(v);
        PetDto dto = petMapper.toPetDto(pet);
        assertNotNull(dto);
    }

    @Test
    void petMapper_toPet_fromFieldsDto_nonNull() {
        PetFieldsDto dto = new PetFieldsDto();
        dto.setName("Buddy");
        dto.setBirthDate(LocalDate.of(2020, 1, 1));
        PetTypeDto typeDto = new PetTypeDto();
        typeDto.setId(1);
        typeDto.setName("dog");
        dto.setType(typeDto);
        Pet pet = petMapper.toPet(dto);
        assertNotNull(pet);
        assertEquals("Buddy", pet.getName());
    }

    // --- VisitMapper with FieldsDto ---

    @Test
    void visitMapper_toVisit_fromFieldsDto_nonNull() {
        VisitFieldsDto dto = new VisitFieldsDto();
        dto.setDate(LocalDate.now());
        dto.setDescription("checkup");
        Visit visit = visitMapper.toVisit(dto);
        assertNotNull(visit);
        assertEquals("checkup", visit.getDescription());
    }

    // --- OwnerMapper with FieldsDto ---

    @Test
    void ownerMapper_toOwner_fromFieldsDto_nonNull() {
        OwnerFieldsDto dto = new OwnerFieldsDto();
        dto.setFirstName("Test");
        dto.setLastName("Owner");
        dto.setAddress("addr");
        dto.setCity("city");
        dto.setTelephone("1234567890");
        Owner owner = ownerMapper.toOwner(dto);
        assertNotNull(owner);
        assertEquals("Test", owner.getFirstName());
    }

    @Test
    void ownerMapper_toOwner_fromDto_withPets() {
        OwnerDto dto = new OwnerDto();
        dto.setId(1);
        dto.setFirstName("Test");
        dto.setLastName("Owner");
        dto.setAddress("addr");
        dto.setCity("city");
        dto.setTelephone("1234567890");
        PetDto petDto = new PetDto();
        petDto.setId(1);
        petDto.setName("Buddy");
        petDto.setBirthDate(LocalDate.of(2020, 1, 1));
        PetTypeDto typeDto = new PetTypeDto();
        typeDto.setId(1);
        typeDto.setName("dog");
        petDto.setType(typeDto);
        dto.setPets(List.of(petDto));
        Pet mockPet = new Pet();
        when(petMapperDep.toPet(any(PetDto.class))).thenReturn(mockPet);
        Owner owner = ownerMapper.toOwner(dto);
        assertNotNull(owner);
    }

    @Test
    void ownerMapper_toOwnerDto_withPets() {
        Owner owner = new Owner();
        owner.setId(1);
        owner.setFirstName("Test");
        owner.setLastName("Owner");
        owner.setAddress("addr");
        owner.setCity("city");
        owner.setTelephone("1234567890");
        Pet pet = new Pet();
        pet.setId(1);
        pet.setName("Buddy");
        owner.addPet(pet);
        PetDto mockDto = new PetDto();
        when(petMapperDep.toPetDto(any(Pet.class))).thenReturn(mockDto);
        OwnerDto dto = ownerMapper.toOwnerDto(owner);
        assertNotNull(dto);
    }
}
