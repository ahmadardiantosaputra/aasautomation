package id.co.juaracoding.testng;

import id.co.juaracoding.util.TextUtil;
import java.lang.reflect.Method;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextUtilTest {

    private static final String PALINDROME_WORD = "racecar";
    private static final String PALINDROME_PHRASE = "A man, a plan, a canal: Panama";
    private static final String NON_PALINDROME_WORD = "juaracoding";
    private static final String SAMPLE_VOWEL_TEXT = "Juara Coding Automation";
    private static final int EXPECTED_VOWEL_COUNT = 11;
    private static final String EMPTY_TEXT = "";

    private String activeSuiteLabel;
    private int executedTestCount;

    @BeforeClass
    public void setupClass() {
        activeSuiteLabel = "TextUtil TestNG Suite";
        executedTestCount = 0;
        System.out.println("Memulai suite: " + activeSuiteLabel);
    }

    @BeforeMethod
    public void setupMethod(Method method) {
        System.out.println("Menjalankan test: " + method.getName());
    }

    @AfterMethod
    public void teardownMethod(Method method) {
        executedTestCount++;
        System.out.println("Selesai test #" + executedTestCount + ": " + method.getName());
    }

    @Test
    public void is_palindrome_returns_true_for_racecar() {
        Assert.assertTrue(
                TextUtil.isPalindrome(PALINDROME_WORD),
                "Kata '" + PALINDROME_WORD + "' seharusnya terdeteksi sebagai palindrome");
    }

    @Test
    public void is_palindrome_returns_true_for_phrase_with_punctuation() {
        Assert.assertTrue(
                TextUtil.isPalindrome(PALINDROME_PHRASE),
                "Frasa '" + PALINDROME_PHRASE
                        + "' seharusnya tetap terdeteksi sebagai palindrome setelah mengabaikan spasi dan tanda baca");
    }

    @Test
    public void is_palindrome_returns_false_for_non_palindrome() {
        Assert.assertFalse(
                TextUtil.isPalindrome(NON_PALINDROME_WORD),
                "Kata '" + NON_PALINDROME_WORD + "' seharusnya tidak terdeteksi sebagai palindrome");
    }

    @Test
    public void is_palindrome_returns_false_for_null_input() {
        Assert.assertFalse(
                TextUtil.isPalindrome(null),
                "Input null seharusnya mengembalikan false pada isPalindrome");
    }

    @Test
    public void count_vowels_returns_correct_count_for_normal_text() {
        int actualCount = TextUtil.countVowels(SAMPLE_VOWEL_TEXT);
        Assert.assertEquals(
                actualCount,
                EXPECTED_VOWEL_COUNT,
                "Jumlah huruf vokal pada '" + SAMPLE_VOWEL_TEXT + "' seharusnya " + EXPECTED_VOWEL_COUNT);
    }

    @Test
    public void count_vowels_returns_zero_for_null_and_empty_text() {
        Assert.assertEquals(
                TextUtil.countVowels(null),
                0,
                "Input null seharusnya menghasilkan 0 huruf vokal");
        Assert.assertEquals(
                TextUtil.countVowels(EMPTY_TEXT),
                0,
                "String kosong seharusnya menghasilkan 0 huruf vokal");
    }
}
