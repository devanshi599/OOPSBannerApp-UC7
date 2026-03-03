public class OOPSBannerApp {

    // Part 2: Inner Class for storing character-to-pattern mappings
    static class CharacterPatternMap {
        private Character character;
        private String[] pattern;

        public CharacterPatternMap(Character character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public Character getCharacter() { return character; }
        public String[] getPattern() { return pattern; }
    }

    // Part 3: Utility Static Methods
    public static CharacterPatternMap[] createCharacterPatternMaps() {
        CharacterPatternMap[] maps = new CharacterPatternMap[4];

        maps[0] = new CharacterPatternMap('O', new String[]{
            "  *** ", " * * ", "* *", "* *", "* *", " * * ", "  *** "
        });
        maps[1] = new CharacterPatternMap('P', new String[]{
            "**** ", "* * ", "**** ", "* ", "* ", "* ", "* "
        });
        maps[2] = new CharacterPatternMap('S', new String[]{
            " **** ", "* ", " *** ", "    * ", " **** ", "       ", "       "
        });
        maps[3] = new CharacterPatternMap(' ', new String[]{
            "       ", "       ", "       ", "       ", "       ", "       ", "       "
        });

        return maps;
    }

    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {
        for (CharacterPatternMap map : charMaps) {
            if (Character.toUpperCase(ch) == map.getCharacter()) {
                return map.getPattern();
            }
        }
        return getCharacterPattern(' ', charMaps); // Default to space if not found
    }

    public static void printMessage(String message, CharacterPatternMap[] charMaps) {
        int height = 7; // Based on the pattern height
        for (int i = 0; i < height; i++) {
            StringBuilder line = new StringBuilder();
            for (char ch : message.toCharArray()) {
                String[] pattern = getCharacterPattern(ch, charMaps);
                line.append(pattern[i]).append("  "); // Add space between letters
            }
            System.out.println(line);
        }
    }

    // Part 4: Main Method
    public static void main(String[] args) {
        CharacterPatternMap[] charMaps = createCharacterPatternMaps();
        String message = "OOPS";
        printMessage(message, charMaps);
    }
}
