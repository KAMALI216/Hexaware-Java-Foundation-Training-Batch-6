package util;

public class Guard {
    private Guard(){}

    public  static String validationPolicyNumber(String value)
    {
        if (value==null || value.isBlank())
        {
            throw  new IllegalArgumentException("Policy Number cannot be empty");
        }
        if (!value.matches("POL-[0-9]{3}"))
        {
            throw  new IllegalArgumentException("Policy Number must be in  POL-001 format");
        }
    return value;
    }

}
