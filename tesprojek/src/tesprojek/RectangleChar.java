public class RectangleChar {
    public static void main(String[] args){
        //i want to create rectangle from char
        char[][] rectangle = new char[6][10]; // Create a 2D array of characters with 5 rows and 5 columns
        char fillChar = '*'; // Character to fill the rectangle
        char borderChar = '#'; // Character for the border of the rectangle
        int rows = rectangle.length; // Get the number of rows in the rectangle
        int cols = rectangle[0].length; // Get the number of columns in the rectangle
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(i == 0 || i == rows-1 || j == 0 || j == cols-1){
                    rectangle[i][j] = borderChar; // Set border character
                }else{
                    rectangle[i][j] = fillChar; // Set fill character
                }
            }
        }
        // Print the rectangle
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                System.out.print(rectangle[i][j] + " "); // Print each character with a space
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}
