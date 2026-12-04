package se.sundsvall.invoicesender.util;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.assertj.core.api.Assertions.assertThat;

class LegalIdUtilTests {

	@ParameterizedTest
	@MethodSource("argumentsForIsValidLegalId")
	void isValidLegalId(final String legalId, final boolean valid, final String description) {
		assertThat(LegalIdUtil.isValidLegalId(legalId)).as(description).isEqualTo(valid);
	}

	static Stream<Arguments> argumentsForIsValidLegalId() {
		return Stream.of(
			Arguments.of("", false, "Empty"),
			Arguments.of("not-containing-digits", false, "No digits at all"),
			Arguments.of("8701162383", false, "Too short - 10 digits"),
			Arguments.of("1987011623831", false, "Too long - 13 digits"),
			Arguments.of("19870116-2383", false, "Contains dash"),
			Arguments.of("195513071770", false, "Invalid date part - 13 as the month field"),
			Arguments.of("198701162383", true, "Valid 12-digit legal id"),
			Arguments.of("198701162382", false, "Invalid check-digit"));
	}
}
