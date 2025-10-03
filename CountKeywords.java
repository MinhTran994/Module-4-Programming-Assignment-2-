import java.util.*;
import java.io.*;

public class CountKeywords {
    public static void main(String[] args) throws Exception {
     
        
        String filename = args[0];
        File file = new File(filename);
        
        if (file.exists()) {
            System.out.println("The number of keywords in " + filename 
                + " is " + countKeywords(file));
        }
        else {
            System.out.println("File " + filename + " does not exist");
        }
    }
    
    public static int countKeywords(File file) throws Exception {
        String[] keywordString = {"abstract", "assert", "boolean",
            "break", "byte", "case", "catch", "char", "class", "const",
            "continue", "default", "do", "double", "else", "enum",
            "extends", "for", "final", "finally", "float", "goto",
            "if", "implements", "import", "instanceof", "int",
            "interface", "long", "native", "new", "package", "private",
            "protected", "public", "return", "short", "static",
            "strictfp", "super", "switch", "synchronized", "this",
            "throw", "throws", "transient", "try", "void", "volatile",
            "while", "true", "false", "null"};
        // convert array to set
        Set<String> keywordSet = new HashSet<>(Arrays.asList(keywordString));
        int count = 0;
        //scan line
        Scanner input = new Scanner(file);
        boolean inBlockComment = false;
        //read line
        while (input.hasNextLine()) {
            String line = input.nextLine();
            
            // Remove line comments
            int lineCommentIndex = line.indexOf("//");
            if (lineCommentIndex != -1) {
                line = line.substring(0, lineCommentIndex);
            }
            
            // for block comments
            int i = 0;
          
            
            while (i < line.length()) {
                // if starting a block comment
                if (!inBlockComment && i < line.length() - 1 
                    && line.charAt(i) == '/' && line.charAt(i + 1) == '*') {
                    inBlockComment = true;
                    i += 2;
                    continue;
                }
                
                // if  ending a block comment
                if (inBlockComment && i < line.length() - 1 
                    && line.charAt(i) == '*' && line.charAt(i + 1) == '/') {
                    inBlockComment = false;
                    i += 2;
                    continue;
                }
        
                i++;
            }
            
        
        }
        
        input.close();
        return count;
    }
    
    
}