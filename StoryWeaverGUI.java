import javax.swing.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

public class StoryWeaverGUI extends JFrame {

    JLabel titleLabel;
    JLabel characterLabel;
    JLabel challengeLabel;
    JLabel magicLabel;

    JComboBox<String> titleBox;
    JComboBox<String> characterBox;
    JComboBox<String> challengeBox;
    JComboBox<String> magicBox;

    JButton generateButton;

    JTextArea storyArea;

    Map<String, Vector<String>> storyCharacters = new HashMap<>();

    public StoryWeaverGUI() {

        setTitle("Story Weaver");
        setSize(600, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Story Title
        titleLabel = new JLabel("Story Title:");
        titleLabel.setBounds(30, 30, 120, 25);
        add(titleLabel);

        titleBox = new JComboBox<>();
        titleBox.setBounds(170, 30, 300, 25);
        add(titleBox);

        // Character
        characterLabel = new JLabel("Character:");
        characterLabel.setBounds(30, 80, 120, 25);
        add(characterLabel);

        characterBox = new JComboBox<>();
        characterBox.setBounds(170, 80, 300, 25);
        add(characterBox);

        // Challenge
        challengeLabel = new JLabel("Challenge:");
        challengeLabel.setBounds(30, 130, 120, 25);
        add(challengeLabel);

        challengeBox = new JComboBox<>();
        challengeBox.setBounds(170, 130, 300, 25);
        add(challengeBox);

        // Magic Element
        magicLabel = new JLabel("Magic Element:");
        magicLabel.setBounds(30, 180, 120, 25);
        add(magicLabel);

        magicBox = new JComboBox<>();
        magicBox.setBounds(170, 180, 300, 25);
        add(magicBox);

        // Generate Button
        generateButton = new JButton("Generate Story");
        generateButton.setBounds(190, 240, 180, 35);
        add(generateButton);

        // Story Area
        storyArea = new JTextArea();
        storyArea.setEditable(false);
        storyArea.setLineWrap(true);
        storyArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(storyArea);
        scrollPane.setBounds(30, 300, 520, 220);
        add(scrollPane);

        loadData();

        titleBox.addActionListener(e -> updateCharacters());

        generateButton.addActionListener(e -> generateStory());
        setVisible(true);
    }

    private void loadData() {

        titleBox.addItem("The Wind and the Sun");
        titleBox.addItem("The Fox and the Crane");
        titleBox.addItem("Birbal the Wise");
        titleBox.addItem("The Story of Lord Ganesha");
        titleBox.addItem("Time is Valuable");

        challengeBox.addItem("Solve a difficult problem");
        challengeBox.addItem("Help someone in need");
        challengeBox.addItem("Learn an important lesson");
        challengeBox.addItem("Complete a special mission");
        challengeBox.addItem("Make the right decision");

        magicBox.addItem("Magic Feather");
        magicBox.addItem("Golden Lamp");
        magicBox.addItem("Wisdom Scroll");
        magicBox.addItem("Time Crystal");
        magicBox.addItem("Enchanted Ring");

        loadCharacters();
        updateCharacters();
    }

    private void loadCharacters() {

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

    private void updateCharacters() {

        characterBox.removeAllItems();

        String story = (String) titleBox.getSelectedItem();

        if (story == null) {
            return;
        }

        Vector<String> characters = storyCharacters.get(story);

        for (String character : characters) {
            characterBox.addItem(character);
        }
    }

    private void generateStory() {

        UserChoice choice = new UserChoice();

        choice.setStoryTitle((String) titleBox.getSelectedItem());
        choice.setStoryFocus((String) characterBox.getSelectedItem());
        choice.setChallenge((String) challengeBox.getSelectedItem());
        choice.setMagicElement((String) magicBox.getSelectedItem());

        StoryBuilder builder = new StoryBuilder();

        String output = "";

        output += "            STORY SUMMARY\n";

        output += "Story Title   : " + choice.getStoryTitle() + "\n";
        output += "Character     : " + choice.getStoryFocus() + "\n";
        output += "Challenge     : " + choice.getChallenge() + "\n";
        output += "Magic Element : " + choice.getMagicElement() + "\n\n";

        output += "          GENERATED STORY\n";

        output += builder.generateStory(choice);

        storyArea.setText(output);
    }
}