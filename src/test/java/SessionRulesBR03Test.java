import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SessionRulesBR03Test {

	  @Test
	    void totalOf301Minutes_isRejected() {
	        SessionRules rules = new SessionRules();

	        RuleViolationException error =
	            assertThrows(RuleViolationException.class,
	                () -> rules.checkWeeklyLimit(181, 120));

	        assertEquals("WEEKLY_LIMIT_EXCEEDED",
	                     error.getCode());
	        
	      
	    }
	  @Test
	  void totalOfExactly300Minutes_isAccepted() {
	      // Arrange
	      SessionRules rules = new SessionRules();

	      // Act and Assert
	      assertDoesNotThrow(
	          () -> rules.checkWeeklyLimit(180, 120));
	  }
	  @Test
	  void firstBookingOf120Minutes_isAccepted() {
	      // Arrange
	      SessionRules rules = new SessionRules();

	      // Act and Assert
	      assertDoesNotThrow(
	          () -> rules.checkWeeklyLimit(0, 120));
	  }
	  @Test
	  void negativeMinutes_throwIllegalArgument() {
	      // Arrange
	      SessionRules rules = new SessionRules();

	      // Act and Assert
	      assertThrows(IllegalArgumentException.class,
	          () -> rules.checkWeeklyLimit(-1, 120));
	  }
	  @Test
	  void negativeNewMinutes_throwIllegalArgument() {
	      // Arrange
	      SessionRules rules = new SessionRules();

	      // Act and Assert
	      assertThrows(IllegalArgumentException.class,
	          () -> rules.checkWeeklyLimit(120, -1));
	  }
	}