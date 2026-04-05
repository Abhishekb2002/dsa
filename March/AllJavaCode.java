import java.util.*;

// ============================================================
//  ALL UNIQUE JAVA PROGRAMS from Abhishekb2002/Java_Leetcode
//  (Duplicates removed – one clean version per concept)
// ============================================================

public class AllJavaCode {

  // ─────────────────────────────────────────────
  // 1. HELLO WORLD / BASIC OUTPUT
  // ─────────────────────────────────────────────
  static void helloWorld() {
    System.out.println("Hello, World!");
  }

  // ─────────────────────────────────────────────
  // 2. ADDITION OF TWO NUMBERS
  // ─────────────────────────────────────────────
  static void addition() {
    int a = 10, b = 20;
    System.out.println("Sum = " + (a + b));
  }

  // ─────────────────────────────────────────────
  // 3. ADDITION OF EVEN AND ODD NUMBERS IN ARRAY
  // ─────────────────────────────────────────────
  static void additionEvenOdd() {
    int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
    int evenSum = 0, oddSum = 0;
    for (int n : arr) {
      if (n % 2 == 0)
        evenSum += n;
      else
        oddSum += n;
    }
    System.out.println("Even Sum = " + evenSum + ", Odd Sum = " + oddSum);
  }

  // ─────────────────────────────────────────────
  // 4. ARMSTRONG NUMBER CHECK (e.g. 153 = 1³+5³+3³)
  // ─────────────────────────────────────────────
  static boolean isArmstrong(int n) {
    int original = n, sum = 0, digits = String.valueOf(n).length();
    while (n > 0) {
      int d = n % 10;
      sum += (int) Math.pow(d, digits);
      n /= 10;
    }
    return sum == original;
  }

  static void armstrongDemo() {
    int[] tests = { 153, 370, 371, 407, 100 };
    for (int t : tests)
      System.out.println(t + " -> Armstrong? " + isArmstrong(t));
  }

  // ─────────────────────────────────────────────
  // 5. ANAGRAM CHECK
  // ─────────────────────────────────────────────
  static boolean isAnagram(String s1, String s2) {
    char[] a = s1.toLowerCase().toCharArray();
    char[] b = s2.toLowerCase().toCharArray();
    Arrays.sort(a);
    Arrays.sort(b);
    return Arrays.equals(a, b);
  }

  static void anagramDemo() {
    System.out.println("listen/silent -> " + isAnagram("listen", "silent"));
    System.out.println("hello/world  -> " + isAnagram("hello", "world"));
  }

  // ─────────────────────────────────────────────
  // 6. ARRAY BASICS – PRINT, SUM, MAX, MIN, AVERAGE
  // ─────────────────────────────────────────────
  static void arrayBasics() {
    int[] arr = { 5, 3, 8, 1, 9, 2, 7 };
    int sum = 0, max = arr[0], min = arr[0];
    for (int v : arr) {
      sum += v;
      if (v > max)
        max = v;
      if (v < min)
        min = v;
    }
    System.out.println("Array  : " + Arrays.toString(arr));
    System.out.println("Sum    : " + sum);
    System.out.println("Max    : " + max);
    System.out.println("Min    : " + min);
    System.out.printf("Average: %.2f%n", (double) sum / arr.length);
  }

  // ─────────────────────────────────────────────
  // 7. ARRAYLIST OPERATIONS
  // ─────────────────────────────────────────────
  static void arrayListDemo() {
    ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
    list.add(60);
    list.remove(Integer.valueOf(30));
    System.out.println("ArrayList: " + list);
    System.out.println("Size: " + list.size());
    Collections.sort(list, Collections.reverseOrder());
    System.out.println("Sorted (desc): " + list);
  }

  // ─────────────────────────────────────────────
  // 8. BINARY SEARCH
  // ─────────────────────────────────────────────
  static int binarySearch(int[] arr, int target) {
    int lo = 0, hi = arr.length - 1;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      if (arr[mid] == target)
        return mid;
      else if (arr[mid] < target)
        lo = mid + 1;
      else
        hi = mid - 1;
    }
    return -1;
  }

  static void binarySearchDemo() {
    int[] arr = { 1, 3, 5, 7, 9, 11, 13 };
    System.out.println("Index of 7  : " + binarySearch(arr, 7));
    System.out.println("Index of 10 : " + binarySearch(arr, 10));
  }

  // ─────────────────────────────────────────────
  // 9. BINOMIAL COEFFICIENT C(n, r)
  // ─────────────────────────────────────────────
  static long binomialCoeff(int n, int r) {
    if (r == 0 || r == n)
      return 1;
    return binomialCoeff(n - 1, r - 1) + binomialCoeff(n - 1, r);
  }

  static void binomialDemo() {
    System.out.println("C(5,2) = " + binomialCoeff(5, 2));
    System.out.println("C(6,3) = " + binomialCoeff(6, 3));
  }

  // ─────────────────────────────────────────────
  // 10. BUY AND SELL STOCK – MAX PROFIT (LeetCode 121)
  // ─────────────────────────────────────────────
  static int maxProfit(int[] prices) {
    int minPrice = Integer.MAX_VALUE, maxPro = 0;
    for (int p : prices) {
      minPrice = Math.min(minPrice, p);
      maxPro = Math.max(maxPro, p - minPrice);
    }
    return maxPro;
  }

  static void stockDemo() {
    int[] prices = { 7, 1, 5, 3, 6, 4 };
    System.out.println("Max Profit: " + maxProfit(prices));
  }

  // ─────────────────────────────────────────────
  // 11. SIMPLE CALCULATOR (using switch)
  // ─────────────────────────────────────────────
  static double calculate(double a, double b, char op) {
    switch (op) {
      case '+':
        return a + b;
      case '-':
        return a - b;
      case '*':
        return a * b;
      case '/':
        return b != 0 ? a / b : Double.NaN;
      default:
        return 0;
    }
  }

  static void calculatorDemo() {
    System.out.println("10 + 3 = " + calculate(10, 3, '+'));
    System.out.println("10 / 3 = " + calculate(10, 3, '/'));
  }

  // ─────────────────────────────────────────────
  // 12. CHARACTER COUNT IN A STRING
  // ─────────────────────────────────────────────
  static void charCount(String s) {
    Map<Character, Integer> map = new LinkedHashMap<>();
    for (char c : s.toCharArray())
      map.merge(c, 1, Integer::sum);
    System.out.println("Character counts in \"" + s + "\": " + map);
  }

  // ─────────────────────────────────────────────
  // 13. CHECK PALINDROME STRING
  // ─────────────────────────────────────────────
  static boolean isPalindrome(String s) {
    String rev = new StringBuilder(s).reverse().toString();
    return s.equalsIgnoreCase(rev);
  }

  static void palindromeDemo() {
    System.out.println("madam   -> " + isPalindrome("madam"));
    System.out.println("hello   -> " + isPalindrome("hello"));
  }

  // ─────────────────────────────────────────────
  // 14. CHECK UPPERCASE / LOWERCASE CHARACTERS
  // ─────────────────────────────────────────────
  static void checkCase(String s) {
    int upper = 0, lower = 0;
    for (char c : s.toCharArray()) {
      if (Character.isUpperCase(c))
        upper++;
      else if (Character.isLowerCase(c))
        lower++;
    }
    System.out.println("\"" + s + "\" -> Uppercase: " + upper + ", Lowercase: " + lower);
  }

  // ─────────────────────────────────────────────
  // 15. CLONE / COPY OBJECT DEMO
  // ─────────────────────────────────────────────
  static class Student implements Cloneable {
    String name;
    int age;

    Student(String name, int age) {
      this.name = name;
      this.age = age;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
      return super.clone();
    }

    @Override
    public String toString() {
      return name + "(" + age + ")";
    }
  }

  static void cloneDemo() throws CloneNotSupportedException {
    Student s1 = new Student("Alice", 20);
    Student s2 = (Student) s1.clone();
    s2.name = "Bob";
    System.out.println("Original: " + s1 + ", Clone: " + s2);
  }

  // ─────────────────────────────────────────────
  // 16. COMMON FACTORS OF TWO NUMBERS
  // ─────────────────────────────────────────────
  static void commonFactors(int a, int b) {
    System.out.print("Common factors of " + a + " and " + b + ": ");
    int limit = Math.min(a, b);
    for (int i = 1; i <= limit; i++)
      if (a % i == 0 && b % i == 0)
        System.out.print(i + " ");
    System.out.println();
  }

  // ─────────────────────────────────────────────
  // 17. COUNT EVEN AND ODD NUMBERS IN ARRAY
  // ─────────────────────────────────────────────
  static void countEvenOdd(int[] arr) {
    int even = 0, odd = 0;
    for (int n : arr) {
      if (n % 2 == 0)
        even++;
      else
        odd++;
    }
    System.out.println("Even: " + even + ", Odd: " + odd);
  }

  // ─────────────────────────────────────────────
  // 18. COUNT WHITESPACES IN A STRING
  // ─────────────────────────────────────────────
  static void countWhitespace(String s) {
    long count = s.chars().filter(c -> c == ' ').count();
    System.out.println("Whitespaces in \"" + s + "\": " + count);
  }

  // ─────────────────────────────────────────────
  // 19. DECIMAL TO BINARY
  // ─────────────────────────────────────────────
  static void decimalToBinary(int n) {
    System.out.println(n + " in binary = " + Integer.toBinaryString(n));
  }

  // ─────────────────────────────────────────────
  // 20. DECIMAL TO OCTAL
  // ─────────────────────────────────────────────
  static void decimalToOctal(int n) {
    System.out.println(n + " in octal = " + Integer.toOctalString(n));
  }

  // ─────────────────────────────────────────────
  // 21. DECREASING ORDER USING RECURSION
  // ─────────────────────────────────────────────
  static void decreasing(int n) {
    if (n == 0)
      return;
    System.out.print(n + " ");
    decreasing(n - 1);
  }

  // ─────────────────────────────────────────────
  // 22. DISPLAY ARRAY IN REVERSE
  // ─────────────────────────────────────────────
  static void displayReverse(int[] arr) {
    System.out.print("Reversed: ");
    for (int i = arr.length - 1; i >= 0; i--)
      System.out.print(arr[i] + " ");
    System.out.println();
  }

  // ─────────────────────────────────────────────
  // 23. DISPLAY ODD FACTORS OF A NUMBER
  // ─────────────────────────────────────────────
  static void displayOddFactors(int n) {
    System.out.print("Odd factors of " + n + ": ");
    for (int i = 1; i <= n; i++)
      if (n % i == 0 && i % 2 != 0)
        System.out.print(i + " ");
    System.out.println();
  }

  // ─────────────────────────────────────────────
  // 24. DISTINCT COUNT AND DUPLICATE ELEMENTS
  // ─────────────────────────────────────────────
  static void distinctAndDuplicates(int[] arr) {
    Map<Integer, Integer> freq = new LinkedHashMap<>();
    for (int n : arr)
      freq.merge(n, 1, Integer::sum);
    System.out.print("Duplicates: ");
    freq.forEach((k, v) -> {
      if (v > 1)
        System.out.print(k + "(x" + v + ") ");
    });
    System.out.println("\nDistinct count: " + freq.size());
  }

  // ─────────────────────────────────────────────
  // 25. EVEN FACTORS OF A NUMBER
  // ─────────────────────────────────────────────
  static void evenFactors(int n) {
    System.out.print("Even factors of " + n + ": ");
    for (int i = 1; i <= n; i++)
      if (n % i == 0 && i % 2 == 0)
        System.out.print(i + " ");
    System.out.println();
  }

  // ─────────────────────────────────────────────
  // 26. EVEN-ODD ARRANGE BY INDEX
  // (even index -> even numbers, odd index -> odd numbers)
  // ─────────────────────────────────────────────
  static void evenOddArrangeByIndex(int[] arr) {
    int[] res = new int[arr.length];
    int ei = 0, oi = 1;
    for (int n : arr) {
      if (n % 2 == 0) {
        if (ei < arr.length) {
          res[ei] = n;
          ei += 2;
        }
      } else {
        if (oi < arr.length) {
          res[oi] = n;
          oi += 2;
        }
      }
    }
    System.out.println("EvenOdd Arranged: " + Arrays.toString(res));
  }

  // ─────────────────────────────────────────────
  // 27. FIBONACCI SERIES (iterative)
  // ─────────────────────────────────────────────
  static void fibonacci(int n) {
    int a = 0, b = 1;
    System.out.print("Fibonacci(" + n + "): ");
    for (int i = 0; i < n; i++) {
      System.out.print(a + " ");
      int c = a + b;
      a = b;
      b = c;
    }
    System.out.println();
  }

  // ─────────────────────────────────────────────
  // 28. ALL FACTORS OF A NUMBER
  // ─────────────────────────────────────────────
  static void allFactors(int n) {
    System.out.print("Factors of " + n + ": ");
    for (int i = 1; i <= n; i++)
      if (n % i == 0)
        System.out.print(i + " ");
    System.out.println();
  }

  // ─────────────────────────────────────────────
  // 29. PRODUCT OF ALL FACTORS
  // ─────────────────────────────────────────────
  static void factorMultiplication(int n) {
    long product = 1;
    for (int i = 1; i <= n; i++)
      if (n % i == 0)
        product *= i;
    System.out.println("Product of factors of " + n + " = " + product);
  }

  // ─────────────────────────────────────────────
  // 30. SORT FIRST HALF ASCENDING, SECOND HALF DESCENDING
  // ─────────────────────────────────────────────
  static void firstAscLastDesc(int[] arr) {
    Arrays.sort(arr);
    int mid = arr.length / 2;
    int[] res = new int[arr.length];
    System.arraycopy(arr, 0, res, 0, mid);
    for (int i = mid, j = arr.length - 1; i < arr.length; i++, j--)
      res[i] = arr[j];
    System.out.println("First-Asc Last-Desc: " + Arrays.toString(res));
  }

  // ─────────────────────────────────────────────
  // 31. HAPPY NUMBER (LeetCode 202)
  // ─────────────────────────────────────────────
  static boolean isHappy(int n) {
    Set<Integer> seen = new HashSet<>();
    while (n != 1) {
      int sum = 0;
      while (n > 0) {
        int d = n % 10;
        sum += d * d;
        n /= 10;
      }
      n = sum;
      if (!seen.add(n))
        return false;
    }
    return true;
  }

  static void happyNumberDemo() {
    System.out.println("19 happy? " + isHappy(19));
    System.out.println("20 happy? " + isHappy(20));
  }

  // ─────────────────────────────────────────────
  // 32. HASHMAP DEMO – FREQUENCY COUNT
  // ─────────────────────────────────────────────
  static void hashmapDemo() {
    int[] arr = { 1, 2, 2, 3, 3, 3, 4 };
    HashMap<Integer, Integer> map = new HashMap<>();
    for (int n : arr)
      map.merge(n, 1, Integer::sum);
    System.out.println("Frequency Map: " + map);
  }

  // ─────────────────────────────────────────────
  // 33. INCREASING ORDER USING RECURSION
  // ─────────────────────────────────────────────
  static void increasing(int n, int max) {
    if (n > max)
      return;
    System.out.print(n + " ");
    increasing(n + 1, max);
  }

  // ─────────────────────────────────────────────
  // 34. INDEX OF CHARACTER IN STRING
  // ─────────────────────────────────────────────
  static void indexString(String s, char target) {
    System.out.println("Index of '" + target + "' in \"" + s + "\": " + s.indexOf(target));
  }

  // ─────────────────────────────────────────────
  // 35. KADANE'S ALGORITHM – MAXIMUM SUBARRAY SUM (LeetCode 53)
  // ─────────────────────────────────────────────
  static int kadane(int[] arr) {
    int maxSum = arr[0], cur = arr[0];
    for (int i = 1; i < arr.length; i++) {
      cur = Math.max(arr[i], cur + arr[i]);
      maxSum = Math.max(maxSum, cur);
    }
    return maxSum;
  }

  static void kadaneDemo() {
    int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
    System.out.println("Max Subarray Sum (Kadane): " + kadane(arr));
  }

  // ─────────────────────────────────────────────
  // 36. LONGEST PALINDROMIC SUBSTRING (LeetCode 5)
  // ─────────────────────────────────────────────
  static String longestPalindrome(String s) {
    if (s.isEmpty())
      return "";
    int start = 0, maxLen = 1;
    for (int i = 0; i < s.length(); i++) {
      for (int[] bound : new int[][] { { i, i }, { i, i + 1 } }) {
        int lo = bound[0], hi = bound[1];
        while (lo >= 0 && hi < s.length() && s.charAt(lo) == s.charAt(hi)) {
          lo--;
          hi++;
        }
        if (hi - lo - 1 > maxLen) {
          maxLen = hi - lo - 1;
          start = lo + 1;
        }
      }
    }
    return s.substring(start, start + maxLen);
  }

  static void longestPalindromeDemo() {
    System.out.println("Longest Palindrome in 'babad': " + longestPalindrome("babad"));
    System.out.println("Longest Palindrome in 'cbbd' : " + longestPalindrome("cbbd"));
  }

  // ─────────────────────────────────────────────
  // 37. LEFT ARRAY ROTATION BY K
  // ─────────────────────────────────────────────
  static int[] leftRotate(int[] arr, int k) {
    int n = arr.length;
    k %= n;
    int[] res = new int[n];
    for (int i = 0; i < n; i++)
      res[i] = arr[(i + k) % n];
    return res;
  }

  static void rotateDemo() {
    int[] arr = { 1, 2, 3, 4, 5 };
    System.out.println("Left Rotate by 2: " + Arrays.toString(leftRotate(arr, 2)));
  }

  // ─────────────────────────────────────────────
  // 38. MIN/SUM/PRODUCT OF TWO ARRAYS (using Collections)
  // ─────────────────────────────────────────────
  static void twoArrayOps() {
    Integer[] a = { 3, 1, 4, 1, 5 };
    Integer[] b = { 9, 2, 6, 5, 3 };
    List<Integer> la = Arrays.asList(a), lb = Arrays.asList(b);
    int sum1 = la.stream().mapToInt(Integer::intValue).sum();
    int sum2 = lb.stream().mapToInt(Integer::intValue).sum();
    System.out.println("Sum A=" + sum1 + ", Sum B=" + sum2);
    System.out.println("Min A=" + Collections.min(la) + ", Min B=" + Collections.min(lb));
  }

  // ─────────────────────────────────────────────
  // 39. MATRIX SUM (2D array diagonal and total)
  // ─────────────────────────────────────────────
  static void matrixSum() {
    int[][] mat = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
    int total = 0, diag = 0;
    for (int i = 0; i < mat.length; i++)
      for (int j = 0; j < mat[i].length; j++) {
        total += mat[i][j];
        if (i == j)
          diag += mat[i][j];
      }
    System.out.println("Matrix Total=" + total + ", Diagonal Sum=" + diag);
  }

  // ─────────────────────────────────────────────
  // 40. LONGEST WORD IN A STRING
  // ─────────────────────────────────────────────
  static void maxWord(String sentence) {
    String[] words = sentence.split("\\s+");
    String max = "";
    for (String w : words)
      if (w.length() > max.length())
        max = w;
    System.out.println("Longest word: " + max);
  }

  // ─────────────────────────────────────────────
  // 41. MINIMUM ABSOLUTE DIFFERENCE PAIR
  // ─────────────────────────────────────────────
  static void minAbsDiff(int[] arr) {
    Arrays.sort(arr);
    int minDiff = Integer.MAX_VALUE, idx = 0;
    for (int i = 0; i < arr.length - 1; i++) {
      int diff = arr[i + 1] - arr[i];
      if (diff < minDiff) {
        minDiff = diff;
        idx = i;
      }
    }
    System.out.println("Min Abs Diff pair: (" + arr[idx] + ", " + arr[idx + 1] + ") = " + minDiff);
  }

  // ─────────────────────────────────────────────
  // 42. MINIMIZE HEIGHT DIFFERENCE OF ARRAY (add/subtract K)
  // ─────────────────────────────────────────────
  static int minimizeHeight(int[] arr, int k) {
    int n = arr.length;
    Arrays.sort(arr);
    int result = arr[n - 1] - arr[0];
    for (int i = 1; i < n; i++) {
      if (arr[i] - k < 0)
        continue;
      int minH = Math.min(arr[0] + k, arr[i] - k);
      int maxH = Math.max(arr[n - 1] - k, arr[i - 1] + k);
      result = Math.min(result, maxH - minH);
    }
    return result;
  }

  static void minimizeHeightDemo() {
    int[] arr = { 1, 5, 8, 10 };
    System.out.println("Minimize Height (k=2): " + minimizeHeight(arr, 2));
  }

  // ─────────────────────────────────────────────
  // 43. MISSING NUMBER IN ARRAY 0..N (LeetCode 268)
  // ─────────────────────────────────────────────
  static int missingNumber(int[] nums) {
    int n = nums.length, expected = n * (n + 1) / 2, actual = 0;
    for (int v : nums)
      actual += v;
    return expected - actual;
  }

  static void missingNumberDemo() {
    int[] arr = { 3, 0, 1 };
    System.out.println("Missing Number: " + missingNumber(arr));
  }

  // ─────────────────────────────────────────────
  // 44. NUMBER OF DAYS IN A MONTH
  // ─────────────────────────────────────────────
  static void daysInMonth(int month, int year) {
    int[] days = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
    boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    if (leap)
      days[1] = 29;
    System.out.println("Days in month " + month + "/" + year + " = " + days[month - 1]);
  }

  // ─────────────────────────────────────────────
  // 45. ODD / EVEN CHECK
  // ─────────────────────────────────────────────
  static void oddEven(int n) {
    System.out.println(n + " is " + (n % 2 == 0 ? "Even" : "Odd"));
  }

  // ─────────────────────────────────────────────
  // 46. PRINT ODD NUMBERS 1..N
  // ─────────────────────────────────────────────
  static void printOddNumbers(int n) {
    System.out.print("Odd numbers up to " + n + ": ");
    for (int i = 1; i <= n; i += 2)
      System.out.print(i + " ");
    System.out.println();
  }

  // ─────────────────────────────────────────────
  // 47. VALID PARENTHESES (LeetCode 20)
  // ─────────────────────────────────────────────
  static boolean isValidParentheses(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    for (char c : s.toCharArray()) {
      if (c == '(' || c == '{' || c == '[')
        stack.push(c);
      else {
        if (stack.isEmpty())
          return false;
        char top = stack.pop();
        if ((c == ')' && top != '(') ||
            (c == '}' && top != '{') ||
            (c == ']' && top != '['))
          return false;
      }
    }
    return stack.isEmpty();
  }

  static void parenthesesDemo() {
    System.out.println("\"()[]{}\" valid? " + isValidParentheses("()[]{}"));
    System.out.println("\"(]\"     valid? " + isValidParentheses("(]"));
  }

  // ─────────────────────────────────────────────
  // 48. PASSWORD STRENGTH CHECKER
  // ─────────────────────────────────────────────
  static String checkPassword(String pwd) {
    boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;
    for (char c : pwd.toCharArray()) {
      if (Character.isUpperCase(c))
        hasUpper = true;
      else if (Character.isLowerCase(c))
        hasLower = true;
      else if (Character.isDigit(c))
        hasDigit = true;
      else
        hasSpecial = true;
    }
    if (pwd.length() >= 8 && hasUpper && hasLower && hasDigit && hasSpecial)
      return "Strong";
    else if (pwd.length() >= 6 && (hasUpper || hasLower) && hasDigit)
      return "Medium";
    return "Weak";
  }

  static void passwordDemo() {
    System.out.println("\"Abc@1234\" -> " + checkPassword("Abc@1234"));
    System.out.println("\"abc123\"   -> " + checkPassword("abc123"));
    System.out.println("\"abc\"      -> " + checkPassword("abc"));
  }

  // ─────────────────────────────────────────────
  // 49. PAIR SUM = TARGET
  // ─────────────────────────────────────────────
  static void pairSum(int[] arr, int target) {
    Set<Integer> seen = new HashSet<>();
    System.out.print("Pairs summing to " + target + ": ");
    for (int n : arr) {
      int comp = target - n;
      if (seen.contains(comp))
        System.out.print("(" + comp + "," + n + ") ");
      seen.add(n);
    }
    System.out.println();
  }

  // ─────────────────────────────────────────────
  // 50. PRIME NUMBER CHECK
  // ─────────────────────────────────────────────
  static boolean isPrime(int n) {
    if (n < 2)
      return false;
    for (int i = 2; i <= Math.sqrt(n); i++)
      if (n % i == 0)
        return false;
    return true;
  }

  static void primeDemo() {
    System.out.print("Primes up to 30: ");
    for (int i = 2; i <= 30; i++)
      if (isPrime(i))
        System.out.print(i + " ");
    System.out.println();
  }

  // ─────────────────────────────────────────────
  // 51. REMOVE DUPLICATES FROM SORTED ARRAY
  // ─────────────────────────────────────────────
  static int removeDuplicates(int[] arr) {
    if (arr.length == 0)
      return 0;
    int k = 1;
    for (int i = 1; i < arr.length; i++)
      if (arr[i] != arr[i - 1])
        arr[k++] = arr[i];
    return k;
  }

  static void removeDupDemo() {
    int[] arr = { 1, 1, 2, 3, 3, 4, 5, 5 };
    int k = removeDuplicates(arr);
    System.out.println("After removing duplicates: " + Arrays.toString(Arrays.copyOf(arr, k)));
  }

  // ─────────────────────────────────────────────
  // 52. REMOVE WHITESPACE FROM STRING
  // ─────────────────────────────────────────────
  static void removeWhitespace(String s) {
    System.out.println("Without spaces: \"" + s.replaceAll("\\s+", "") + "\"");
  }

  // ─────────────────────────────────────────────
  // 53. MOVE ZEROS TO END (LeetCode 283)
  // ─────────────────────────────────────────────
  static void moveZerosToEnd(int[] arr) {
    int insertPos = 0;
    for (int n : arr)
      if (n != 0)
        arr[insertPos++] = n;
    while (insertPos < arr.length)
      arr[insertPos++] = 0;
    System.out.println("Zeros moved to end: " + Arrays.toString(arr));
  }

  // ─────────────────────────────────────────────
  // 54. REVERSE AN ARRAY
  // ─────────────────────────────────────────────
  static void reverseArray(int[] arr) {
    int lo = 0, hi = arr.length - 1;
    while (lo < hi) {
      int t = arr[lo];
      arr[lo++] = arr[hi];
      arr[hi--] = t;
    }
    System.out.println("Reversed Array: " + Arrays.toString(arr));
  }

  // ─────────────────────────────────────────────
  // 55. NON-REPEATING CHARACTER IN STRING
  // ─────────────────────────────────────────────
  static char firstNonRepeating(String s) {
    Map<Character, Integer> freq = new LinkedHashMap<>();
    for (char c : s.toCharArray())
      freq.merge(c, 1, Integer::sum);
    for (Map.Entry<Character, Integer> e : freq.entrySet())
      if (e.getValue() == 1)
        return e.getKey();
    return '\0';
  }

  static void nonRepeatCharDemo() {
    System.out.println("First non-repeating in \"leetcode\": " + firstNonRepeating("leetcode"));
  }

  // ─────────────────────────────────────────────
  // 56. NON-REPEATING NUMBER IN ARRAY
  // ─────────────────────────────────────────────
  static int nonRepeatingNumber(int[] arr) {
    int result = 0;
    for (int n : arr)
      result ^= n; // XOR trick
    return result;
  }

  static void nonRepeatNumDemo() {
    int[] arr = { 2, 3, 5, 4, 5, 3, 4 };
    System.out.println("Single (non-repeating) number: " + nonRepeatingNumber(arr));
  }

  // ─────────────────────────────────────────────
  // 57. NON-REPEATING DIGITS OF A NUMBER
  // ─────────────────────────────────────────────
  static void nonRepeatingDigits(int n) {
    String s = String.valueOf(n);
    Map<Character, Integer> freq = new LinkedHashMap<>();
    for (char c : s.toCharArray())
      freq.merge(c, 1, Integer::sum);
    System.out.print("Non-repeating digits in " + n + ": ");
    freq.forEach((k, v) -> {
      if (v == 1)
        System.out.print(k + " ");
    });
    System.out.println();
  }

  // ─────────────────────────────────────────────
  // MAIN – run all demos
  // ─────────────────────────────────────────────
  public static void main(String[] args) throws CloneNotSupportedException {
    System.out.println("=== 1.  Hello World ===");
    helloWorld();

    System.out.println("\n=== 2.  Addition ===");
    addition();

    System.out.println("\n=== 3.  Addition of Even/Odd ===");
    additionEvenOdd();

    System.out.println("\n=== 4.  Armstrong Numbers ===");
    armstrongDemo();

    System.out.println("\n=== 5.  Anagram ===");
    anagramDemo();

    System.out.println("\n=== 6.  Array Basics ===");
    arrayBasics();

    System.out.println("\n=== 7.  ArrayList Operations ===");
    arrayListDemo();

    System.out.println("\n=== 8.  Binary Search ===");
    binarySearchDemo();

    System.out.println("\n=== 9.  Binomial Coefficient ===");
    binomialDemo();

    System.out.println("\n=== 10. Buy & Sell Stock ===");
    stockDemo();

    System.out.println("\n=== 11. Calculator ===");
    calculatorDemo();

    System.out.println("\n=== 12. Character Count ===");
    charCount("programming");

    System.out.println("\n=== 13. Palindrome Check ===");
    palindromeDemo();

    System.out.println("\n=== 14. Uppercase/Lowercase Count ===");
    checkCase("HelloWorld");

    System.out.println("\n=== 15. Clone Demo ===");
    cloneDemo();

    System.out.println("\n=== 16. Common Factors ===");
    commonFactors(12, 18);

    System.out.println("\n=== 17. Count Even/Odd in Array ===");
    countEvenOdd(new int[] { 1, 2, 3, 4, 5, 6 });

    System.out.println("\n=== 18. Count Whitespace ===");
    countWhitespace("Hello World from Java");

    System.out.println("\n=== 19. Decimal to Binary ===");
    decimalToBinary(25);

    System.out.println("\n=== 20. Decimal to Octal ===");
    decimalToOctal(25);

    System.out.println("\n=== 21. Decreasing Order Recursion ===");
    decreasing(5);
    System.out.println();

    System.out.println("\n=== 22. Display Reverse ===");
    displayReverse(new int[] { 1, 2, 3, 4, 5 });

    System.out.println("\n=== 23. Display Odd Factors ===");
    displayOddFactors(30);

    System.out.println("\n=== 24. Distinct Count & Duplicates ===");
    distinctAndDuplicates(new int[] { 1, 2, 2, 3, 3, 3, 4, 5, 5 });

    System.out.println("\n=== 25. Even Factors ===");
    evenFactors(24);

    System.out.println("\n=== 26. Even-Odd Arrange by Index ===");
    evenOddArrangeByIndex(new int[] { 3, 6, 12, 1, 5, 8 });

    System.out.println("\n=== 27. Fibonacci ===");
    fibonacci(10);

    System.out.println("\n=== 28. All Factors ===");
    allFactors(24);

    System.out.println("\n=== 29. Factor Multiplication ===");
    factorMultiplication(6);

    System.out.println("\n=== 30. First Asc Last Desc ===");
    firstAscLastDesc(new int[] { 5, 3, 1, 8, 2, 7, 4, 6 });

    System.out.println("\n=== 31. Happy Number ===");
    happyNumberDemo();

    System.out.println("\n=== 32. HashMap Frequency ===");
    hashmapDemo();

    System.out.println("\n=== 33. Increasing Order Recursion ===");
    increasing(1, 5);
    System.out.println();

    System.out.println("\n=== 34. Index of Char in String ===");
    indexString("Hello World", 'o');

    System.out.println("\n=== 35. Kadane's Max Subarray ===");
    kadaneDemo();

    System.out.println("\n=== 36. Longest Palindromic Substring ===");
    longestPalindromeDemo();

    System.out.println("\n=== 37. Left Array Rotate ===");
    rotateDemo();

    System.out.println("\n=== 38. Two Array Operations ===");
    twoArrayOps();

    System.out.println("\n=== 39. Matrix Sum ===");
    matrixSum();

    System.out.println("\n=== 40. Longest Word in String ===");
    maxWord("The quick brown fox jumps over the lazy dog");

    System.out.println("\n=== 41. Min Absolute Difference Pair ===");
    minAbsDiff(new int[] { 4, 1, 7, 3, 8 });

    System.out.println("\n=== 42. Minimize Height Difference ===");
    minimizeHeightDemo();

    System.out.println("\n=== 43. Missing Number ===");
    missingNumberDemo();

    System.out.println("\n=== 44. Number of Days in Month ===");
    daysInMonth(2, 2024);

    System.out.println("\n=== 45. Odd/Even Check ===");
    oddEven(7);
    oddEven(12);

    System.out.println("\n=== 46. Print Odd Numbers ===");
    printOddNumbers(15);

    System.out.println("\n=== 47. Valid Parentheses ===");
    parenthesesDemo();

    System.out.println("\n=== 48. Password Strength ===");
    passwordDemo();

    System.out.println("\n=== 49. Pair Sum ===");
    pairSum(new int[] { 1, 4, 8, 6, 3, 9, 2 }, 10);

    System.out.println("\n=== 50. Prime Numbers ===");
    primeDemo();

    System.out.println("\n=== 51. Remove Duplicates ===");
    removeDupDemo();

    System.out.println("\n=== 52. Remove Whitespace ===");
    removeWhitespace("Hello   World   Java");

    System.out.println("\n=== 53. Move Zeros to End ===");
    moveZerosToEnd(new int[] { 0, 1, 0, 3, 12 });

    System.out.println("\n=== 54. Reverse Array ===");
    reverseArray(new int[] { 1, 2, 3, 4, 5 });

    System.out.println("\n=== 55. First Non-Repeating Char ===");
    nonRepeatCharDemo();

    System.out.println("\n=== 56. Non-Repeating Number (XOR) ===");
    nonRepeatNumDemo();

    System.out.println("\n=== 57. Non-Repeating Digits ===");
    nonRepeatingDigits(122333444);
  }
} // end main class JavaLeetcodeAllPrograms