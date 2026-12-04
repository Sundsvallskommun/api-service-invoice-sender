package se.sundsvall.invoicesender.util;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import org.apache.commons.validator.routines.checkdigit.LuhnCheckDigit;

public final class LegalIdUtil {

	private static final LuhnCheckDigit LUHN = new LuhnCheckDigit();
	private static final DateTimeFormatter DATE_PART_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd");

	private LegalIdUtil() {}

	public static boolean isValidLegalId(final String legalId) {
		// We should have exactly 12 digits (YYYYMMDDNNNN)
		if (!legalId.matches("\\d{12}")) {
			return false;
		}

		return validateLegalIdDatePart(legalId) && validateLegalIdCheckDigit(legalId);
	}

	static boolean validateLegalIdDatePart(final String legalId) {
		try {
			// "Validate" the date part (YYYYMMDD) by trying to parse it into a LocalDate
			DATE_PART_FORMAT.parse(legalId.substring(0, 8));

			return true;
		} catch (DateTimeParseException e) {
			return false;
		}
	}

	static boolean validateLegalIdCheckDigit(final String legalId) {
		// The check digit is calculated on the last 10 digits (YYMMDDNNNC)
		return LUHN.isValid(legalId.substring(2));
	}
}
