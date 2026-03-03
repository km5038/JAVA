import java.util.LinkedHashMap;
import java.util.Map;

public class UC7 {

    private static Map<Character, String[]> buildPatternMap() {
        Map<Character, String[]> map = new LinkedHashMap<>();

        map.put('O', new String[]{
            " *** ",
            "*   *",
            "*   *",
            "*   *",
            " *** "
        });

        map.put('P', new String[]{
            "**** ",
            "*   *",
            "**** ",
            "*    ",
            "*    "
        });

        map.put('S', new String[]{
            " ****",
            "*    ",
            " *** ",
            "    *",
            "**** "
        });

        return map;
    }

    public static void renderBanner(String word) {
        Map<Character, String[]> patternMap = buildPatternMap();
        word = word.toUpperCase();   // handle lowercase input

        for (int row = 0; row < 5; row++) {
            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    line.append(pattern[row]).append("  ");
                } else {
                    line.append("?????  "); // fallback for unsupported chars
                }
            }
            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        renderBanner("OOPS");
    }
}