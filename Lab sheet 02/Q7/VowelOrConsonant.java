public class VowelOrConsonant {
    private char ch;

    // Constructor takes a character
    public VowelOrConsonant(char ch) {
        this.ch = ch;
    }

    public void check() {
        char c = Character.toLowerCase(ch);
        if (!Character.isLetter(c)) {
            System.out.println(ch + " is not a letter");
            return;
        }

        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
            System.out.println(ch + " is a vowel");
        } else {
            System.out.println(ch + " is a consonant");
        }
    }

    public static void main(String[] args) {
        VowelOrConsonant v1 = new VowelOrConsonant('A');
        VowelOrConsonant v2 = new VowelOrConsonant('b');
        VowelOrConsonant v3 = new VowelOrConsonant('1');

        v1.check();
        v2.check();
        v3.check();
    }
}
