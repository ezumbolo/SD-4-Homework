public class App {
    public static void main(String[] args) {
//Don't let the size of this scare you! no matter how big an array is, it all works the same!
        int[] myArray = {10,3,295,38,20,3,4,267,2445,10,5566,87,93,17,10,2,87,267,3176,3,82};
//you cannot use the array util. Do this one by hand
        for (int i = 0; i < myArray.length; i++){ 
                boolean checked = false;  //This boolean checked is here to keep track of if a duplicate happens (it becomes true)
            for(int y = 0; y < i; y++){     //Looks through all previous positions in the array to see if the number has already appeared so nothing is counted twice
                if(myArray[i] == myArray[y]){ //If the two positions in the array end up being equal then that means there is a duplicate
                    checked = true;
                    break;
                }
            }
                if (checked == true){ //Becomes true if the program already found this same number earlier in the array
                    continue;  //Tells the code to skip the rest of the code in this loop and move on to the next number
                }
                int checker = 1; //This count the amount of times a duplicate happens (starts at one as a duplicate will mean there are at least two)
          for (int j = i+1; j < myArray.length; j++){ //Compare current position in the array to all positions that come after it
                if (myArray[i] == myArray[j]){
                    checker++;
                   //if these two are true than that means there is a duplicate for that specific number, checker then adds one to it's total
                }
            }
            if(checker > 1){ //makes it so it doesn't show numbers with no duplicates
                System.out.println(myArray[i] + " is in the Array " + checker + " times");
            }
            
        }
    }
}
//WHAT I LEARNED: I learned what continue does. In this code if checked is true then that means it's already done this number before. Continue allows me to tell the code to skip the rest of the code in this loop and just move on to the next number
//I also learned how to properly implement a nested for loop into a code on an array. 

//PLEASE NOTE: I wanted to mention that I was struggling on this code so I had Jack help explain it to me for some parts, hence our slightly similar code.
