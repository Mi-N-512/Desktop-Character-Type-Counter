/*Contributor 06/08/21 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package countletterdigits;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class CountLetterDigits {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       char ch = JOptionPane.showInputDialog ("Enter a character").toUpperCase().charAt(0);
       int numLetters = 0, numDigits = 0, numOtherCh = 0;
      
         while (ch != 'x')
         {
            if (Character.isLetter (ch))
               numLetters++;
            else
           if (Character.isDigit (ch))
                  numDigits++;
              else
                 numOtherCh++;
           ch = JOptionPane.showInputDialog ("Enter a character").toLowerCase().charAt(0);
         }
      	
         System.out.println ("The number of letters entered: " + numLetters);
System.out.println ("The number of digits entered: " + numDigits);
	System.out.println ("The number of other characters entered: " + numOtherCh);
        
        
    }
    
}
