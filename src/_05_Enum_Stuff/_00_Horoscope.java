package _05_Enum_Stuff;

import javax.swing.JOptionPane;

public class _00_Horoscope {

    static void main() {

        // 1. Create an enum in a separate file called Zodiac that contains a category for
        //    all 12 zodiac signs.

        // 2. Write a method that takes in a Zodiac enum object and uses a JOptionPane to display
        //    a different horoscope based on the Zodiac's state.

        // 3. Make a main method to test your method
        displayHoroscope(getZodiac());
    }

    //get a zodiac
    static Zodiac getZodiac() {

        int enumVal = JOptionPane.showOptionDialog(null, "Choose your Zodiac", "Horoscopes", 0, -1, null,
                Zodiac.values(), 0);

        for (Zodiac z : Zodiac.values()) {
            if (z.getVal() == enumVal) {
                return z;
            }
        }
        return Zodiac.ARIES;
    }

    //show it
    static void displayHoroscope(Zodiac zodiac) {
        String fortune;
        switch (zodiac) {
            case ARIES: {
                fortune = "A trust you've put in someone feels tender—lean into gentle honesty today.";
                break;
            }
            case TAURUS: {
                fortune = "A close relationship may feel slightly off-kilter; a little tenderness goes a long way toward setting it right.";
                break;
            }
            case GEMINI: {
                fortune = "Check in on your daily routine—it should support you, not wear you down.";
                break;
            }
            case CANCER: {
                fortune = "Focus on what draws people to you rather than chasing validation today.";
                break;
            }
            case LEO: {
                fortune = "Someone close wants your warmth and presence more than advice right now.";
                break;
            }
            case VIRGO: {
                fortune = "Pay extra attention to how you phrase things—choosing your words carefully helps you connect.";
                break;
            }
            case LIBRA: {
                fortune = "Give yourself permission to enjoy a small, simple treat with zero guilt.";
                break;
            }
            case SCORPIO: {
                fortune = "You don't have to force every outcome today; let things unfold without micromanaging.";
                break;
            }
            case SAGITTARIUS: {
                fortune = "Carve out a quiet half-hour on your own to hear what you actually think.";
                break;
            }
            case CAPRICORN: {
                fortune = "If someone is looking for a fight or drama, skip the bait and walk away.";
                break;
            }
            case AQUARIUS: {
                fortune = "A project or idea you've kept under wraps is closer to ready than you think.";
                break;
            }
            case PISCES: {
                fortune = "A lingering message or mentor is still calling for your attention—circle back when you can.";
                break;
            }
            default: {
                fortune = "In the future I see you clicking on a real value";
                break;
            }
        }
        JOptionPane.showMessageDialog(null, fortune);
    }
}
