public class Cipher {
    public static String encrypt(String text, int key) {

        String result = "";

        for(char ch : text.toCharArray()) {

            if(Character.isLetter(ch)) {

                char base = Character.isUpperCase(ch) ? 'A' : 'a';

                ch = (char)((ch - base + key) % 26 + base);
            }

            result += ch;
        }

        return result;
    }

    public static String decrypt(String text, int key) {

        String result = "";

        for(char ch : text.toCharArray()) {

            if(Character.isLetter(ch)) {

                char base = Character.isUpperCase(ch) ? 'A' : 'a';

                ch = (char)((ch - base - key + 26) % 26 + base);
            }

            result += ch;
        }

        return result;
    }
}
