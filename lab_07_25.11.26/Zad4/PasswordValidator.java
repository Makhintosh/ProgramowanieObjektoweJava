package Zad4;

public class PasswordValidator {
    private class ValidationResult {
        private boolean valid;
        private String message;

        public ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
    }

    private ValidationResult validate(String password){
        if (password == null || password.length() < 8){
            return new ValidationResult(false, "Hasło musi mieć min. 8 znaków");
        }
        return new ValidationResult(true, "Hasło poprawne");
    }

    public boolean isValid(String password){
        return validate(password).valid;
    }

    public String getValidationMessage(String password) {
        return validate(password).message;
    }
}
