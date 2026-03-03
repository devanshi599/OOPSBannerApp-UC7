import java.util.HashMap;
import java.util.Map;

public class BannerApp {

    static Map<Character, String[]> patternMap = new HashMap<>();

    public static void loadPatterns() {

        patternMap.put('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        patternMap.put('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        });

        patternMap.put('S', new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        });
    }

    public static void render(String word) {

        int height = 5;

        for (int i = 0; i < height; i++) {

            for (int j = 0; j < word.length(); j++) {

                char ch = word.charAt(j);

                if (patternMap.containsKey(ch)) {
                    System.out.print(patternMap.get(ch)[i] + "  ");
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        loadPatterns();

        String word = "OOPS";

        render(word);
    }
}
