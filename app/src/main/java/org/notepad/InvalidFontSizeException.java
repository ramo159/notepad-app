package org.notepad;
//  Custom exception class thrown when an invalid font size is set.
public class InvalidFontSizeException extends Exception 
{
    public InvalidFontSizeException(String message) {
        super(message);
    }
}
