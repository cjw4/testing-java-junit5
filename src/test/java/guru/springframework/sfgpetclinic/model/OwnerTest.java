package guru.springframework.sfgpetclinic.model;

import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class OwnerTest {

  @DisplayName("Value Source Test - ")
  @ParameterizedTest(name = "{displayName} [{index}] {arguments}")
  @ValueSource(strings = {"Spring", "Framework", "Guru"})
  void testValueSources(String val) {
    System.out.println(val);
  }

  @DisplayName("Enum Source Test - ")
  @ParameterizedTest(name = "{displayName} [{index}] {arguments}")
  @EnumSource(OwnerType.class)
  void enumTest(OwnerType owner) {
    System.out.println(owner);
  }

  @ParameterizedTest
  @CsvSource({
    "Chris, 38",
    "Juliette, 35"
  })
  void paramTest(String name, int age) {
    System.out.println("The person is called " + name + " and is " + age + " years old.");
  }

  @ParameterizedTest
  @CsvFileSource(resources = "/input.csv", numLinesToSkip = 1)
  void paramTestFile(String country, String name, int rating) {
    System.out.println(name + " is from " + country + " with a rating of " + rating);
  }

  @ParameterizedTest
  @MethodSource("getargs")
  void fromMethodTest(String name, int age) {
    System.out.println("The person is called " + name + " and is " + age + " years old.");
  }

  static Stream<Arguments> getargs() {
    return Stream.of(Arguments.of("Chris", 38),
                      Arguments.of("Anthony", 31));
  }
}
