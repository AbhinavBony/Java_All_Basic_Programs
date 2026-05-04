package org.example;
public class AllDemoPrograms {
    public static void main(String[] args) {
        /*
        String str = "Welcome To Java Developer Course Using Intellij Idea";
        // counting number of alphabets inside the sentence.
        System.out.println(str);
        System.out.println("Total Number Of Alphabets in sentence are: "+str.length());// number of alphabets including spaces.
        char c[] = str.toCharArray();
        int noOfAlphabets = 0;
        int noOfSpaces= 0;
        for (int i=0; i < c.length; i++){
            if (c[i]!=' '){
                noOfAlphabets++;
            }else {
                noOfSpaces++;
            }
        }
        System.out.println("No. Of Alphabets in Sentence are: "+ noOfAlphabets);
        System.out.println("No. Of Spaces in Sentence are: "+ noOfSpaces);
        String [] words = str.split(" ");
        System.out.println("Number Of Words are: "+words.length);
        System.out.print("Words With Even Length Are: ");
        for (String Word: words){
            if (Word.length()%2==0){
                System.out.print(Word+" ");
            }
        }

        // To Find the common elements inside the two different arrays.

        int [] a = {6,1,3,2,5,9};
        int [] b = {5,3,2,7,1,8};
        System.out.println("1st Array is: "+ Arrays.toString(a));
        System.out.println("2nd Array is: "+ Arrays.toString(b));
        System.out.println("The Common Elements Present in Two Different Arrays are: ");
        for (int i=0; i < a.length; i++){
            for (int j=0; j< b.length; j++){
                if (a[i]==b[j]){
                    System.out.print(a[i]+" ");
                }
            }
        }

        // to find the frequency of elements inside the array.
        int [] a = {6,5,1,5,1,8,9,8,1};
        System.out.println("Array is: "+ Arrays.toString(a));
        System.out.println("Elements\tFrequency");
        for (int i=0; i < a.length;i++){
            int count=1;
            int element = a[i];
            for (int j=i+1; j < a.length; j++){
                if (element==a[j]){
                    count++;
                    a[j]=-1;
                }
            }
            if (a[i]!=-1){
                System.out.println(element+"\t\t\t"+count);
            }
        }

        int[] a = {2, 3, 5, 3, 2, 7, 8, 8, 2};
        System.out.println("Array is: " + Arrays.toString(a));
        System.out.print("Duplicate Numbers are: ");

        boolean[] printed = new boolean[a.length]; // Keeps track of which elements have been printed as duplicates

        for (int i = 0; i < a.length; i++) {
            if (printed[i]) {
                continue; // Skip this element if it has already been printed as a duplicate
            }
            boolean isDuplicate = false;
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    isDuplicate = true;
                    printed[j] = true; // Mark this element as printed
                }
            }
            if (isDuplicate) {
                System.out.print(a[i] + " ");
                printed[i] = true; // Mark this element as printed
            }
        }

        // Reversing the array of characters.
        char [] c = {'a','b', 'c', 'd', 'e', 'f', 'g', 'h'};
        System.out.println("Array in Forward direction"+Arrays.toString(c));
//        for (int i= c.length-1; i > 0; i--){
//            System.out.print(c[i]+" ");
//        }
        // using two pointer technique to reverse the characters.

        int leftIndex = 0;
        int rightIndex = c.length-1;
        char temp;
        while (leftIndex < rightIndex){
            temp = c[leftIndex];
            c[leftIndex]= c[rightIndex];
            c[rightIndex]= temp;
            leftIndex++;
            rightIndex--;
        }
        System.out.println("Array in reverse direction: "+Arrays.toString(c));

        int [] num = {1,2,3,4,5,6,7,8,9};
        System.out.println("Original Array: "+ Arrays.toString(num));
        int startIndex = 0;
        int endIndex = num.length-1;
        int numTemp;
        while ( startIndex < endIndex){
            numTemp= num[startIndex];
            num[startIndex]= num[endIndex];
            num[endIndex]= numTemp;
            startIndex++;
            endIndex--;
        }
        System.out.println("Reverse Numbers are: "+ Arrays.toString(num));


        //Arranging all the 0's and 1's in a specific order.
        int [] arr = {1,0,2,0,1,1,0};
        System.out.println("Original Array: "+ Arrays.toString(arr));
        int index, temp;
        int nonZeroIndex=0;
        for (index=0; index < arr.length; index++){
            if (arr[index]!=0){
                temp = arr[index];
                arr[index]= arr[nonZeroIndex];
                arr[nonZeroIndex]= temp;
                nonZeroIndex++;
            }
        }
        System.out.println(Arrays.toString(arr));



        // Printing the duplicate elements of the String.
        String s = "hello from java world";
        System.out.println("Original String: "+ s);
        String str = s.replaceAll(" ", "");
        System.out.println("String After Space removal: "+str);
        char [] stringArr = str.toCharArray();
        System.out.print("Duplicate Alphabets are: ");
        boolean [] printed = new boolean[stringArr.length];
        for (int i=0; i < stringArr.length; i++){
            if (printed[i]){
                continue;
            }
            boolean isDuplicate = false;
            for (int j=i+1; j < stringArr.length; j++){
                if (stringArr[i]==stringArr[j]){
                    isDuplicate=true;
                    printed[j]= true;
                }
            }
            if (isDuplicate){
                System.out.print(stringArr[i]+",");
                printed[i]=true;
            }
        }

        //  frequency of each character.
        String s = "hello from java world";
        System.out.println("Original String: "+ s);
        String str = s.replaceAll(" ", "");
        System.out.println("String After Space removal: "+str);
        char [] stringArr = str.toCharArray();
        System.out.println("Alphabets\t\tFrequency");
        for (int i=0; i < stringArr.length; i++){
            char alphabet = stringArr[i];
            int count = 1;
            for (int j=i+1; j < stringArr.length; j++){
                if (alphabet==stringArr[j]){
                    count++;
                    stringArr[j]='#';
                }
            }
            if (stringArr[i]!='#'){
                System.out.println(alphabet+"\t\t\t\t\t"+ count);
            }
        }

         */
    }
}
