package org.notepad;
// Entity class representing a text document with file name, content, and font size.
// It also tracks the creation timestamp which is read-only.
public class TextDocument 
{
    // Private attributes
    private String fileName;
    private String content;
    private int fontSize;

    // Read-only, time when created
    private final long createdTimestamp;
    
    /**
     * Constructs a TextDocument with the specified file name, content, and font size.
     * @param fileName the document's file name.
     * @param content the text content of the document.
     * @param fontSize the font size (must be at least 8).
     **/
    
    public TextDocument(String fileName, String content, int fontSize) 
    {
        this.fileName = fileName;
        this.content = content;
        try 
        {
            setFontSize(fontSize);
        } 
        // Catches invalid font size
        catch (InvalidFontSizeException e) 
        {
            // If an invalid font size is provided in the constructor, default to 12.
            System.err.println(e.getMessage() + " Defaulting to 12.");
            this.fontSize = 12;
        }

        this.createdTimestamp = System.currentTimeMillis();
    }
    
    // Accessor for fileName
    public String getFileName() 
    {
        return fileName;
    }
    
    // Mutator for fileName
    public void setFileName(String fileName) 
    {
        this.fileName = fileName;
    }
    
    // Accessor for content
    public String getContent() 
    {
        return content;
    }
    
    // Mutator for content
    public void setContent(String content) 
    {
        this.content = content;
    }
    
    // Accessor for fontSize
    public int getFontSize() 
    {
        return fontSize;
    }
    
    /**
     * Mutator for fontSize.
     * Business Rule: The font size must be at least 8.
     * @param fontSize the new font size.
     * @throws InvalidFontSizeException if fontSize is less than 8.
     **/
    public void setFontSize(int fontSize) throws InvalidFontSizeException 
    {
        if (fontSize < 8) 
        {
            throw new InvalidFontSizeException("Font size must be at least 8.");
        }
        this.fontSize = fontSize;
    }
    
    // Accessor for the creation timestamp.
    // No mutator is provided because the timestamp is read-only and shouldn't change.
    public long getCreatedTimestamp() 
    {
        return createdTimestamp;
    }
    
    /**
     * Overrides toString to provide a string representation of the TextDocument.
     * @return a summary of the document's properties.
     **/
    
    @Override
    public String toString() 
    {
        return "TextDocument[fileName=" + fileName + 
               ", contentLength=" + (content != null ? content.length() : 0) + 
               ", fontSize=" + fontSize + 
               ", createdTimestamp=" + createdTimestamp + "]";
    }
}
