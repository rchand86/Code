package com.code;
import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class  Latest {
    public static void main(String[] args) {

        //matrix();
        int[] arr = {1, 6, 2, 5, 2, 9, 7, 9};
        List<Integer> listOfInteger = Arrays.asList(1, 6, 2, 5, 2, 9, 7, 9);

        //int[] to List<Integer>
        List<Integer> a = Arrays.stream(arr).boxed().collect(Collectors.toList());
        //max
        int aa = Arrays.stream(arr).max().getAsInt(); //Arrays.stream(arr) gives IntStream/int[]/primitive stream it has its own max()
        System.out.println("----MAX: "+aa);

        int c = listOfInteger.stream().max(Comparator.comparing(Integer::intValue)).get();//b.stream() gives Stream of List. bcoz b is Integer.
        System.out.println("----MAX: "+c);

        //IntStream has sum() average() sorted() inbuild methods no comparator needed.
        int a11 = Arrays.stream(arr).sum();
        listOfInteger.stream().mapToInt(Integer::intValue).sum();
        int[] sort = Arrays.stream(arr).sorted().toArray();
        System.out.println(":::Sorted asc"+ Arrays.toString(sort));
        List<Integer> des = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("::::;desc"+des);

        int five[] = Arrays.stream(arr).filter(x-> x> 5).toArray();
        System.out.println(":::::"+Arrays.toString(five));

        int[] arr1 = {10, 60, 20, 50, 20, 90, 70, 90};
        int g = Arrays.stream(arr1).boxed().filter(x-> x > 50).findFirst().get();
        //Get the first char which is grater than 6
        List<Integer> ee = Arrays.stream(arr1).boxed().filter(x->Integer.parseInt(String.valueOf(x.toString().charAt(0))) > 6).collect(Collectors.toList());
        //OR
        List<Integer> ee1 = Arrays.stream(arr1).boxed().filter(x-> x/10 > 6).collect(Collectors.toList());
        System.out.println(g);
        System.out.println(ee);
        System.out.println(ee1);

        List<String> sss = Arrays.stream(arr1).boxed().map(x-> "Number:"+x).collect(Collectors.toList());
        System.out.println(":::"+sss);

        int[] arry = {1, 6, 2, 5, 3, 8, 7, 9};

        List<Integer> li = new ArrayList<>();
        for(int i=0;i<arry.length-1;i++){
            for(int j=i+1;j<arry.length;j++){
                if(arry[i]+arry[j] == 8){
                    li.add(arry[i]);
                    li.add(arry[j]);
                }
            }
        }
        //with O(n)
        Set<Integer> seen = new HashSet<>();
        List<List<Integer>> result = new ArrayList<>();
        for (int num : arry) {
            int complement = 8 - num;
            if (seen.contains(complement)) {
                result.add(Arrays.asList(complement, num));
            }
            seen.add(num);
        }
        // Print result
        for (List<Integer> pair : result) {
            System.out.println(pair);
        }

        System.out.println(li);

        List<Employee1> emp = new ArrayList<>();
        emp.add(new Employee1("Mayur", "IT",8.3));
        emp.add(new Employee1("Raj", "IT", 8.4));
        emp.add(new Employee1("Anshul", "IT", 7.5));
        emp.add(new Employee1("Hari", "EC", 9.1));
        emp.add(new Employee1("Ram", "EC", 7.8));

        Employee1 emp1 = emp.stream().max(Comparator.comparingDouble(Employee1::getGrade)).get();
        System.out.println(emp1.getName());

        Map<String,Optional<Employee1>> map1 =  emp.stream().collect(Collectors.groupingBy(Employee1::getDept,
                Collectors.maxBy(Comparator.comparingDouble(Employee1::getGrade))));

        System.out.println(map1);

        for(int i =1;i<=100;i++){
            String s = "";
            if(i%3==0){
                s = s+"fizz";
            }
            if(i%5==0){
                s = s+"bizz";
            }
            String res = s.equals("") ? String.valueOf(i) : s;
            System.out.println("-"+res);
        }

        /*IntStream.rangeClosed(1, 100)
                .mapToObj(i -> {
                    String s = "";
                    if (i % 3 == 0) s += "fizz";
                    if (i % 5 == 0) s += "buzz";
                    return s.isEmpty() ? String.valueOf(i) : s;
                })
                .forEach(System.out::println);*/

        String input = "1a2b3c4d5e";

        for (int i = 0; i < input.length(); i += 2) {
            // Get the number
            int count = Character.getNumericValue(input.charAt(i));
            // Get the character
            char ch = input.charAt(i + 1);
            // Print the character 'count' times
            System.out.println(String.valueOf(ch).repeat(count));
        }

        IntStream.range(0, input.length() / 2)
                .mapToObj(i -> {
                    int count = Character.getNumericValue(input.charAt(i * 2));
                    char ch = input.charAt(i * 2 + 1);
                    return String.valueOf(ch).repeat(count);
                })
                .forEach(System.out::println);
    }

    String input = "()[]{)";
    public static boolean isBalanced(String input) {
        Stack<Character> stack = new Stack<>();
        /*for (char ch : input.toCharArray()) {
            switch (ch) {
                case '(', '{', '[' -> stack.push(ch);
                case ')' -> {
                    if (stack.isEmpty() || stack.pop() != '(') return false;
                }
                case '}' -> {
                    if (stack.isEmpty() || stack.pop() != '{') return false;
                }
                case ']' -> {
                    if (stack.isEmpty() || stack.pop() != '[') return false;
                }
            }
        }*/

        return stack.isEmpty(); // All brackets matched
    }


/*    Deque<Character> stack = new ArrayDeque<>();
    Map<Character, Character> bracketPairs = Map.of(
            ')', '(',
            '}', '{',
            ']', '['
    );
    for (char ch : input.toCharArray()) {
        if (bracketPairs.containsValue(ch)) {
            stack.push(ch);
        } else if (bracketPairs.containsKey(ch)) {
            if (stack.isEmpty() || stack.pop() != bracketPairs.get(ch)) {
                return false;
            }
        }
    }

    return stack.isEmpty();*/

    private static void bubbleSOrt(int[] arr){
        int n = arr.length;
        boolean swapped;
        for(int i=0; i< n-1; i++){
            swapped = false;
            for(int j=0;j<n-i-1;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped = true;
                }
            }
            if(!swapped){
                break;
            }
        }
        System.out.println("-------"+ Arrays.toString(arr));
    }

    //nxn matrix and show row and column wise.
    private static void matrix() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter elements");
        int n = sc.nextInt();
        System.out.println("Length----"+n);
        int[][] matrix = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0; j<n; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        //rows wise
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.println(matrix[i][j]);
            }
            System.out.println();
        }
        //columns wise
        for(int j=0;j<n; j++){
            for(int i=0;i<n;i++){
                System.out.println(matrix[i][j]);
            }
            System.out.println();
        }
    }

}