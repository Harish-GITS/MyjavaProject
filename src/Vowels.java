
public class Vowels {

  public static void main(String[] args) {
    String line = " -- BRiiYANI --";
    int vowels = 0, consonants = 0, digits = 0, spaces = 0;
    int symbols=0;
    line = line.toLowerCase();
    for (int i = 0; i < line.length(); ++i) {
      char ch = line.charAt(i);

      
      if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' 
    	|| ch == 'A' || ch == 'I'|| ch == 'O' || ch == 'U') {
        ++vowels;
      }

     
      else if ((ch >= 'a' && ch <= 'z')|| (ch>='A' && ch<='Z')) {
        ++consonants;
      }
      
      
      else if (ch >= '0' && ch <= '9') {
        ++digits;
      }
      
      
      else if (ch == ' ') {
        ++spaces;
      }
      else {
    	  ++symbols;
      }
    }

    System.out.println("Vowels: " + vowels);
    System.out.println("Consonants: " + consonants);
    System.out.println("Digits: " + digits);
    System.out.println("White spaces: " + spaces);
    System.out.println("Symbols: " + symbols);
  }
}