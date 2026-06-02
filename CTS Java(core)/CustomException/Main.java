package CustomException;

import java.util.Scanner;

public class Main {

    static void validateAge(int userAge)
            throws InvalidAgeException {

        if(userAge < 18) {
            throw new InvalidAgeException(
                    "Age must be 18 or above");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter age: ");
        int enteredAge = input.nextInt();

        try {
            validateAge(enteredAge);
            System.out.println("Eligible");
        }
        catch (InvalidAgeException error) {
            System.out.println(error.getMessage());
        }
    }
}
