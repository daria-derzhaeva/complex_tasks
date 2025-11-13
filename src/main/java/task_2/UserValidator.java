package task_2;

import java.util.regex.Pattern;

public class UserValidator {
    public static boolean validationEnabled = true;
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$");


    public void validate(User user) {
        if (!validationEnabled) return;

        validateName(user.getName());
        validateAge(user.getAge());
        validateEmail(user.getEmail());
    }

    private void validateName(String name) {
        if (name == null || name.isEmpty())
            throw new InvalidUserException("Name mustn't be empty");
        if (!Character.isUpperCase(name.charAt(0)))
            throw new InvalidUserException("Name must start with uppercase character");
    }

    private void validateAge(int age) {
        if (age < 18 || age > 100)
            throw new InvalidUserException("Age must be between 18 and 100");
    }

    private void validateEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches())
            throw new InvalidUserException("Incorrect email format");
    }

}
