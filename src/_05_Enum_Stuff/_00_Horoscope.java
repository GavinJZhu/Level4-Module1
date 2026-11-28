package _05_Enum_Stuff;

import _04_Intro_To_Enums.IntroToEnums;

import javax.swing.JOptionPane;

public class _00_Horoscope {

    static void main() {
        // 1. Create an enum in a separate file called Zodiac that contains a category for
        //    all 12 zodiac signs.

        // 2. Write a method that takes in a Zodiac enum object and uses a JOPtionPane to display
        //    a different horoscope based on the Zodiac's state.

        // 3. Make a main method to test your method
    }

    //return a horoscope based off the zodiac
    String getHoroscope(Zodiac zodiac){

        return null;
    }

    //show it
    void displayHoroscope(Zodiac zodiac){
        String fortune = getHoroscope(zodiac);
        JOptionPane.showMessageDialog(null, fortune);
    }

	
}
