package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OwnerPetTests {

	@Test
	void shouldAddPetAndFindItByName() {
		Owner owner = new Owner();
		owner.setFirstName("Linda");
		owner.setLastName("Test");

		Pet pet = new Pet();
		pet.setName("Rex");
		owner.addPet(pet);

		assertThat(owner.getPets()).hasSize(1);
		assertThat(owner.getPet("Rex")).isEqualTo(pet);
		assertThat(owner.getPet("rex")).isEqualTo(pet);
		assertThat(owner.getPet("Unknown")).isNull();
	}

}
