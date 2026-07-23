public class StoryBuilder {
    public String generateStory(UserChoice choice) {
        String story = "";
        switch (choice.getStoryTitle()) {
            case "The Wind and the Sun":
                story = choice.getStoryFocus() + " believed strength was the greatest power. "
                        + "One day, the challenge was to " + choice.getChallenge().toLowerCase() + ". "
                        + "The other characters watched with curiosity as everyone tried different ideas. "
                        + "Just when hope seemed to fade, the " + choice.getMagicElement() + " appeared with a magical glow. "
                        + "Its special power reminded everyone that patience and kindness could achieve what force never could. "
                        + choice.getStoryFocus() + " listened carefully and changed the approach completely. "
                        + "Slowly, the difficult situation began to improve. "
                        + "The people around smiled as the problem was solved peacefully. "
                        + "Everyone appreciated the value of calm thinking instead of showing power. "
                        + "The experience became an unforgettable lesson for all.\n\n"
                        + "Moral: Kindness and patience are stronger than force.";
                break;

            case "The Fox and the Crane":
                story = choice.getStoryFocus() + " wanted to " + choice.getChallenge().toLowerCase() + ". "
                        + "At first, a misunderstanding created distance between friends. "
                        + "No one wanted the friendship to end because of a simple mistake. "
                        + "Then the " + choice.getMagicElement() + " appeared and encouraged everyone to think wisely. "
                        + choice.getStoryFocus() + " realized that respect and understanding were more valuable than pride. "
                        + "The friends apologized sincerely and decided to forgive each other. "
                        + "Soon laughter returned and happiness filled the forest once again. "
                        + "Other animals admired the friendship they had rebuilt together. "
                        + "Everyone celebrated the joy of kindness and honesty. "
                        + "Their story became an example for others to follow.\n\n"
                        + "Moral: Respect and kindness strengthen every friendship.";
                break;

            case "Birbal the Wise":
                story = choice.getStoryFocus() + " was asked to " + choice.getChallenge().toLowerCase() + " in Emperor Akbar's court. "
                        + "The ministers suggested many solutions, but none seemed fair. "
                        + "The entire court waited eagerly for the answer. "
                        + "Birbal then discovered the " + choice.getMagicElement() + ", which inspired a clever idea. "
                        + choice.getStoryFocus() + " carefully listened and understood the wisdom behind the plan. "
                        + "The problem was solved peacefully without hurting anyone. "
                        + "Emperor Akbar praised Birbal's intelligence and fairness. "
                        + "The ministers also learned that patience leads to better decisions. "
                        + "The royal court celebrated another day of justice and wisdom. "
                        + "The lesson was remembered throughout the kingdom for many years.\n\n"
                        + "Moral: Wisdom and patience always lead to the right decision.";
                break;

            case "The Story of Lord Ganesha":
                story = choice.getStoryFocus() + " was given the responsibility to "
                        + choice.getChallenge().toLowerCase() + ". "
                        + "The task appeared difficult, but faith gave everyone confidence. "
                        + "Suddenly, the " + choice.getMagicElement() + " appeared as a divine blessing. "
                        + choice.getStoryFocus() + " remained calm and trusted wisdom instead of fear. "
                        + "With the support of family and devotion, every obstacle disappeared. "
                        + "The atmosphere became peaceful and joyful once again. "
                        + "Everyone realized the importance of unity and respect. "
                        + "The blessings inspired people to always choose the right path. "
                        + "The story was shared for generations as a symbol of wisdom and devotion. "
                        + "Its message continues to inspire people even today.\n\n"
                        + "Moral: Faith, wisdom, and unity can overcome every obstacle.";
                break;

            case "Time is Valuable":
                story = choice.getStoryFocus() + " often wasted time without realizing its importance. "
                        + "One day, the challenge was to " + choice.getChallenge().toLowerCase() + ". "
                        + "The opportunity seemed impossible at first because time had already passed. "
                        + "Then the " + choice.getMagicElement() + " appeared and reminded everyone that every moment matters. "
                        + choice.getStoryFocus() + " decided to use every minute wisely. "
                        + "Slowly, hard work replaced laziness and confidence grew stronger. "
                        + "The task was completed successfully before the deadline. "
                        + "Teachers and family appreciated the positive change. "
                        + "Everyone learned that success comes from discipline and proper planning. "
                        + "From that day onward, time was respected like a precious treasure.\n\n"
                        + "Moral: Time once lost can never be regained.";
                break;
        }
        return story;
    }
}