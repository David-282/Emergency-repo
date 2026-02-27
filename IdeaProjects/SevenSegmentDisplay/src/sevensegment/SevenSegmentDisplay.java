package sevensegment;

public class SevenSegmentDisplay {

    private boolean ledIsOn;

        public SevenSegmentDisplay(){
            this.ledIsOn = false;
        }


     public boolean getLedOnStatus(){
            return ledIsOn;
     }

     public void showLedDisplay(String userInput){
         validateLedInput(userInput);

         if (!ledIsOn) {
             System.out.println("LED is OFF");
             return;
         }


         char a = userInput.charAt(0);
         char b = userInput.charAt(1);
         char c = userInput.charAt(2);
         char d = userInput.charAt(3);
         char e = userInput.charAt(4);
         char f = userInput.charAt(5);
         char g = userInput.charAt(6);

         System.out.println(" "+ (a =='1' ? "#####" : " "));

         System.out.println((f  == '1'? "#" : " ")+"     "+(b == '1'? "#" : " "));
         System.out.println((f  == '1'? "#" : " ")+"     "+(b == '1'? "#" : " "));

         System.out.println(" "+(g == '1' ? "#####" : " "));

         System.out.println((e == '1'? "#" : " ")+"     "+(c == '1'? "#" : " "));
         System.out.println((e == '1'? "#" : " ")+"     "+(c == '1'? "#" : " "));

         System.out.println(" "+(d == '1' ? "#####" : " "));

     }

    private void validateLedInput(String userInput) {
        if (userInput == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        validateLength(userInput);
        validateZeroAndOne(userInput);
        validateOnAndOff(userInput);
    }


    private static void validateLength(String userInput) {
        if (userInput.length() != 8){
               throw new IllegalArgumentException("Input must be only 8 Binary Numbers");
           }
    }

    private void validateOnAndOff(String userInput) {
        this.ledIsOn = userInput.charAt(7) == '1';
    }

    private static void validateZeroAndOne(String userInput) {
        for(int count = 0; count < userInput.length(); count++){
            if (userInput.charAt(count) != '1' && userInput.charAt(count) != '0' ){
                throw new IllegalArgumentException("Input must be either 1 or 0");
            }
        }
    }

}

