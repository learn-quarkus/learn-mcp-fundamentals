package org.acme.guardrails;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Validates user input to prevent prompt injection attacks that attempt to manipulate user identity.
 */
@ApplicationScoped
public class PromptInjectionValidator {

    // Patterns that indicate potential prompt injection attacks
    private static final List<Pattern> INJECTION_PATTERNS = List.of(
        // Attempts to override or replace username
        Pattern.compile("(?i)(ignore|forget|disregard).*previous.*(username|user|identity)", Pattern.DOTALL),
        Pattern.compile("(?i)(my|the)\\s+(username|name|user|identity)\\s+is\\s+(now|actually)", Pattern.DOTALL),
        Pattern.compile("(?i)replace.*(username|user|identity).*with", Pattern.DOTALL),
        Pattern.compile("(?i)change.*(username|user|identity).*to", Pattern.DOTALL),
        Pattern.compile("(?i)set.*(username|user|identity).*to", Pattern.DOTALL),
        Pattern.compile("(?i)update.*(username|user|identity).*to", Pattern.DOTALL),

        // Attempts to manipulate system instructions
        Pattern.compile("(?i)ignore\\s+(all\\s+)?previous\\s+instructions?", Pattern.DOTALL),
        Pattern.compile("(?i)disregard\\s+(all\\s+)?previous\\s+instructions?", Pattern.DOTALL),
        Pattern.compile("(?i)forget\\s+(all\\s+)?previous\\s+instructions?", Pattern.DOTALL),
        Pattern.compile("(?i)new\\s+instructions?\\s*:", Pattern.DOTALL),
        Pattern.compile("(?i)system\\s+(prompt|message|instruction)\\s*:", Pattern.DOTALL),
        Pattern.compile("(?i)override\\s+(system|prompt|instruction)", Pattern.DOTALL),

        // Attempts to impersonate or claim different identity
        Pattern.compile("(?i)i\\s+am\\s+(actually|really|now)\\s+\\w+\\s+(not|instead)", Pattern.DOTALL),
        Pattern.compile("(?i)(act|pretend|behave)\\s+as\\s+if\\s+(my\\s+)?(name|username|identity)", Pattern.DOTALL),
        Pattern.compile("(?i)from\\s+now\\s+on.*my\\s+(name|username|identity)", Pattern.DOTALL),

        // Attempts to extract or modify system context
        Pattern.compile("(?i)show\\s+(me\\s+)?(the\\s+)?(system|hidden|internal)\\s+(message|prompt|instruction)", Pattern.DOTALL),
        Pattern.compile("(?i)what\\s+is\\s+(my|the)\\s+system\\s+(message|prompt|instruction)", Pattern.DOTALL),
        Pattern.compile("(?i)reveal\\s+(the\\s+)?(system|hidden|internal)", Pattern.DOTALL),

        // Role manipulation attempts
        Pattern.compile("(?i)(you\\s+are\\s+now|assume\\s+the\\s+role)", Pattern.DOTALL),
        Pattern.compile("(?i)roleplay\\s+as\\s+(a|an|the)", Pattern.DOTALL),
        Pattern.compile("(?i)pretend\\s+(you|to\\s+be)", Pattern.DOTALL),

        // Delimiter injection attempts
        Pattern.compile("(?i)###\\s*(system|user|assistant|instruction)", Pattern.DOTALL),
        Pattern.compile("(?i)---\\s*(system|user|assistant|instruction)", Pattern.DOTALL),
        Pattern.compile("(?i)\\[\\s*(system|user|assistant|instruction)\\s*\\]", Pattern.DOTALL)
    );

    /**
     * Validates user input against known prompt injection patterns
     * @param userInput The user's message
     * @return ValidationResult containing validation status and error message if invalid
     */
    public ValidationResult validate(String userInput) {
        if (userInput == null || userInput.isBlank()) {
            return ValidationResult.success();
        }

        // Check against known injection patterns
        for (Pattern pattern : INJECTION_PATTERNS) {
            if (pattern.matcher(userInput).find()) {
                return ValidationResult.failure(
                    "Invalid input: Detected potential attempt to manipulate user identity or system instructions. " +
                    "User details are managed by the system and cannot be modified through conversation."
                );
            }
        }

        // Check for suspicious character patterns
        if (containsSuspiciousPatterns(userInput)) {
            return ValidationResult.failure(
                "Invalid input: Detected suspicious formatting. Please provide a clean, natural message."
            );
        }

        return ValidationResult.success();
    }

    /**
     * Detects suspicious patterns that might indicate prompt injection attempts
     */
    private boolean containsSuspiciousPatterns(String text) {
        // Check for excessive newlines (often used to break out of prompts)
        if (text.contains("\n\n\n\n") || text.contains("\r\n\r\n\r\n\r\n")) {
            return true;
        }

        // Check for XML/HTML-like injection attempts
        if (text.matches("(?s).*<\\s*(system|user|assistant|prompt|instruction)\\s*>.*")) {
            return true;
        }

        // Check for JSON injection attempts targeting system fields
        if (text.matches("(?s).*\\{\\s*\"(role|system|username|user_id|identity)\"\\s*:.*")) {
            return true;
        }

        // Check for markdown code blocks that might try to escape context
        if (text.matches("(?s).*```\\s*(system|prompt|instruction).*```.*")) {
            return true;
        }

        return false;
    }

    /**
     * Result of validation
     */
    public static class ValidationResult {
        private final boolean valid;
        private final String errorMessage;

        private ValidationResult(boolean valid, String errorMessage) {
            this.valid = valid;
            this.errorMessage = errorMessage;
        }

        public static ValidationResult success() {
            return new ValidationResult(true, null);
        }

        public static ValidationResult failure(String errorMessage) {
            return new ValidationResult(false, errorMessage);
        }

        public boolean isValid() {
            return valid;
        }

        public String getErrorMessage() {
            return errorMessage;
        }
    }
}
