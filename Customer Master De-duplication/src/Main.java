import java.util.HashSet;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // TASK 1: Duplicate removal

        System.out.println(" Duplicate Removal");

        Customer c1 = new Customer("Kavya@gmail.com");
        Customer c2 = new Customer("KAVYA@GMAIL.COM");
        Customer c3 = new Customer("  kavya@gmail.com  ");
        Customer c4 = new Customer("arthi@gmail.com");

        HashSet<Customer> customers = new HashSet<>();

        customers.add(c1);
        customers.add(c2);
        customers.add(c3);
        customers.add(c4);

        System.out.println("Total customers: 4");
        System.out.println("Unique customers: " + customers.size());

        for (Customer c : customers) {
            System.out.println(c);
        }

        System.out.println("Equals: " + c1.equals(c2));

        System.out.println("Same hashCode: "
                + (c1.hashCode() == c2.hashCode()));


        // TASK 2: Record

        System.out.println("\n Record");

        CustomerRecord r1 =
                new CustomerRecord("Anita@gmail.com");

        CustomerRecord r2 =
                new CustomerRecord("ANITA@GMAIL.COM");

        System.out.println(r1);

        System.out.println("Record equals: " + r1.equals(r2));

        System.out.println("Same hashCode: "
                + (r1.hashCode() == r2.hashCode()));




        System.out.println("\nString Cleaning ");

        System.out.println(StringUtil.trim("  Anita  "));

        System.out.println(
                StringUtil.normalize(" ANITA@GMAIL.COM "));

        System.out.println(
                Arrays.toString(StringUtil.splitName("Anita Kumar")));

        System.out.println(
                StringUtil.maskPhone("9876543210"));




        System.out.println("\nImmutability");

        String name = "anita";

        name.toUpperCase();

        System.out.println(name);

        name = name.toUpperCase();

        System.out.println(name);


        // String constant pool

        System.out.println("\ntring Pool");

        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));




        System.out.println("\n Notification ");

        Notifier email = new EmailNotifier();
        Notifier sms = new SmsNotifier();

        email.notifyCustomer();
        sms.notifyCustomer();

        System.out.println(
                Notifier.format("Welcome Anita"));




        System.out.println("\nMarker Interface");

        System.out.println(c1 instanceof Verified);




        System.out.println("\nFunctional Interface");

        CustomerValidator validator =
                value -> value.contains("@");

        System.out.println(
                validator.validate("anita@gmail.com"));

        System.out.println(
                validator.validate("anita"));
    }
}