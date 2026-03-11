class AgeVerify extends java.lang.Exception {
    AgeVerify(String message) {
        super(message);
    }
}

public class Custom {
    void checkAge(int age) throws AgeVerify {
        if (age < 18) {
            throw new AgeVerify("You cannot vote");
        } else {
            System.out.println("You can vote");
        }
    }

    public static void main(String[] args) {
        Custom c = new Custom();
        try {
            c.checkAge(18);
        } catch (AgeVerify e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
}
