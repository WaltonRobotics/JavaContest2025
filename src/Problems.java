import java.util.ArrayList;
import java.util.List;

import javax.swing.plaf.basic.BasicInternalFrameUI.InternalFramePropertyChangeListener;

public class Problems {
    /*
    You are given a non-negative floating point number rounded to two decimal places celsius, that denotes the temperature in Celsius.
    You should convert Celsius into Kelvin and Fahrenheit and return it as an array ans = [kelvin, fahrenheit].
    Return the array ans. Answers within 10-5 of the actual answer will be accepted.

    Note that:
    Kelvin = Celsius + 273.15
    Fahrenheit = Celsius * 1.80 + 32.00

    Example 1:
    Input: celsius = 36.50
    Output: [309.65000,97.70000]
    Explanation: Temperature at 36.50 Celsius converted in Kelvin is 309.65 and converted in Fahrenheit is 97.70.

    Example 2:
    Input: celsius = 122.11
    Output: [395.26000,251.79800]
    Explanation: Temperature at 122.11 Celsius converted in Kelvin is 395.26 and converted in Fahrenheit is 251.798.
     */
    public static double[] convertTemperature(double celsius) {
        double[] answer = new double[2];

        // just sets the indexes of answer a 0 and 1 to the kelvin and fahrenheit temperatures respectively
        answer[0] = celsius + 273.15;
        answer[1] = celsius * 1.8 + 32;

        return answer;
    }

    /*
    You are given an integer array daysLate where daysLate[i] indicates how many days late the ith book was returned.
    The penalty is calculated as follows:
    If daysLate[i] == 1, penalty is 1.
    If 2 <= daysLate[i] <= 5, penalty is 2 * daysLate[i].
    If daysLate[i] > 5, penalty is 3 * daysLate[i].

    Return the total penalty for all books.

    Example 1:
    Input: daysLate = [5,1,7]
    Output: 32

    Explanation:
    daysLate[0] = 5: Penalty is 2 * daysLate[0] = 2 * 5 = 10.
    daysLate[1] = 1: Penalty is 1.
    daysLate[2] = 7: Penalty is 3 * daysLate[2] = 3 * 7 = 21.
    Thus, the total penalty is 10 + 1 + 21 = 32.

    Example 2:
    Input: daysLate = [1,1]
    Output: 2

    Explanation:
    daysLate[0] = 1: Penalty is 1.
    daysLate[1] = 1: Penalty is 1.
    Thus, the total penalty is 1 + 1 = 2.
     */
    public static int lateFee(int[] daysLate) {
        int answer = 0;

        // iterates through all values in daysLate and adds the corresponding penalty to answer
        for (int late : daysLate) {
            if (late == 1) {
                answer += 1;
            }
            else if (late <= 5) {
                answer += 2 * late;
            }
            else {
                answer += 3 * late;
            }
        }

        return answer;
    }

    /*
    Given an integer n, return a string array answer (1-indexed) where:

    answer[i] == "FizzBuzz" if i is divisible by 3 and 5.
    answer[i] == "Fizz" if i is divisible by 3.
    answer[i] == "Buzz" if i is divisible by 5.
    answer[i] == i (as a string) if none of the above conditions are true.

    Example 1:
    Input: n = 3
    Output: ["1","2","Fizz"]

    Example 2:
    Input: n = 5
    Output: ["1","2","Fizz","4","Buzz"]

    Example 3:
    Input: n = 15
    Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
     */
    public static List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<String>();

        for (int i = 1; i <= n; i++) {
            // sets up booleans for the 2 modulus statements so i dont have to repeat them
            boolean mod3 = i % 3 == 0;
            boolean mod5 = i % 5 == 0;

            // adds the corresponding string to result based on the values of the mod booleans
            if (mod3 && mod5) {
                result.add("FizzBuzz");
            }
            else if (mod3) {
                result.add("Fizz");
            }
            else if (mod5) {
                result.add("Buzz");
            }
            else {
                result.add("" + i);
            }
        }

        return result;
    }

    /*
    In the town of Digitville, there was a list of numbers called nums containing integers from 0 to n - 1. Each number was supposed to appear exactly once in the list, however, two mischievous numbers sneaked in an additional time, making the list longer than usual.
    As the town detective, your task is to find these two sneaky numbers. Return an array of size two containing the two numbers (in any order), so peace can return to Digitville.

    Example 1:
    Input: nums = [0,1,1,0]
    Output: [0,1]

    Explanation:
    The numbers 0 and 1 each appear twice in the array.

    Example 2:
    Input: nums = [0,3,2,1,3,2]
    Output: [2,3]

    Explanation:
    The numbers 2 and 3 each appear twice in the array.

    Example 3:
    Input: nums = [7,1,5,4,3,4,6,0,9,5,8,2]
    Output: [4,5]

    Explanation:
    The numbers 4 and 5 each appear twice in the array.
     */
    public static int[] getSneakyNumbers(int[] nums) {
        int[] answer = new int[2];

        // the index at which the number is being added
        int index = 0;
        // iterates thorugh all values in nums
        for (int i = 0; i < nums.length; i++) {
            // iterates thorugh all values in nums up until the value that i is at
            for (int j = 0; j < i; j++) {
                if (nums[j] == nums[i]) {
                    answer[index] = nums[i];
                    index++;
                }
            }
        }

        return answer;
    }

    /*
    You are given a 0-indexed string s typed by a user. Changing a key is defined as using a key different from the last used key. For example, s = "ab" has a change of a key while s = "bBBb" does not have any.
    Return the number of times the user had to change the key.

    Note: Modifiers like shift or caps lock won't be counted in changing the key that is if a user typed the letter 'a' and then the letter 'A' then it will not be considered as a changing of key.

    Example 1:
    Input: s = "aAbBcC"
    Output: 2
    Explanation:
    From s[0] = 'a' to s[1] = 'A', there is no change of key as caps lock or shift is not counted.
    From s[1] = 'A' to s[2] = 'b', there is a change of key.
    From s[2] = 'b' to s[3] = 'B', there is no change of key as caps lock or shift is not counted.
    From s[3] = 'B' to s[4] = 'c', there is a change of key.
    From s[4] = 'c' to s[5] = 'C', there is no change of key as caps lock or shift is not counted.

    Example 2:
    Input: s = "AaAaAaaA"
    Output: 0
    Explanation: There is no change of key since only the letters 'a' and 'A' are pressed which does not require change of key.
     */
    public static int countKeyChanges(String s) {
        int answer = 0;

        s = s.toLowerCase();
        for (int i = 1; i < s.length(); i++) {
            // increments answer every time the current character is a different key than the previous character
            if (s.charAt(i) != s.charAt(i - 1)) {
                answer++;
            }
        }

        return answer;
    }

    /*
    Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is missing from the array.

    Example 1:
    Input: nums = [3,0,1]
    Output: 2

    Explanation:
    n = 3 since there are 3 numbers, so all numbers are in the range [0,3]. 2 is the missing number in the range since it does not appear in nums.

    Example 2:
    Input: nums = [0,1]
    Output: 2

    Explanation:
    n = 2 since there are 2 numbers, so all numbers are in the range [0,2]. 2 is the missing number in the range since it does not appear in nums.

    Example 3:
    Input: nums = [9,6,4,2,3,5,7,0,1]
    Output: 8

    Explanation:
    n = 9 since there are 9 numbers, so all numbers are in the range [0,9]. 8 is the missing number in the range since it does not appear in nums.
     */
    public static int missingNumber(int[] nums) {
        int answer = 0;

        // iterates thorugh every number that could possibly be in nums
        for (int i = 0; i <= nums.length; i++) {
            // checks if i isnt in nums and sets answer to it if so
            boolean flag = true;
            for (int x : nums) {
                if (i == x) {
                    flag = false;
                }
            }
            if (flag) {
                answer = i;
            }
        }

        return answer;
    }

    /*
    You are given an integer array order of length n and an integer array friends.
        - order contains every integer from 1 to n exactly once, representing the IDs of the participants of a race in their finishing order.
        - friends contains the IDs of your friends in the race sorted in strictly increasing order. Each ID in friends is guaranteed to appear in the order array.
    Return an array containing your friends' IDs in their finishing order.

    Example 1:
    Input: order = [3,1,2,5,4], friends = [1,3,4]
    Output: [3,1,4]

    Explanation:
    The finishing order is [3, 1, 2, 5, 4]. Therefore, the finishing order of your friends is [3, 1, 4].

    Example 2:
    Input: order = [1,4,5,3,2], friends = [2,5]
    Output: [5,2]

    Explanation:
    The finishing order is [1, 4, 5, 3, 2]. Therefore, the finishing order of your friends is [5, 2].
     */
    public static int[] recoverOrder(int[] order, int[] friends) {
        int[] answer = new int[friends.length];

        // the index at which the friend will be added
        int index = 0;
        // iterates through every placement
        for (int place : order) {
            // iterates thorugh every friend, checks if they are at the current place, and adds them to answer if so
            for (int friend : friends) {
                if (place == friend) {
                    answer[index] = place;
                    index++;
                }
            }
        }

        return answer;
    }

    /*
    A pangram is a sentence where every letter of the English alphabet appears at least once.
    Given a string sentence containing only lowercase English letters, return true if sentence is a pangram, or false otherwise.

    Example 1:
    Input: sentence = "thequickbrownfoxjumpsoverthelazydog"
    Output: true
    Explanation: sentence contains at least one of every letter of the English alphabet.

    Example 2:
    Input: sentence = "thefoxjumpsoverthedog"
    Output: false
     */
    public static boolean checkIfPangram(String sentence) {
        boolean answer = false;

        int count = 0;
        // iterates through every letter in the alphabet, checks if each letter is present as any character in sentence, and increments count if so
        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < sentence.length(); j++) {
                if ('a' + i == sentence.charAt(j)) {
                    count++;
                    break;
                }
            }
        }
        // count being 26 means 26 letters were present, since the alphabet is 26 letters that means every letter is present
        if (count == 26) {
            answer = true;
        }

        return answer;
    }

    /*
    Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
    You may assume that each input would have exactly one solution, and you may not use the same element twice.
    You can return the answer in any order.

    Example 1:
    Input: nums = [2,7,11,15], target = 9
    Output: [0,1]
    Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].

    Example 2:
    Input: nums = [3,2,4], target = 6
    Output: [1,2]

    Example 3:
    Input: nums = [3,3], target = 6
    Output: [0,1]
     */
    public static int[] twoSum(int[] nums, int target) {
        int[] answer = new int[2];

        // iterates through every number in nums, checks if the sum of it and any other number in nums is target, and sets the 2 values in answer to the 2 numbers that add to target if so
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (nums[i] + nums[j] == target && i != j) {
                    answer[1] = i;
                    answer[0] = j;
                }
            }
        }

        return answer;
    }

    /*
    A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.
    Given a string s, return true if it is a palindrome, or false otherwise.

    Example 1:
    Input: s = "A man, a plan, a canal: Panama"
    Output: true
    Explanation: "amanaplanacanalpanama" is a palindrome.

    Example 2:

    Input: s = "race a car"
    Output: false
    Explanation: "raceacar" is not a palindrome.

    Example 3:
    Input: s = " "
    Output: true
    Explanation: s is an empty string "" after removing non-alphanumeric characters.
    Since an empty string reads the same forward and backward, it is a palindrome.
     */
    public static boolean isPalindrome(String s) {
        boolean answer = true;

        s = s.toLowerCase();

        // creates a "clean" string that is just the string lowercased with all non alphanumeric characters removed
        String clean = "";
        for (int i = 0; i < s.length(); i++) {
            if (Character.isAlphabetic(s.charAt(i)) || Character.isDigit(s.charAt(i))) {
                clean += s.charAt(i);
            }
        }

        // checks if each character in the clean string is the same as the character equal in distance from the other side of the clean string
        for (int i = 0; i < clean.length(); i++) {
            if (clean.charAt(i) != clean.charAt(clean.length() - 1 - i)) {
                answer = false;
            }
        }

        return answer;
    }

}