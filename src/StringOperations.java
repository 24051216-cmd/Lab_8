import java.util.Scanner;

public class StringOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========= STRING OPERATIONS MENU =========");
            System.out.println("1. Change Case");
            System.out.println("2. Reverse String (Without Function)");
            System.out.println("3. Reverse String (Using Predefined Function)");
            System.out.println("4. Compare Two Strings");
            System.out.println("5. Insert One String into Another");
            System.out.println("6. Convert to Uppercase & Lowercase");
            System.out.println("7. Search Character Position");
            System.out.println("8. Check Palindrome");
            System.out.println("9. Count Words, Vowels & Consonants");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter a String: ");
                    String str1 = sc.nextLine();
                    String changed = "";

                    for (int i = 0; i < str1.length(); i++) {
                        char ch = str1.charAt(i);
                        if (Character.isUpperCase(ch))
                            changed += Character.toLowerCase(ch);
                        else
                            changed += Character.toUpperCase(ch);
                    }

                    System.out.println("After changing case: " + changed);
                    break;

                case 2:
                    System.out.print("Enter a String: ");
                    String str2 = sc.nextLine();
                    String rev = "";

                    for (int i = str2.length() - 1; i >= 0; i--) {
                        rev += str2.charAt(i);
                    }

                    System.out.println("Reversed string: " + rev);
                    break;

                case 3:
                    System.out.print("Enter a String: ");
                    String str3 = sc.nextLine();
                    String rev2 = new StringBuilder(str3).reverse().toString();
                    System.out.println("Reversed string: " + rev2);
                    break;

                case 4:
                    System.out.print("Enter first String: ");
                    String s1 = sc.nextLine();
                    System.out.print("Enter second String: ");
                    String s2 = sc.nextLine();

                    int diff = s1.compareTo(s2);
                    System.out.println("Difference between ASCII value: " + diff);
                    break;

                case 5:
                    System.out.print("Enter first String: ");
                    String mainStr = sc.nextLine();
                    System.out.print("Enter string to insert: ");
                    String insertStr = sc.nextLine();

                    String result = mainStr + " " + insertStr;
                    System.out.println("After insertion: " + result);
                    break;

                case 6:
                    System.out.print("Enter a String: ");
                    String str4 = sc.nextLine();

                    System.out.println("Uppercase: " + str4.toUpperCase());
                    System.out.println("Lowercase: " + str4.toLowerCase());
                    break;

                case 7:
                    System.out.print("Enter a String: ");
                    String str5 = sc.nextLine();
                    System.out.print("Enter a character: ");
                    char ch = sc.next().charAt(0);

                    int pos = str5.indexOf(ch);

                    if (pos != -1)
                        System.out.println("Position of entered character: " + pos);
                    else
                        System.out.println("Entered character is not present");
                    break;

                case 8:
                    System.out.print("Enter a String: ");
                    String str6 = sc.nextLine();

                    String original = str6.replaceAll("\\s+", "").toLowerCase();
                    String reversed = new StringBuilder(original).reverse().toString();

                    if (original.equals(reversed))
                        System.out.println("Entered string is palindrome");
                    else
                        System.out.println("Entered string is not a palindrome");
                    break;

                case 9:
                    System.out.print("Enter a String: ");
                    String sentence = sc.nextLine();

                    String[] words = sentence.trim().split("\\s+");
                    int wordCount = words.length;

                    int vowels = 0, consonants = 0;
                    sentence = sentence.toLowerCase();

                    for (int i = 0; i < sentence.length(); i++) {
                        char c = sentence.charAt(i);

                        if (c >= 'a' && c <= 'z') {
                            if ("aeiou".indexOf(c) != -1)
                                vowels++;
                            else
                                consonants++;
                        }
                    }

                    System.out.println("No. of words: " + wordCount);
                    System.out.println("No. of vowels: " + vowels);
                    System.out.println("No. of consonants: " + consonants);
                    break;

                case 10:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 10);

        sc.close();
    }
}
