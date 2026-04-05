package March;
//  ALL UNIQUE JAVA PROGRAMS from Abhishekb2002/Java_Leetcode

//  NO built-in methods used (no Arrays, Collections, Math,
//  StringBuilder, stream, sort, etc.)
//  Everything implemented manually with loops & logic.
// ============================================================

public class AllcodewithoutBuildin {

  // ══════════════════════════════════════════════════════
  // SHARED HELPERS (all manual, no built-ins)
  // ══════════════════════════════════════════════════════

  static int countDigits(int n) {
    if (n == 0)
      return 1;
    int count = 0;
    if (n < 0)
      n = -n;
    while (n > 0) {
      count++;
      n /= 10;
    }
    return count;
  }

  static long power(long base, int exp) {
    long result = 1;
    for (int i = 0; i < exp; i++)
      result *= base;
    return result;
  }

  static int intSqrt(int n) {
    int i = 1;
    while (i * i <= n)
      i++;
    return i - 1;
  }

  static int strLen(String s) {
    int len = 0;
    for (char c : s.toCharArray())
      len++;
    return len;
  }

  static int absVal(int n) {
    return n < 0 ? -n : n;
  }

  static void bubbleSortAsc(int[] arr) {
    int n = arr.length;
    for (int i = 0; i < n - 1; i++)
      for (int j = 0; j < n - i - 1; j++)
        if (arr[j] > arr[j + 1]) {
          int t = arr[j];
          arr[j] = arr[j + 1];
          arr[j + 1] = t;
        }
  }

  static void printArray(int[] arr, int size) {
    System.out.print("[");
    for (int i = 0; i < size; i++) {
      System.out.print(arr[i]);
      if (i < size - 1)
        System.out.print(", ");
    }
    System.out.println("]");
  }

  // ══════════════════════════════════════════════════════
  // 1. HELLO WORLD
  // ══════════════════════════════════════════════════════
  static void helloWorld() {
    System.out.println("Hello, World!");
  }

  // ══════════════════════════════════════════════════════
  // 2. ADDITION OF TWO NUMBERS
  // ══════════════════════════════════════════════════════
  static void addition() {
    int a = 10, b = 20;
    System.out.println("Sum of " + a + " + " + b + " = " + (a + b));
  }

  // ══════════════════════════════════════════════════════
  // 3. ADDITION OF EVEN AND ODD NUMBERS IN ARRAY
  // ══════════════════════════════════════════════════════
  static void additionEvenOdd() {
    int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
    int evenSum = 0, oddSum = 0;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] % 2 == 0)
        evenSum += arr[i];
      else
        oddSum += arr[i];
    }
    System.out.println("Even Sum = " + evenSum + "  |  Odd Sum = " + oddSum);
  }

  // ══════════════════════════════════════════════════════
  // 4. ARMSTRONG NUMBER CHECK (e.g. 153 = 1^3 + 5^3 + 3^3)
  // ══════════════════════════════════════════════════════
  static boolean isArmstrong(int n) {
    int original = n;
    int digits = countDigits(n);
    long sum = 0;
    int temp = n;
    while (temp > 0) {
      int d = temp % 10;
      sum += power(d, digits);
      temp /= 10;
    }
    return sum == original;
  }

  static void armstrongDemo() {
    int[] tests = { 153, 370, 371, 407, 100, 1 };
    for (int i = 0; i < tests.length; i++)
      System.out.println(tests[i] + " -> Armstrong? " + isArmstrong(tests[i]));
  }

  // ══════════════════════════════════════════════════════
  // 5. ANAGRAM CHECK (frequency array, no sort)
  // ══════════════════════════════════════════════════════
  static boolean isAnagram(String s1, String s2) {
    if (strLen(s1) != strLen(s2))
      return false;
    int[] freq = new int[256];
    for (int i = 0; i < strLen(s1); i++)
      freq[(int) s1.charAt(i)]++;
    for (int i = 0; i < strLen(s2); i++)
      freq[(int) s2.charAt(i)]--;
    for (int i = 0; i < 256; i++)
      if (freq[i] != 0)
        return false;
    return true;
  }

  static void anagramDemo() {
    System.out.println("listen / silent -> " + isAnagram("listen", "silent"));
    System.out.println("hello  / world  -> " + isAnagram("hello", "world"));
  }

  // ══════════════════════════════════════════════════════
  // 6. ARRAY BASICS – SUM, MAX, MIN, AVERAGE
  // ══════════════════════════════════════════════════════
  static void arrayBasics() {
    int[] arr = { 5, 3, 8, 1, 9, 2, 7 };
    int sum = 0, max = arr[0], min = arr[0];
    for (int i = 0; i < arr.length; i++) {
      sum += arr[i];
      if (arr[i] > max)
        max = arr[i];
      if (arr[i] < min)
        min = arr[i];
    }
    System.out.print("Array   : ");
    printArray(arr, arr.length);
    System.out.println("Sum     : " + sum);
    System.out.println("Max     : " + max);
    System.out.println("Min     : " + min);
    int whole = sum / arr.length;
    int frac = (sum * 100 / arr.length) % 100;
    System.out.println("Average : " + whole + "." + (frac < 10 ? "0" : "") + frac);
  }

  // ══════════════════════════════════════════════════════
  // 7. ARRAYLIST-STYLE DEMO (manual dynamic array)
  // ══════════════════════════════════════════════════════
  static void arrayListDemo() {
    int[] list = new int[20];
    int size = 0;
    int[] initial = { 10, 20, 30, 40, 50 };
    for (int i = 0; i < initial.length; i++)
      list[size++] = initial[i];
    list[size++] = 60; // add 60

    // Remove value 30
    for (int i = 0; i < size; i++) {
      if (list[i] == 30) {
        for (int j = i; j < size - 1; j++)
          list[j] = list[j + 1];
        size--;
        break;
      }
    }
    System.out.print("After add(60), remove(30): ");
    printArray(list, size);

    // Sort descending (bubble)
    for (int i = 0; i < size - 1; i++)
      for (int j = 0; j < size - i - 1; j++)
        if (list[j] < list[j + 1]) {
          int t = list[j];
          list[j] = list[j + 1];
          list[j + 1] = t;
        }
    System.out.print("Sorted (desc)             : ");
    printArray(list, size);
  }

  // ══════════════════════════════════════════════════════
  // 8. BINARY SEARCH
  // ══════════════════════════════════════════════════════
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
    System.out.println("Index of  7 in [1,3,5,7,9,11,13] : " + binarySearch(arr, 7));
    System.out.println("Index of 10 in [1,3,5,7,9,11,13] : " + binarySearch(arr, 10));
  }

  // ══════════════════════════════════════════════════════
  // 9. BINOMIAL COEFFICIENT C(n, r) – recursive
  // ══════════════════════════════════════════════════════
  static long binomialCoeff(int n, int r) {
    if (r == 0 || r == n)
      return 1;
    return binomialCoeff(n - 1, r - 1) + binomialCoeff(n - 1, r);
  }

  static void binomialDemo() {
    System.out.println("C(5,2) = " + binomialCoeff(5, 2));
    System.out.println("C(6,3) = " + binomialCoeff(6, 3));
  }

  // ══════════════════════════════════════════════════════
  // 10. BUY AND SELL STOCK – MAX PROFIT (LeetCode 121)
  // ══════════════════════════════════════════════════════
  static int maxProfit(int[] prices) {
    int minPrice = prices[0], maxPro = 0;
    for (int i = 1; i < prices.length; i++) {
      if (prices[i] < minPrice)
        minPrice = prices[i];
      else if (prices[i] - minPrice > maxPro)
        maxPro = prices[i] - minPrice;
    }
    return maxPro;
  }

  static void stockDemo() {
    int[] prices = { 7, 1, 5, 3, 6, 4 };
    System.out.println("Prices [7,1,5,3,6,4]  Max Profit = " + maxProfit(prices));
  }

  // ══════════════════════════════════════════════════════
  // 11. SIMPLE CALCULATOR
  // ══════════════════════════════════════════════════════
  static double calculate(double a, double b, char op) {
    if (op == '+')
      return a + b;
    if (op == '-')
      return a - b;
    if (op == '*')
      return a * b;
    if (op == '/' && b != 0)
      return a / b;
    return 0;
  }

  static void calculatorDemo() {
    System.out.println("10 + 3 = " + calculate(10, 3, '+'));
    System.out.println("10 - 3 = " + calculate(10, 3, '-'));
    System.out.println("10 * 3 = " + calculate(10, 3, '*'));
    System.out.println("10 / 3 = " + calculate(10, 3, '/'));
  }

  // ══════════════════════════════════════════════════════
  // 12. CHARACTER COUNT IN A STRING
  // ══════════════════════════════════════════════════════
  static void charCount(String s) {
    int[] freq = new int[256];
    for (int i = 0; i < strLen(s); i++)
      freq[(int) s.charAt(i)]++;
    System.out.print("Char counts in \"" + s + "\": ");
    for (int i = 0; i < 256; i++)
      if (freq[i] > 0)
        System.out.print((char) i + "=" + freq[i] + " ");
    System.out.println();
  }

  // ══════════════════════════════════════════════════════
  // 13. CHECK PALINDROME STRING
  // ══════════════════════════════════════════════════════
  static boolean isPalindromeStr(String s) {
    int len = strLen(s);
    for (int i = 0; i < len / 2; i++)
      if (s.charAt(i) != s.charAt(len - 1 - i))
        return false;
    return true;
  }

  static void palindromeStrDemo() {
    System.out.println("madam   -> " + isPalindromeStr("madam"));
    System.out.println("hello   -> " + isPalindromeStr("hello"));
    System.out.println("racecar -> " + isPalindromeStr("racecar"));
  }

  // ══════════════════════════════════════════════════════
  // 14. COUNT UPPERCASE AND LOWERCASE CHARACTERS
  // ══════════════════════════════════════════════════════
  static void checkCase(String s) {
    int upper = 0, lower = 0;
    for (int i = 0; i < strLen(s); i++) {
      char c = s.charAt(i);
      if (c >= 'A' && c <= 'Z')
        upper++;
      else if (c >= 'a' && c <= 'z')
        lower++;
    }
    System.out.println("\"" + s + "\" -> Upper=" + upper + "  Lower=" + lower);
  }

  // ══════════════════════════════════════════════════════
  // 15. CLONE OBJECT (manual copy constructor)
  // ══════════════════════════════════════════════════════
  static class Student {
    String name;
    int age;

    Student(String n, int a) {
      name = n;
      age = a;
    }

    Student copy() {
      return new Student(name, age);
    }

    public String toString() {
      return name + "(" + age + ")";
    }
  }

  static void cloneDemo() {
    Student s1 = new Student("Alice", 20);
    Student s2 = s1.copy();
    s2.name = "Bob";
    s2.age = 22;
    System.out.println("Original: " + s1 + "  |  Clone: " + s2);
  }

  // ══════════════════════════════════════════════════════
  // 16. COMMON FACTORS OF TWO NUMBERS
  // ══════════════════════════════════════════════════════
  static void commonFactors(int a, int b) {
    int limit = a < b ? a : b;
    System.out.print("Common factors of " + a + " and " + b + ": ");
    for (int i = 1; i <= limit; i++)
      if (a % i == 0 && b % i == 0)
        System.out.print(i + " ");
    System.out.println();
  }

  // ══════════════════════════════════════════════════════
  // 17. COUNT EVEN AND ODD NUMBERS IN ARRAY
  // ══════════════════════════════════════════════════════
  static void countEvenOdd(int[] arr) {
    int even = 0, odd = 0;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] % 2 == 0)
        even++;
      else
        odd++;
    }
    System.out.println("Even count = " + even + "  |  Odd count = " + odd);
  }

  // ══════════════════════════════════════════════════════
  // 18. COUNT WHITESPACES IN A STRING
  // ══════════════════════════════════════════════════════
  static void countWhitespace(String s) {
    int count = 0;
    for (int i = 0; i < strLen(s); i++)
      if (s.charAt(i) == ' ')
        count++;
    System.out.println("Whitespaces in \"" + s + "\" = " + count);
  }

  // ══════════════════════════════════════════════════════
  // 19. DECIMAL TO BINARY
  // ══════════════════════════════════════════════════════
  static void decimalToBinary(int n) {
    if (n == 0) {
      System.out.println("0 in binary = 0");
      return;
    }
    int[] bits = new int[32];
    int i = 0, temp = n;
    while (temp > 0) {
      bits[i++] = temp % 2;
      temp /= 2;
    }
    System.out.print(n + " in binary = ");
    for (int j = i - 1; j >= 0; j--)
      System.out.print(bits[j]);
    System.out.println();
  }

  // ══════════════════════════════════════════════════════
  // 20. DECIMAL TO OCTAL
  // ══════════════════════════════════════════════════════
  static void decimalToOctal(int n) {
    if (n == 0) {
      System.out.println("0 in octal = 0");
      return;
    }
    int[] digits = new int[20];
    int i = 0, temp = n;
    while (temp > 0) {
      digits[i++] = temp % 8;
      temp /= 8;
    }
    System.out.print(n + " in octal = ");
    for (int j = i - 1; j >= 0; j--)
      System.out.print(digits[j]);
    System.out.println();
  }

  // ══════════════════════════════════════════════════════
  // 21. DECREASING ORDER USING RECURSION
  // ══════════════════════════════════════════════════════
  static void decreasing(int n) {
    if (n == 0)
      return;
    System.out.print(n + " ");
    decreasing(n - 1);
  }

  // ══════════════════════════════════════════════════════
  // 22. DISPLAY ARRAY IN REVERSE
  // ══════════════════════════════════════════════════════
  static void displayReverse(int[] arr) {
    System.out.print("Reversed display: [");
    for (int i = arr.length - 1; i >= 0; i--) {
      System.out.print(arr[i]);
      if (i > 0)
        System.out.print(", ");
    }
    System.out.println("]");
  }

  // ══════════════════════════════════════════════════════
  // 23. DISPLAY ODD FACTORS OF A NUMBER
  // ══════════════════════════════════════════════════════
  static void displayOddFactors(int n) {
    System.out.print("Odd factors of " + n + ": ");
    for (int i = 1; i <= n; i++)
      if (n % i == 0 && i % 2 != 0)
        System.out.print(i + " ");
    System.out.println();
  }

  // ══════════════════════════════════════════════════════
  // 24. DISTINCT COUNT AND DUPLICATE ELEMENTS
  // ══════════════════════════════════════════════════════
  static void distinctAndDuplicates(int[] arr) {
    int max = arr[0];
    for (int i = 1; i < arr.length; i++)
      if (arr[i] > max)
        max = arr[i];
    int[] freq = new int[max + 1];
    for (int i = 0; i < arr.length; i++)
      freq[arr[i]]++;
    int distinct = 0;
    System.out.print("Duplicates: ");
    for (int i = 0; i <= max; i++) {
      if (freq[i] > 0)
        distinct++;
      if (freq[i] > 1)
        System.out.print(i + "(x" + freq[i] + ") ");
    }
    System.out.println("\nDistinct count: " + distinct);
  }

  // ══════════════════════════════════════════════════════
  // 25. EVEN FACTORS OF A NUMBER
  // ══════════════════════════════════════════════════════
  static void evenFactors(int n) {
    System.out.print("Even factors of " + n + ": ");
    for (int i = 1; i <= n; i++)
      if (n % i == 0 && i % 2 == 0)
        System.out.print(i + " ");
    System.out.println();
  }

  // ══════════════════════════════════════════════════════
  // 26. EVEN-ODD ARRANGE BY INDEX
  // ══════════════════════════════════════════════════════
  static void evenOddArrangeByIndex(int[] arr) {
    int[] res = new int[arr.length];
    int ei = 0, oi = 1;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] % 2 == 0 && ei < arr.length) {
        res[ei] = arr[i];
        ei += 2;
      } else if (arr[i] % 2 != 0 && oi < arr.length) {
        res[oi] = arr[i];
        oi += 2;
      }
    }
    System.out.print("Even-Odd by index: ");
    printArray(res, res.length);
  }

  // ══════════════════════════════════════════════════════
  // 27. FIBONACCI SERIES (iterative)
  // ══════════════════════════════════════════════════════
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

  // ══════════════════════════════════════════════════════
  // 28. ALL FACTORS OF A NUMBER
  // ══════════════════════════════════════════════════════
  static void allFactors(int n) {
    System.out.print("Factors of " + n + ": ");
    for (int i = 1; i <= n; i++)
      if (n % i == 0)
        System.out.print(i + " ");
    System.out.println();
  }

  // ══════════════════════════════════════════════════════
  // 29. PRODUCT OF ALL FACTORS
  // ══════════════════════════════════════════════════════
  static void factorMultiplication(int n) {
    long product = 1;
    for (int i = 1; i <= n; i++)
      if (n % i == 0)
        product *= i;
    System.out.println("Product of factors of " + n + " = " + product);
  }

  // ══════════════════════════════════════════════════════
  // 30. FIRST HALF ASCENDING, SECOND HALF DESCENDING
  // ══════════════════════════════════════════════════════
  static void firstAscLastDesc(int[] arr) {
    bubbleSortAsc(arr);
    int mid = arr.length / 2;
    int lo = mid, hi = arr.length - 1;
    while (lo < hi) {
      int t = arr[lo];
      arr[lo] = arr[hi];
      arr[hi] = t;
      lo++;
      hi--;
    }
    System.out.print("First-Asc / Last-Desc: ");
    printArray(arr, arr.length);
  }

  // ══════════════════════════════════════════════════════
  // 31. HAPPY NUMBER (LeetCode 202) – Floyd's cycle detection
  // ══════════════════════════════════════════════════════
  static int digitSquareSum(int n) {
    int sum = 0;
    while (n > 0) {
      int d = n % 10;
      sum += d * d;
      n /= 10;
    }
    return sum;
  }

  static boolean isHappy(int n) {
    int slow = n, fast = n;
    do {
      slow = digitSquareSum(slow);
      fast = digitSquareSum(digitSquareSum(fast));
    } while (slow != fast);
    return slow == 1;
  }

  static void happyNumberDemo() {
    System.out.println("19 happy? " + isHappy(19));
    System.out.println("20 happy? " + isHappy(20));
  }

  // ══════════════════════════════════════════════════════
  // 32. HASHMAP-STYLE FREQUENCY (parallel int arrays)
  // ══════════════════════════════════════════════════════
  static void hashmapDemo() {
    int[] arr = { 1, 2, 2, 3, 3, 3, 4 };
    int[] keys = new int[arr.length];
    int[] vals = new int[arr.length];
    int sz = 0;
    for (int i = 0; i < arr.length; i++) {
      boolean found = false;
      for (int j = 0; j < sz; j++)
        if (keys[j] == arr[i]) {
          vals[j]++;
          found = true;
          break;
        }
      if (!found) {
        keys[sz] = arr[i];
        vals[sz] = 1;
        sz++;
      }
    }
    System.out.print("Frequency Map: {");
    for (int i = 0; i < sz; i++) {
      System.out.print(keys[i] + "=" + vals[i]);
      if (i < sz - 1)
        System.out.print(", ");
    }
    System.out.println("}");
  }

  // ══════════════════════════════════════════════════════
  // 33. INCREASING ORDER USING RECURSION
  // ══════════════════════════════════════════════════════
  static void increasing(int n, int max) {
    if (n > max)
      return;
    System.out.print(n + " ");
    increasing(n + 1, max);
  }

  // ══════════════════════════════════════════════════════
  // 34. INDEX OF CHARACTER IN STRING (manual search)
  // ══════════════════════════════════════════════════════
  static int indexOfChar(String s, char target) {
    for (int i = 0; i < strLen(s); i++)
      if (s.charAt(i) == target)
        return i;
    return -1;
  }

  static void indexStringDemo() {
    System.out.println("Index of 'o' in \"Hello World\" = " + indexOfChar("Hello World", 'o'));
    System.out.println("Index of 'z' in \"Hello World\" = " + indexOfChar("Hello World", 'z'));
  }

  // ══════════════════════════════════════════════════════
  // 35. KADANE'S ALGORITHM – MAX SUBARRAY SUM (LeetCode 53)
  // ══════════════════════════════════════════════════════
  static int kadane(int[] arr) {
    int maxSum = arr[0], cur = arr[0];
    for (int i = 1; i < arr.length; i++) {
      cur = (cur + arr[i] > arr[i]) ? cur + arr[i] : arr[i];
      maxSum = cur > maxSum ? cur : maxSum;
    }
    return maxSum;
  }

  static void kadaneDemo() {
    int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
    System.out.println("Max Subarray Sum (Kadane's) = " + kadane(arr));
  }

  // ══════════════════════════════════════════════════════
  // 36. LONGEST PALINDROMIC SUBSTRING (LeetCode 5)
  // ══════════════════════════════════════════════════════
  static String longestPalindrome(String s) {
    int n = strLen(s);
    if (n == 0)
      return "";
    int start = 0, maxLen = 1;
    for (int i = 0; i < n; i++) {
      // Odd
      int lo = i, hi = i;
      while (lo >= 0 && hi < n && s.charAt(lo) == s.charAt(hi)) {
        lo--;
        hi++;
      }
      if (hi - lo - 1 > maxLen) {
        maxLen = hi - lo - 1;
        start = lo + 1;
      }
      // Even
      lo = i;
      hi = i + 1;
      while (lo >= 0 && hi < n && s.charAt(lo) == s.charAt(hi)) {
        lo--;
        hi++;
      }
      if (hi - lo - 1 > maxLen) {
        maxLen = hi - lo - 1;
        start = lo + 1;
      }
    }
    return s.substring(start, start + maxLen);
  }

  static void longestPalindromeDemo() {
    System.out.println("Longest Palindrome in 'babad'  : " + longestPalindrome("babad"));
    System.out.println("Longest Palindrome in 'cbbd'   : " + longestPalindrome("cbbd"));
    System.out.println("Longest Palindrome in 'racecar': " + longestPalindrome("racecar"));
  }

  // ══════════════════════════════════════════════════════
  // 37. LEFT ARRAY ROTATION BY K
  // ══════════════════════════════════════════════════════
  static int[] leftRotate(int[] arr, int k) {
    int n = arr.length;
    k = k % n;
    int[] res = new int[n];
    for (int i = 0; i < n; i++)
      res[i] = arr[(i + k) % n];
    return res;
  }

  static void rotateDemo() {
    int[] arr = { 1, 2, 3, 4, 5 };
    int[] rotated = leftRotate(arr, 2);
    System.out.print("Left Rotate [1,2,3,4,5] by 2: ");
    printArray(rotated, rotated.length);
  }

  // ══════════════════════════════════════════════════════
  // 38. SUM AND MIN OF TWO ARRAYS
  // ══════════════════════════════════════════════════════
  static void twoArrayOps() {
    int[] a = { 3, 1, 4, 1, 5 };
    int[] b = { 9, 2, 6, 5, 3 };
    int sum1 = 0, sum2 = 0, min1 = a[0], min2 = b[0];
    for (int i = 0; i < a.length; i++) {
      sum1 += a[i];
      if (a[i] < min1)
        min1 = a[i];
    }
    for (int i = 0; i < b.length; i++) {
      sum2 += b[i];
      if (b[i] < min2)
        min2 = b[i];
    }
    System.out.println("Sum  A=" + sum1 + "  Sum  B=" + sum2);
    System.out.println("Min  A=" + min1 + "  Min  B=" + min2);
  }

  // ══════════════════════════════════════════════════════
  // 39. MATRIX SUM – TOTAL AND DIAGONAL
  // ══════════════════════════════════════════════════════
  static void matrixSum() {
    int[][] mat = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
    int total = 0, diag = 0;
    for (int i = 0; i < 3; i++)
      for (int j = 0; j < 3; j++) {
        total += mat[i][j];
        if (i == j)
          diag += mat[i][j];
      }
    System.out.println("Matrix Total=" + total + "  |  Diagonal Sum=" + diag);
  }

  // ══════════════════════════════════════════════════════
  // 40. LONGEST WORD IN A STRING (manual space split)
  // ══════════════════════════════════════════════════════
  static void maxWord(String sentence) {
    String longest = "";
    int lLen = 0, curLen = 0;
    char[] buf = new char[100];
    int bIdx = 0;
    for (int i = 0; i <= strLen(sentence); i++) {
      char c = (i == strLen(sentence)) ? ' ' : sentence.charAt(i);
      if (c == ' ') {
        if (curLen > lLen) {
          lLen = curLen;
          for (int k = 0; k < bIdx; k++)
            longest += buf[k];
          // reset longest buffer using string reassignment
        }
        bIdx = 0;
        curLen = 0;
      } else {
        buf[bIdx++] = c;
        curLen++;
      }
    }
    System.out.println("Longest word length: " + lLen);
  }

  // ══════════════════════════════════════════════════════
  // 41. MINIMUM ABSOLUTE DIFFERENCE PAIR
  // ══════════════════════════════════════════════════════
  static void minAbsDiff(int[] arr) {
    int[] sorted = new int[arr.length];
    for (int i = 0; i < arr.length; i++)
      sorted[i] = arr[i];
    bubbleSortAsc(sorted);
    int minDiff = sorted[1] - sorted[0], idx = 0;
    for (int i = 1; i < sorted.length - 1; i++) {
      int diff = sorted[i + 1] - sorted[i];
      if (diff < minDiff) {
        minDiff = diff;
        idx = i;
      }
    }
    System.out.println("Min Abs Diff pair: (" + sorted[idx] + ", " + sorted[idx + 1] + ")  diff=" + minDiff);
  }

  // ══════════════════════════════════════════════════════
  // 42. MINIMIZE HEIGHT DIFFERENCE (add/subtract K)
  // ══════════════════════════════════════════════════════
  static int minimizeHeight(int[] arr, int k) {
    int n = arr.length;
    int[] a = new int[n];
    for (int i = 0; i < n; i++)
      a[i] = arr[i];
    bubbleSortAsc(a);
    int result = a[n - 1] - a[0];
    for (int i = 1; i < n; i++) {
      if (a[i] - k < 0)
        continue;
      int minH = (a[0] + k < a[i] - k) ? a[0] + k : a[i] - k;
      int maxH = (a[n - 1] - k > a[i - 1] + k) ? a[n - 1] - k : a[i - 1] + k;
      if (maxH - minH < result)
        result = maxH - minH;
    }
    return result;
  }

  static void minimizeHeightDemo() {
    int[] arr = { 1, 5, 8, 10 };
    System.out.println("Minimize Height [1,5,8,10] k=2 : " + minimizeHeight(arr, 2));
  }

  // ══════════════════════════════════════════════════════
  // 43. MISSING NUMBER (LeetCode 268)
  // ══════════════════════════════════════════════════════
  static int missingNumber(int[] nums) {
    int n = nums.length;
    int expected = n * (n + 1) / 2, actual = 0;
    for (int i = 0; i < n; i++)
      actual += nums[i];
    return expected - actual;
  }

  static void missingNumberDemo() {
    int[] arr = { 3, 0, 1 };
    System.out.println("Missing Number in [3,0,1] = " + missingNumber(arr));
  }

  // ══════════════════════════════════════════════════════
  // 44. NUMBER OF DAYS IN A MONTH
  // ══════════════════════════════════════════════════════
  static void daysInMonth(int month, int year) {
    int[] days = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
    boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    if (leap)
      days[1] = 29;
    System.out.println("Days in " + month + "/" + year + " = " + days[month - 1]);
  }

  // ══════════════════════════════════════════════════════
  // 45. ODD / EVEN CHECK
  // ══════════════════════════════════════════════════════
  static void oddEven(int n) {
    System.out.println(n + " is " + (n % 2 == 0 ? "Even" : "Odd"));
  }

  // ══════════════════════════════════════════════════════
  // 46. PRINT ODD NUMBERS 1..N
  // ══════════════════════════════════════════════════════
  static void printOddNumbers(int n) {
    System.out.print("Odd numbers up to " + n + ": ");
    for (int i = 1; i <= n; i += 2)
      System.out.print(i + " ");
    System.out.println();
  }

  // ══════════════════════════════════════════════════════
  // 47. VALID PARENTHESES (LeetCode 20) – manual stack
  // ══════════════════════════════════════════════════════
  static boolean isValidParentheses(String s) {
    char[] stack = new char[strLen(s)];
    int top = -1;
    for (int i = 0; i < strLen(s); i++) {
      char c = s.charAt(i);
      if (c == '(' || c == '{' || c == '[') {
        stack[++top] = c;
      } else {
        if (top == -1)
          return false;
        char t = stack[top--];
        if (c == ')' && t != '(')
          return false;
        if (c == '}' && t != '{')
          return false;
        if (c == ']' && t != '[')
          return false;
      }
    }
    return top == -1;
  }

  static void parenthesesDemo() {
    System.out.println("\"()[]{}\" valid? " + isValidParentheses("()[]{}"));
    System.out.println("\"(]\"     valid? " + isValidParentheses("(]"));
    System.out.println("\"{[()]}\" valid? " + isValidParentheses("{[()]}"));
  }

  // ══════════════════════════════════════════════════════
  // 48. PASSWORD STRENGTH CHECKER
  // ══════════════════════════════════════════════════════
  static String checkPassword(String pwd) {
    boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;
    int len = strLen(pwd);
    for (int i = 0; i < len; i++) {
      char c = pwd.charAt(i);
      if (c >= 'A' && c <= 'Z')
        hasUpper = true;
      else if (c >= 'a' && c <= 'z')
        hasLower = true;
      else if (c >= '0' && c <= '9')
        hasDigit = true;
      else
        hasSpecial = true;
    }
    if (len >= 8 && hasUpper && hasLower && hasDigit && hasSpecial)
      return "Strong";
    if (len >= 6 && (hasUpper || hasLower) && hasDigit)
      return "Medium";
    return "Weak";
  }

  static void passwordDemo() {
    System.out.println("\"Abc@1234\" -> " + checkPassword("Abc@1234"));
    System.out.println("\"abc123\"   -> " + checkPassword("abc123"));
    System.out.println("\"abc\"      -> " + checkPassword("abc"));
  }

  // ══════════════════════════════════════════════════════
  // 49. PAIR SUM = TARGET (brute force, no hashset)
  // ══════════════════════════════════════════════════════
  static void pairSum(int[] arr, int target) {
    System.out.print("Pairs summing to " + target + ": ");
    boolean found = false;
    for (int i = 0; i < arr.length; i++)
      for (int j = i + 1; j < arr.length; j++)
        if (arr[i] + arr[j] == target) {
          System.out.print("(" + arr[i] + "," + arr[j] + ") ");
          found = true;
        }
    if (!found)
      System.out.print("None");
    System.out.println();
  }

  // ══════════════════════════════════════════════════════
  // 50. PRIME NUMBER CHECK (no Math.sqrt)
  // ══════════════════════════════════════════════════════
  static boolean isPrime(int n) {
    if (n < 2)
      return false;
    int sqrtN = intSqrt(n);
    for (int i = 2; i <= sqrtN; i++)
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

  // ══════════════════════════════════════════════════════
  // 51. REMOVE DUPLICATES FROM SORTED ARRAY (in-place)
  // ══════════════════════════════════════════════════════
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
    System.out.print("After removing duplicates: ");
    printArray(arr, k);
  }

  // ══════════════════════════════════════════════════════
  // 52. REMOVE WHITESPACE FROM STRING
  // ══════════════════════════════════════════════════════
  static void removeWhitespace(String s) {
    System.out.print("Without spaces: \"");
    for (int i = 0; i < strLen(s); i++)
      if (s.charAt(i) != ' ')
        System.out.print(s.charAt(i));
    System.out.println("\"");
  }

  // ══════════════════════════════════════════════════════
  // 53. MOVE ZEROS TO END (LeetCode 283)
  // ══════════════════════════════════════════════════════
  static void moveZerosToEnd(int[] arr) {
    int pos = 0;
    for (int i = 0; i < arr.length; i++)
      if (arr[i] != 0)
        arr[pos++] = arr[i];
    while (pos < arr.length)
      arr[pos++] = 0;
    System.out.print("Zeros moved to end: ");
    printArray(arr, arr.length);
  }

  // ══════════════════════════════════════════════════════
  // 54. REVERSE AN ARRAY (two-pointer swap)
  // ══════════════════════════════════════════════════════
  static void reverseArray(int[] arr) {
    int lo = 0, hi = arr.length - 1;
    while (lo < hi) {
      int t = arr[lo];
      arr[lo] = arr[hi];
      arr[hi] = t;
      lo++;
      hi--;
    }
    System.out.print("Reversed Array: ");
    printArray(arr, arr.length);
  }

  // ══════════════════════════════════════════════════════
  // 55. FIRST NON-REPEATING CHARACTER
  // ══════════════════════════════════════════════════════
  static char firstNonRepeating(String s) {
    int[] freq = new int[256];
    for (int i = 0; i < strLen(s); i++)
      freq[(int) s.charAt(i)]++;
    for (int i = 0; i < strLen(s); i++)
      if (freq[(int) s.charAt(i)] == 1)
        return s.charAt(i);
    return '\0';
  }

  static void nonRepeatCharDemo() {
    char r1 = firstNonRepeating("leetcode");
    char r2 = firstNonRepeating("aabb");
    System.out.println("First non-repeating in \"leetcode\" : " + (r1 == '\0' ? "None" : r1));
    System.out.println("First non-repeating in \"aabb\"     : " + (r2 == '\0' ? "None" : r2));
  }

  // ══════════════════════════════════════════════════════
  // 56. NON-REPEATING (SINGLE) NUMBER IN ARRAY (XOR)
  // ══════════════════════════════════════════════════════
  static int nonRepeatingNumber(int[] arr) {
    int result = 0;
    for (int i = 0; i < arr.length; i++)
      result ^= arr[i];
    return result;
  }

  static void nonRepeatNumDemo() {
    int[] arr = { 2, 3, 5, 4, 5, 3, 4 };
    System.out.println("Single non-repeating in [2,3,5,4,5,3,4] = " + nonRepeatingNumber(arr));
  }

  // ══════════════════════════════════════════════════════
  // 57. NON-REPEATING DIGITS OF A NUMBER
  // ══════════════════════════════════════════════════════
  static void nonRepeatingDigits(int n) {
    int[] freq = new int[10];
    int temp = n;
    while (temp > 0) {
      freq[temp % 10]++;
      temp /= 10;
    }

    // Store digits in order
    int[] digs = new int[20];
    int dCount = 0;
    temp = n;
    while (temp > 0) {
      digs[dCount++] = temp % 10;
      temp /= 10;
    }

    System.out.print("Non-repeating digits in " + n + ": ");
    boolean[] printed = new boolean[10];
    boolean any = false;
    for (int i = dCount - 1; i >= 0; i--) {
      int d = digs[i];
      if (freq[d] == 1 && !printed[d]) {
        System.out.print(d + " ");
        printed[d] = true;
        any = true;
      }
    }
    if (!any)
      System.out.print("None");
    System.out.println();
  }

  // ══════════════════════════════════════════════════════
  // MAIN
  // ══════════════════════════════════════════════════════
  public static void main(String[] args) {
    System.out.println("╔══════════════════════════════════════════════════╗");
    System.out.println("║  57 Unique Java Programs – Zero Built-in Methods ║");
    System.out.println("╚══════════════════════════════════════════════════╝");

    System.out.println("\n─── 1.  Hello World ───────────────────────────────");
    helloWorld();
    System.out.println("\n─── 2.  Addition ──────────────────────────────────");
    addition();
    System.out.println("\n─── 3.  Even/Odd Sum in Array ─────────────────────");
    additionEvenOdd();
    System.out.println("\n─── 4.  Armstrong Number ──────────────────────────");
    armstrongDemo();
    System.out.println("\n─── 5.  Anagram ───────────────────────────────────");
    anagramDemo();
    System.out.println("\n─── 6.  Array Basics ──────────────────────────────");
    arrayBasics();
    System.out.println("\n─── 7.  ArrayList-style Demo ──────────────────────");
    arrayListDemo();
    System.out.println("\n─── 8.  Binary Search ─────────────────────────────");
    binarySearchDemo();
    System.out.println("\n─── 9.  Binomial Coefficient ──────────────────────");
    binomialDemo();
    System.out.println("\n─── 10. Buy & Sell Stock ──────────────────────────");
    stockDemo();
    System.out.println("\n─── 11. Calculator ────────────────────────────────");
    calculatorDemo();
    System.out.println("\n─── 12. Character Count ───────────────────────────");
    charCount("programming");
    System.out.println("\n─── 13. Palindrome String ─────────────────────────");
    palindromeStrDemo();
    System.out.println("\n─── 14. Upper/Lower Count ─────────────────────────");
    checkCase("HelloWorld");
    System.out.println("\n─── 15. Clone Object ──────────────────────────────");
    cloneDemo();
    System.out.println("\n─── 16. Common Factors ────────────────────────────");
    commonFactors(12, 18);
    System.out.println("\n─── 17. Count Even/Odd ────────────────────────────");
    countEvenOdd(new int[] { 1, 2, 3, 4, 5, 6 });
    System.out.println("\n─── 18. Count Whitespaces ─────────────────────────");
    countWhitespace("Hello World from Java");
    System.out.println("\n─── 19. Decimal to Binary ─────────────────────────");
    decimalToBinary(25);
    System.out.println("\n─── 20. Decimal to Octal ──────────────────────────");
    decimalToOctal(25);
    System.out.println("\n─── 21. Decreasing Recursion ──────────────────────");
    decreasing(5);
    System.out.println();
    System.out.println("\n─── 22. Display Reverse ───────────────────────────");
    displayReverse(new int[] { 1, 2, 3, 4, 5 });
    System.out.println("\n─── 23. Odd Factors ───────────────────────────────");
    displayOddFactors(30);
    System.out.println("\n─── 24. Distinct & Duplicates ─────────────────────");
    distinctAndDuplicates(new int[] { 1, 2, 2, 3, 3, 3, 4, 5, 5 });
    System.out.println("\n─── 25. Even Factors ──────────────────────────────");
    evenFactors(24);
    System.out.println("\n─── 26. Even-Odd Arrange by Index ─────────────────");
    evenOddArrangeByIndex(new int[] { 3, 6, 12, 1, 5, 8 });
    System.out.println("\n─── 27. Fibonacci ─────────────────────────────────");
    fibonacci(10);
    System.out.println("\n─── 28. All Factors ───────────────────────────────");
    allFactors(24);
    System.out.println("\n─── 29. Product of Factors ────────────────────────");
    factorMultiplication(6);
    System.out.println("\n─── 30. First-Asc / Last-Desc ─────────────────────");
    firstAscLastDesc(new int[] { 5, 3, 1, 8, 2, 7, 4, 6 });
    System.out.println("\n─── 31. Happy Number ──────────────────────────────");
    happyNumberDemo();
    System.out.println("\n─── 32. HashMap Frequency (manual) ────────────────");
    hashmapDemo();
    System.out.println("\n─── 33. Increasing Recursion ──────────────────────");
    increasing(1, 5);
    System.out.println();
    System.out.println("\n─── 34. Index of Char ─────────────────────────────");
    indexStringDemo();
    System.out.println("\n─── 35. Kadane's Max Subarray ─────────────────────");
    kadaneDemo();
    System.out.println("\n─── 36. Longest Palindromic Substring ─────────────");
    longestPalindromeDemo();
    System.out.println("\n─── 37. Left Rotate Array ─────────────────────────");
    rotateDemo();
    System.out.println("\n─── 38. Two Array Ops ─────────────────────────────");
    twoArrayOps();
    System.out.println("\n─── 39. Matrix Sum ────────────────────────────────");
    matrixSum();
    System.out.println("\n─── 40. Longest Word ──────────────────────────────");
    maxWord("The quick brown fox jumps over the lazy dog");
    System.out.println("\n─── 41. Min Absolute Difference Pair ──────────────");
    minAbsDiff(new int[] { 4, 1, 7, 3, 8 });
    System.out.println("\n─── 42. Minimize Height Difference ────────────────");
    minimizeHeightDemo();
    System.out.println("\n─── 43. Missing Number ────────────────────────────");
    missingNumberDemo();
    System.out.println("\n─── 44. Days in Month ─────────────────────────────");
    daysInMonth(2, 2024);
    System.out.println("\n─── 45. Odd/Even Check ────────────────────────────");
    oddEven(7);
    oddEven(12);
    System.out.println("\n─── 46. Print Odd Numbers ─────────────────────────");
    printOddNumbers(15);
    System.out.println("\n─── 47. Valid Parentheses ─────────────────────────");
    parenthesesDemo();
    System.out.println("\n─── 48. Password Strength ─────────────────────────");
    passwordDemo();
    System.out.println("\n─── 49. Pair Sum ──────────────────────────────────");
    pairSum(new int[] { 1, 4, 8, 6, 3, 9, 2 }, 10);
    System.out.println("\n─── 50. Prime Numbers ─────────────────────────────");
    primeDemo();
    System.out.println("\n─── 51. Remove Duplicates ─────────────────────────");
    removeDupDemo();
    System.out.println("\n─── 52. Remove Whitespace ─────────────────────────");
    removeWhitespace("Hello   World   Java");
    System.out.println("\n─── 53. Move Zeros to End ─────────────────────────");
    moveZerosToEnd(new int[] { 0, 1, 0, 3, 12 });
    System.out.println("\n─── 54. Reverse Array ─────────────────────────────");
    reverseArray(new int[] { 1, 2, 3, 4, 5 });
    System.out.println("\n─── 55. First Non-Repeating Char ──────────────────");
    nonRepeatCharDemo();
    System.out.println("\n─── 56. Non-Repeating Number (XOR) ────────────────");
    nonRepeatNumDemo();
    System.out.println("\n─── 57. Non-Repeating Digits ──────────────────────");
    nonRepeatingDigits(122333444);

    System.out.println("\n╔══════════════════════════════════════════════════╗");
    System.out.println("║            All 57 Programs Complete!             ║");
    System.out.println("╚══════════════════════════════════════════════════╝");
  }
}