package guru.springframework.sfgpetclinic.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

import guru.springframework.sfgpetclinic.fauxspring.ModelMapImpl;
import guru.springframework.sfgpetclinic.model.Vet;
import guru.springframework.sfgpetclinic.services.SpecialtyService;
import guru.springframework.sfgpetclinic.services.VetService;
import guru.springframework.sfgpetclinic.services.map.SpecialityMapService;
import guru.springframework.sfgpetclinic.services.map.VetMapService;

public class VetControllerTest {

  private VetService vetService;
  private SpecialtyService specialtyService;
  
  private VetController vetController;

  @BeforeEach
  void setUp() {
    this.specialtyService = new SpecialityMapService();
    this.vetService = new VetMapService(specialtyService);
    this.vetController = new VetController(vetService);

    Vet vet1 = new Vet(1L,"joe", "bean", null);
    Vet vet2 = new Vet(2L, "jimmy", "smith", null);

    vetService.save(vet1);
    vetService.save(vet2);
  }


  @Test
  void testListVets() {
    ModelMapImpl model = new ModelMapImpl();

    String viewName = vetController.listVets(model);

    Set<Vet> modelAttribute = (Set<Vet>) ((ModelMapImpl) model).getMap().get("vets");

    assertEquals("vets/index", viewName);
    assertThat(modelAttribute).hasSize(2);
  }
}
