import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Vector;

public class StoryGenerator {
    Scanner sc = new Scanner(System.in);
    UserChoice choice = new UserChoice();
    Map<Integer, String> storyTitles = new HashMap<>();
    Map<String, Vector<String>> storyCharacters = new HashMap<>();
    Map<Integer, String> challenges = new HashMap<>();
    Map<Integer, String> magicalElements = new HashMap<>();

    public void start() {
        loadStoryTitles();
        loadStoryCharacters();
        loadChallenges();
        loadMagicElements();
        System.out.println("YOUR STORY");
        chooseStoryTitle();
    }

    // Story Titles
    private void loadStoryTitles() {
        storyTitles.put(1, "The Wind and the Sun");
        storyTitles.put(2, "The Fox and the Crane");
        storyTitles.put(3, "Birbal the Wise");
        storyTitles.put(4, "The Story of Lord Ganesha");
        storyTitles.put(5, "Time is Valuable");
    }

    // STORY CHARACTERS
    private void loadStoryCharacters() {
        Vector<String> windSun = new Vector<>();
        windSun.add("Wind");
        windSun.add("Sun");
        windSun.add("Traveller");
        windSun.add("Cloud");

        Vector<String> foxCrane = new Vector<>();
        foxCrane.add("Fox");
        foxCrane.add("Crane");
        foxCrane.add("Rabbit");
        foxCrane.add("Deer");

        Vector<String> birbal = new Vector<>();
        birbal.add("Birbal");
        birbal.add("Emperor Akbar");
        birbal.add("Minister");
        birbal.add("Guard");

        Vector<String> ganesha = new Vector<>();
        ganesha.add("Lord Ganesha");
        ganesha.add("Lord Shiva");
        ganesha.add("Goddess Parvati");
        ganesha.add("Kartikeya");

        Vector<String> time = new Vector<>();
        time.add("Aarav");
        time.add("Meera");
        time.add("Teacher");
        time.add("Grandfather");

        storyCharacters.put("The Wind and the Sun", windSun);
        storyCharacters.put("The Fox and the Crane", foxCrane);
        storyCharacters.put("Birbal the Wise", birbal);
        storyCharacters.put("The Story of Lord Ganesha", ganesha);
        storyCharacters.put("Time is Valuable", time);
    }

    // CHALLENGES
    private void loadChallenges() {
        challenges.put(1, "Solve a difficult problem");
        challenges.put(2, "Help someone in need");
        challenges.put(3, "Learn an important lesson");
        challenges.put(4, "Complete a special mission");
        challenges.put(5, "Make the right decision");
    }

    // MAGIC ELEMENTS
    private void loadMagicElements() {
        magicalElements.put(1, "Magic Feather");
        magicalElements.put(2, "Golden Lamp");
        magicalElements.put(3, "Wisdom Scroll");
        magicalElements.put(4, "Time Crystal");
        magicalElements.put(5, "Enchanted Ring");
    }

    // STORY TITLE
    private void chooseStoryTitle() {
        System.out.println("\nChoose a Story Title:\n");
        for (int i = 1; i <= storyTitles.size(); i++) {
            System.out.println(i + ". " + storyTitles.get(i));
        }
        int option;

        do {

            System.out.print("\nEnter your choice (1-5): ");
            option = sc.nextInt();

            if (option < 1 || option > 5) {
                System.out.println("Invalid choice! Please enter a number between 1 and 5.");
            }

        } while (option < 1 || option > 5);

        choice.setStoryTitle(storyTitles.get(option));
        System.out.println("\nYou selected: " + choice.getStoryTitle());
        chooseStoryFocus();
    }

    // STORY FOCUS

    private void chooseStoryFocus() {
        Vector<String> characters = storyCharacters.get(choice.getStoryTitle());
        System.out.println("\nChoose the Story Focus:\n");
        for (int i = 0; i < characters.size(); i++) {
            System.out.println((i + 1) + ". " + characters.get(i));
        }
        System.out.print("\nEnter your choice: ");
        int option = sc.nextInt();
        choice.setStoryFocus(characters.get(option - 1));
        System.out.println("\nStory Focus: " + choice.getStoryFocus());
        chooseChallenge();
    }

    // CHALLENGE
    private void chooseChallenge() {
        System.out.println("\nChoose a Challenge:\n");
        for (int i = 1; i <= challenges.size(); i++) {
            System.out.println(i + ". " + challenges.get(i));
        }
        int option;

        do {

            System.out.print("\nEnter your choice (1-5): ");
            option = sc.nextInt();

            if (option < 1 || option > 5) {
                System.out.println("Invalid choice! Please enter a number between 1 and 5.");
            }

        } while (option < 1 || option > 5);

        choice.setChallenge(challenges.get(option));
        System.out.println("\nChallenge: " + choice.getChallenge());
        chooseMagicElement();
    }

    // MAGIC ELEMENT
    private void chooseMagicElement() {
        System.out.println("\nChoose a Magical Element:\n");
        for (int i = 1; i <= magicalElements.size(); i++) {
            System.out.println(i + ". " + magicalElements.get(i));
        }
        int option;

        do {

            System.out.print("\nEnter your choice (1-5): ");
            option = sc.nextInt();

            if (option < 1 || option > 5) {
                System.out.println("Invalid choice! Please enter a number between 1 and 5.");
            }

        } while (option < 1 || option > 5);

        choice.setMagicElement(magicalElements.get(option));
        System.out.println("\nMagical Element: " + choice.getMagicElement());
        StoryBuilder builder = new StoryBuilder();
        System.out.println("STORY SUMMARY");
        System.out.println("Story Title   : " + choice.getStoryTitle());
        System.out.println("Story Focus   : " + choice.getStoryFocus());
        System.out.println("Challenge     : " + choice.getChallenge());
        System.out.println("Magic Element : " + choice.getMagicElement());

        System.out.println("YOUR STORY");
        System.out.println(builder.generateStory(choice));
    }
}