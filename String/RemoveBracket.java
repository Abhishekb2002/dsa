class RemoveBracket {

  public static void main(String[] args) {

    String str = "a+(b*c)-(d/e)";
    // String result = str.replaceAll("[()]", "");
    String result = "";

    for (int i = 0; i < str.length(); i++) {

      char ch = str.charAt(i);

      if (ch != '(' && ch != ')') {
        result += ch;
      }
    }

    System.out.println("Output: " + result);
  }
}