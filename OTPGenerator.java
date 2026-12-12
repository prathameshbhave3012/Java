import java.util.Random;

public class OTPGenerator
{
    public static void main(String[] args)
    {
        int otpLength = 6;
        String otp = generateOTP(otpLength);
        System.out.println("Generated OTP: " + otp);
    }

    public static String generateOTP(int length)
    {
        StringBuilder otp = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++)
        {
            int digit = random.nextInt(10); // Random digit between 0 and 9
            otp.append(digit);
        }

        return otp.toString();
    }
}
