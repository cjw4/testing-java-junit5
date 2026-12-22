package guru.springframework.sfgpetclinic.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;

import guru.springframework.sfgpetclinic.HumanTest;

public class PersonTest implements HumanTest {

  @RepeatedTest(value = 5, name = "{displayName} : {currentRepetition} | {totalRepetitions}")
  @DisplayName("Basic test")
  void testPerson() {

  }
}
