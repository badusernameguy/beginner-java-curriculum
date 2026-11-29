import java.util.Random;

public class Problems {
    public static void main(String[] args) {
        // Problem 1
        // Create an array of 3 operating systems.
        // Print the last one using length.
        String[] os = ["IOS", "Windows", "Linux"];
        System.out.println(os[os.length-1]);

        // Problem 2
        // Create an array of 4 school subjects.
        // Print the second subject.
        String[] subjects = ["math", "english", "science", "history"];
        System.out.println(subjects[1]);

        // Problem 3
        // Create an array of 5 error codes.
        // Print how many there are.
        String[] errors= ["404", "400", "401", "403"];
        System.out.println(errors.length);

        // Problem 4
        // Create an array of 4 programming languages.
        // Print a random one.
        String[] lang = ["Lua", "C++", "Chicken", "Typescript"];
        int index = random.nextInt(lang.length);
        System.out.println(lang[index]);
        
        // Problem 5
        // Create an array of 6 passwords.
        // Print the one in the middle using length.
        String[] passwords = ["pass1", "pass2", "pass3", "pass4"];
        int indexs = passwords.length/2;
        System.out.println(passwords[indexs]);

        
    }
}
