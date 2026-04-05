package String;

public class PasswordStreangth {

  public static void main(String[] args) {

    String password = "Abc@1234";

    boolean upper = false, lower = false, digit = false, special = false;

    for (char c : password.toCharArray()) {

      if (Character.isUpperCase(c))
        upper = true;
      else if (Character.isLowerCase(c))
        lower = true;
      else if (Character.isDigit(c))
        digit = true;
      else
        special = true;
    }

    if (upper && lower && digit && special && password.length() >= 8)
      System.out.println("Strong Password");
    else
      System.out.println("Weak Password");
  }
}