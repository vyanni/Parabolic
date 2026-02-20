import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner userInput = new Scanner(System.in);
        System.out.println("Input the initial position: ");
        String[][] rockSetup = new String[10][10];
        String columnCheck = "";
        String newColumn = "";
        int rockCounter = 0;
        int totalLoad = 0;

        for(int i = 0; i < 10; i++){
            String rockRow = userInput.nextLine();
            String[] temp = rockRow.split("");
            for(int l = 0; l < 10; l++){
                rockSetup[i][l] = temp[l];
            }
        }

        for(int j = 0; j < 10; j++){
            columnCheck = "";
            for(int q = 0; q < 10; q++){
                columnCheck += rockSetup[q][j];
            }

            String[] columnRearragement = columnCheck.split("#");
            columnCheck = "";
            for(int l = 0; l < columnRearragement.length; l++){
                rockCounter = 0;
                newColumn = "";

                for(int o = 0; o < columnRearragement[l].length(); o++){
                    if(columnRearragement[l].charAt(o) == 'O'){
                        rockCounter++;
                    }
                }
                for(int z = 0; z < columnRearragement[l].length(); z++){
                    if(z < rockCounter){
                        newColumn += 'O';
                    }else{
                        newColumn += ".";
                    }
                }
                columnCheck += newColumn;
                if(columnCheck.length() < 10){
                    columnCheck += "#";
                }

                while (columnCheck.length() < 10 && l == (columnRearragement.length-1)) {
                    columnCheck += "#";
                }
            }
            
            String[] temp = columnCheck.split("");
            for(int w = 0; w < 10; w++){
                rockSetup[w][j] = temp[w];
            }
        }

        for(int n = 0; n < 10; n++){
            rockCounter = 0;

            for(int m = 0; m < 10; m++){
                if(rockSetup[n][m].charAt(0) == 'O'){
                    rockCounter++;
                }

                if(m == 9){
                    totalLoad += (rockCounter * (10-n));
                }
            }
        }
        
        System.out.print("\n");
        for(int x = 0; x < 10; x++){
            for(int s = 0; s < 10; s++){
                System.out.print(rockSetup[x][s]);
            }
            System.out.print("\n");
        }
        System.out.print(totalLoad);
        userInput.close();
    }
}
