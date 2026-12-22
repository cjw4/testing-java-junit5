package guru.springframework.sfgpetclinic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.TestInfo;

@Tag("human")
public interface HumanTest {

  @BeforeEach
  default void setUp(TestInfo testInfo, RepetitionInfo repetitionInfo) {
    System.out.println("Running Test - " + testInfo.getDisplayName() + " from " + (testInfo.getTestClass().isPresent() ? testInfo.getTestClass().get() : "an unknown class.") + "\n"
      + repetitionInfo.getCurrentRepetition());
  }

}
