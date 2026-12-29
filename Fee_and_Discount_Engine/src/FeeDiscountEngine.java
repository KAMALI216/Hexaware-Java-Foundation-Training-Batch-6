
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;

// Student model class
class Student {

    private final int studentId;
    private String name;
    private double fee;
    private boolean earlyBird;
    private boolean sibling;
    private Double scholarshipAmount;

    public Student(int studentId, String name,
                   double fee, boolean earlyBird,
                   boolean sibling, Double scholarshipAmount) {

        this.studentId = studentId;
        this.name = name;
        this.fee = fee;
        this.earlyBird = earlyBird;
        this.sibling = sibling;
        this.scholarshipAmount = scholarshipAmount;
    }

    // Getters

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public double getFee() {
        return fee;
    }

    public boolean isEarlyBird() {
        return earlyBird;
    }

    public boolean hasSibling() {
        return sibling;
    }

    public Optional<Double> getScholarshipAmount() {
        return Optional.ofNullable(scholarshipAmount);
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public void setEarlyBird(boolean earlyBird) {
        this.earlyBird = earlyBird;
    }

    public void setSibling(boolean sibling) {
        this.sibling = sibling;
    }

    public void setScholarshipAmount(Double amount) {
        this.scholarshipAmount = amount;
    }
}


// TASK 1: Custom Functional Interface

@FunctionalInterface
interface DiscountRule {

    double apply(double fee);

    // Default method
    default DiscountRule combine(DiscountRule next) {
        return fee -> next.apply(this.apply(fee));
    }
}


// TASK 3: Procedural approach (before refactoring)

class ProceduralFeeCalculator {

    public double calculateFee(Student student) {

        double fee = student.getFee();

        if (student.isEarlyBird()) {
            fee = fee * 0.90;
        }

        if (student.hasSibling()) {
            fee = fee * 0.95;
        }

        if (student.getScholarshipAmount().isPresent()) {
            fee = fee - student.getScholarshipAmount().get();
        }

        return Math.max(0, fee);
    }
}


// TASK 3: Functional approach (after refactoring)

class FunctionalFeeCalculator {

    public double calculateFee(Student student) {

        UnaryOperator<Double> earlyBird =
                fee -> student.isEarlyBird()
                        ? fee * 0.90 : fee;

        UnaryOperator<Double> sibling =
                fee -> student.hasSibling()
                        ? fee * 0.95 : fee;

        UnaryOperator<Double> scholarship =
                fee -> fee - student
                        .getScholarshipAmount()
                        .orElse(0.0);

        Function<Double, Double> finalFee =
                earlyBird
                        .andThen(sibling)
                        .andThen(scholarship)
                        .andThen(FunctionalFeeCalculator::nonNegative);

        return finalFee.apply(student.getFee());
    }

    public static double nonNegative(double fee) {
        return Math.max(0, fee);
    }
}


// TASK 4: Supporting class for method references

class FeeReceipt {

    private final double amount;

    public FeeReceipt(double amount) {
        this.amount = amount;
    }

    public void printReceipt() {
        System.out.printf("Receipt amount: %.2f%n", amount);
    }
}


// TASK 5: Optional misuse

class BadOptionalExample {

    // Misuse 1: Optional as a field
    private Optional<Double> scholarship =
            Optional.empty();

    // Misuse 2: Optional as a parameter
    public void setScholarship(Optional<Double> scholarship) {
        this.scholarship = scholarship;
    }

    // Misuse 3: isPresent followed by get
    public double getAmount() {

        if (scholarship.isPresent()) {
            return scholarship.get();
        }

        return 0.0;
    }
}


// TASK 5: Correct Optional usage

class GoodOptionalExample {

    // Use normal field
    private Double scholarship;

    // Use normal parameter
    public void setScholarship(Double scholarship) {
        this.scholarship = scholarship;
    }

    // Optional as return type
    public Optional<Double> getScholarship() {
        return Optional.ofNullable(scholarship);
    }

    public double getAmount() {
        return getScholarship().orElse(0.0);
    }
}


// Main class

public class FeeDiscountEngine {

    // Static method for method reference
    public static double earlyBirdDiscount(double fee) {
        return fee * 0.90;
    }

    public static void main(String[] args) {

        double originalFee = 20000.0;


        System.out.println("===== TASK 1 =====");

        DiscountRule earlyBird =
                fee -> fee * 0.90;

        DiscountRule sibling =
                fee -> fee * 0.95;

        DiscountRule scholarship =
                fee -> fee - 2000;

        System.out.println("Original Fee: " + originalFee);

        System.out.println("Early Bird: "
                + earlyBird.apply(originalFee));

        System.out.println("Sibling: "
                + sibling.apply(originalFee));

        System.out.println("Scholarship: "
                + scholarship.apply(originalFee));

        // Using default method
        DiscountRule combined =
                earlyBird
                        .combine(sibling)
                        .combine(scholarship);

        System.out.println("Combined Fee: "
                + combined.apply(originalFee));



        System.out.println("\n===== TASK 2 =====");

        Function<Double, Double> earlyBirdFunction =
                earlyBird::apply;

        Function<Double, Double> siblingFunction =
                sibling::apply;

        Function<Double, Double> scholarshipFunction =
                scholarship::apply;

        // andThen: left to right
        Function<Double, Double> order1 =
                earlyBirdFunction
                        .andThen(siblingFunction)
                        .andThen(scholarshipFunction);

        // compose: right to left
        Function<Double, Double> order2 =
                earlyBirdFunction
                        .compose(siblingFunction)
                        .compose(scholarshipFunction);

        System.out.printf("andThen result: %.2f%n",
                order1.apply(originalFee));

        System.out.printf("compose result: %.2f%n",
                order2.apply(originalFee));

        // compose with same execution order as order1
        Function<Double, Double> order3 =
                scholarshipFunction
                        .compose(siblingFunction)
                        .compose(earlyBirdFunction);

        System.out.printf("Equivalent compose result: %.2f%n",
                order3.apply(originalFee));



        System.out.println("\n===== TASK 3 =====");

        List<Student> students = new ArrayList<>();

        students.add(new Student(
                101, "Anita", 20000,
                true, true, 2000.0));

        students.add(new Student(
                102, "Divya", 20000,
                true, false, null));

        students.add(new Student(
                103, "Karthik", 20000,
                false, true, 1000.0));

        students.add(new Student(
                104, "Meera", 20000,
                false, false, null));

        ProceduralFeeCalculator oldCalculator =
                new ProceduralFeeCalculator();

        FunctionalFeeCalculator newCalculator =
                new FunctionalFeeCalculator();

        for (Student student : students) {

            double oldFee =
                    oldCalculator.calculateFee(student);

            double newFee =
                    newCalculator.calculateFee(student);

            System.out.println("Student: "
                    + student.getName());

            System.out.printf("Procedural Fee: %.2f%n",
                    oldFee);

            System.out.printf("Functional Fee: %.2f%n",
                    newFee);

            System.out.println("Same Result: "
                    + (Math.abs(oldFee - newFee) < 0.000001));

            System.out.println("-------------------");
        }



        System.out.println("\n===== TASK 4 =====");

        Student student = students.get(0);

        // 1. Static method reference
        Function<Double, Double> staticRef =
                FeeDiscountEngine::earlyBirdDiscount;

        System.out.println("Static Reference: "
                + staticRef.apply(student.getFee()));

        // 2. Bound instance method reference
        Function<Student, Double> boundRef =
                newCalculator::calculateFee;

        double finalFee = boundRef.apply(student);

        System.out.println("Bound Reference: "
                + finalFee);

        // 3. Unbound instance method reference
        Function<Student, String> unboundRef =
                Student::getName;

        System.out.println("Unbound Reference: "
                + unboundRef.apply(student));

        // 4. Constructor reference
        Function<Double, FeeReceipt> constructorRef =
                FeeReceipt::new;

        FeeReceipt receipt =
                constructorRef.apply(finalFee);

        Consumer<FeeReceipt> print =
                FeeReceipt::printReceipt;

        print.accept(receipt);



        System.out.println("\n===== TASK 5 =====");

        BadOptionalExample bad =
                new BadOptionalExample();

        bad.setScholarship(Optional.of(2000.0));

        System.out.println("Bad Optional Usage: "
                + bad.getAmount());

        GoodOptionalExample good =
                new GoodOptionalExample();

        good.setScholarship(2000.0);

        System.out.println("Correct Optional Usage: "
                + good.getAmount());

        good.setScholarship(null);

        System.out.println("Missing Scholarship: "
                + good.getAmount());

        // ifPresent instead of isPresent + get
        student.getScholarshipAmount()
                .ifPresent(amount ->
                        System.out.println(
                                "Available Scholarship: " + amount));

        // map and orElse
        String message = student.getScholarshipAmount()
                .map(amount -> "Scholarship: " + amount)
                .orElse("No Scholarship");

        System.out.println(message);
    }
}
