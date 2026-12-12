import java.util.Random;

public class RandomPasswordGenerator
{
    public static void main(String[] args)
    {
        int passwordLength = 10;
        String password = generateRandomPassword(passwordLength);
        System.out.println("Generated Random Password: " + password);
    }

    public static String generateRandomPassword(int length) {
        String upperCaseChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerCaseChars = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";

        String allCharacters = upperCaseChars + lowerCaseChars + digits;
        Random random = new Random();

        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) 
        {
            int randomIndex = random.nextInt(allCharacters.length());
            password.append(allCharacters.charAt(randomIndex));
        }

        return password.toString();
    }
}
