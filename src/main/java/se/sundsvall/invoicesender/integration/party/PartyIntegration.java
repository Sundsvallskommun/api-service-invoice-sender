package se.sundsvall.invoicesender.integration.party;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import static generated.se.sundsvall.party.PartyType.PRIVATE;

@Component
public class PartyIntegration {

	static final String INTEGRATION_NAME = "Party";

	private static final Logger LOG = LoggerFactory.getLogger(PartyIntegration.class);

	private final PartyClient partyClient;

	PartyIntegration(final PartyClient partyClient) {
		this.partyClient = partyClient;
	}

	/**
	 * Get party id for a legal id. The legal id is expected to be a personal number.
	 *
	 * @param  legalId        the legal id to search for
	 * @param  municipalityId the municipality id
	 * @return                Optional of LegalIdAndPartyId which is a key-value pair of legal id and party id.
	 */
	public Optional<LegalIdAndPartyId> getPartyId(final String legalId, final String municipalityId) {
		try {
			return partyClient.getPartyId(municipalityId, PRIVATE, legalId).map(partyId -> new LegalIdAndPartyId(legalId, partyId));
		} catch (final Exception e) {
			LOG.info("Unable to get party id for legal id: {}, {}", legalId, e.getMessage());
			return Optional.empty();
		}
	}
}
