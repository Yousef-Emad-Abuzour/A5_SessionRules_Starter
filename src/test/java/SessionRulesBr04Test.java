import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

public class SessionRulesBr04Test {

	

	@Test
    void noticeOf1h59m_isTooLate() {
        // Arrange
        SessionRules rules = new SessionRules();
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
        LocalDateTime now = start.minusMinutes(119);

        // Act
        RuleViolationException error = assertThrows(RuleViolationException.class,
                () -> rules.checkNotice(now, start));

        // Assert
        assertEquals("TOO_LATE", error.getCode());
    }
	
	@Test
	void noticeOfExactly2h_isAccepted() {

	    SessionRules rules = new SessionRules();

	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	    LocalDateTime now = start.minusHours(2);

	    assertDoesNotThrow(() -> rules.checkNotice(now, start));
	}
	
	@Test
	void noticeOf3h_isAccepted() {

	    // Arrange
	    SessionRules rules = new SessionRules();
	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	    LocalDateTime now = start.minusHours(3);

	    // Act and Assert
	    assertDoesNotThrow(() -> rules.checkNotice(now, start));
	}
	
	@Test
	void startInThePast_isTooLate() {

	    // Arrange
	    SessionRules rules = new SessionRules();
	    LocalDateTime now = LocalDateTime.of(2026, 12, 16, 16, 0);
	    LocalDateTime start = now.minusHours(1);

	    // Act
	    RuleViolationException error = assertThrows(
	        RuleViolationException.class,
	        () -> rules.checkNotice(now, start)
	    );

	    // Assert
	    assertEquals("TOO_LATE", error.getCode());
	}
	
	
	@Test
	void startEqualToNow_isTooLate() {

	    // Arrange
	    SessionRules rules = new SessionRules();
	    LocalDateTime now = LocalDateTime.of(2026, 12, 16, 16, 0);
	    LocalDateTime start = now;

	    // Act
	    RuleViolationException error = assertThrows(
	        RuleViolationException.class,
	        () -> rules.checkNotice(now, start)
	    );

	    // Assert
	    assertEquals("TOO_LATE", error.getCode());
	}
	
	
	@Test
	void noticeOf2h1m_isAccepted() {

	    // Arrange
	    SessionRules rules = new SessionRules();
	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	    LocalDateTime now = start.minusMinutes(121);

	    // Act and Assert
	    assertDoesNotThrow(() -> rules.checkNotice(now, start));
	}
}
