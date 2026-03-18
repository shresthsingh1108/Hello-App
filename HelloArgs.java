public class HelloArgs {
    public static void main(String[] args) {

        if (args.length > 0) {
            // Enhanced for loop to print each argument
            for (String arg : args) {
                System.out.println("Hello " + arg);
            }
        } else {
            // Default message if no arguments are passed
            System.out.println("Hello World (No arguments provided)");
        }
    }
}