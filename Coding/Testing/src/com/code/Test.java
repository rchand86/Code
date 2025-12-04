package com.code;

import java.math.BigInteger;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class Test {
    public static void main(String[] args) {
        System.out.println("Hello");

        String[] cons = {"flower","flow","flo"};

        String first = cons[0];
        for(int i=1;i<cons.length;i++){
            while(cons[i].indexOf(first) != 0){                //while (!cons[i].startsWith(first)) {
                first = first.substring(0,first.length()-1);
                if(first.isEmpty()){
                    System.out.println("Blank no output");
                }
            }
        }
        System.out.println(first);

        //map.put(c, map.getOrDefault(c,0)+1);
        String str = "3456214";

        String[] a = str.split("");
        int oddSum=0;
        int evenSum = 0;
        for(int i=1;i<=str.length();i++){
            if(i%2 ==0){
                evenSum = evenSum + Integer.parseInt(a[i-1]);
            }else{
                oddSum = oddSum + Integer.parseInt(a[i-1]);
            }
        }

        int last = (evenSum+oddSum)/10;

        System.out.println(last);

        int[] aa = {3,4,5,6,2,1,4};
        int n = aa.length;
        int sum =0;
        for(int i=0;i<n;i++){
            int indexVal = aa[i];
            for(int j=1;j<=indexVal;j++){
                sum = sum + aa[i+j];
            }
            i = i+ indexVal;

        }
        System.out.println(sum);

        // sort by last element.
        int[] arr = {123,456,761,982};
        List<Integer> list = Arrays.stream(arr).boxed().sorted(Comparator.comparing(x->x%10)).toList();


        //reverse prime print
        IntStream.rangeClosed(1,100)
                .boxed()
                .filter(Test:: isPrime)
                .sorted(Collections.reverseOrder()) //  .sorted((a,b) -> b-a )                       // a-b for asc
                .forEach(System.out::println);

    }


    private static boolean isPrime(int n) {
        if(n < 2) return false;
        return IntStream.rangeClosed(2, (int)Math.sqrt(n)).noneMatch(i -> n%i ==0);
    }

    /*{
        List<Integer> list = Arrays.asList(15,21,94,66,87,10);
        //even
        list.stream().filter(x->x%2==0).forEach(System.out::println);

        // SOrt by last digit
        List<Integer> intList = list.stream().sorted(Comparator.comparingInt(x->x%10)).toList();
        //Sort by first digit
        List<Integer> intList1c=  list.stream().sorted(Comparator.comparingInt(x -> Integer.parseInt(x.toString().substring(0,1)))).toList();
        //Max
        List<Integer> numbers = Arrays.asList(15, 21, 21, 66, 87, 10);
        int a = list.stream().max(Integer::compareTo).get();
        int b = list.stream().mapToInt(Integer::intValue).max().getAsInt();

        //all > 0
        boolean flag = list.stream().allMatch(x->x >0);

        //Join
        List<String> str = Arrays.asList("Java","springboot","Micr");
        String ss = str.stream().collect(Collectors.joining(" ")).toString();

        //Even and Odd in Map
        Map<Boolean,List<Integer>> gg = list.stream().collect(Collectors.partitioningBy(x -> x%2 ==0));
        List<List<Integer>> even = gg.entrySet().stream().filter(x-> x.getKey() == true).map(Map.Entry::getValue).toList();

        //Prime 1 - 100
        IntStream.rangeClosed(2, 100)
                .filter(x -> IntStream.rangeClosed(2, (int)Math.sqrt(x)).allMatch(i -> x%i != 0))
                .forEach(System.out::println);

        //Group by String length
        Map<Integer,List<String>> rr = str.stream().collect(Collectors.groupingBy(x->x.length()));
        System.out.println("-----------"+rr);

        //Non Null in List
        List<String> str1 = Arrays.asList("Java","springboot",null);
        System.out.println(str1.stream().filter(Objects::nonNull).toList());

        // Add Index before each element of list.
        numbers.stream().map(x-> "Index"+x).toList();
        IntStream.range(0 , str1.size())
                .mapToObj(i -> "Index" + i + " : "  + str1.get(i)).forEach(System.out::println);

        List<String> words = Arrays.asList("apple", "bat", "banana", "cat");

        //Sort a list of strings by length and then alphabetically
        List<String> sss = words.stream().sorted(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder())).toList();

        //Custom Collector to concatenate strings with a prefix and suffix
        List<String> names = Arrays.asList("John", "Alice", "Bob");

        String res = names.stream().collect(Collectors.joining(" ", "[", "]"));
        System.out.println(res);


        //Find the employee with the highest salary using reduce
        int[] salary = {100,45,700,900,999};
        int maxSalary = Arrays.stream(salary).reduce((a1,b1) -> a1>b1 ? a1:b1).getAsInt();


        // Parallel Stream to sum large numbers
        LongStream.rangeClosed(1, 100).parallel().sum();

        List<BigInteger> bigNumbers = IntStream.rangeClosed(1, 1000000).mapToObj(BigInteger::valueOf).toList();
        BigInteger sum = bigNumbers.parallelStream().reduce(BigInteger.ZERO, BigInteger::add);



        //Common int of both array
        int[] first = {1,2,3,4};
        int[] sec = {1,2,5,6};
        List<Integer> common = Arrays.stream(first).filter(x -> Arrays.stream(sec).anyMatch(y -> x==y)).boxed().toList();


        //max length in given array of string
        String ar[] = {"Amar","banana","sing"};
        //System.out.println(Arrays.stream(ar).max(Comparator.comparingInt(String::length)).get());
        //System.out.println(Arrays.stream(ar).mapToInt(String::length).max().getAsInt());

//reverse string
        String name = "hello";
        String reve = IntStream.range(0,name.length()).mapToObj(i -> name.charAt(name.length()-i-1)).map(String::valueOf).collect(Collectors.joining(""));
//OR
        StringBuilder reverse = new StringBuilder();
        for(int i=name.length()-1; i>=0;i--){
            reverse.append(name.charAt(i));
        }
        //Reverse each word in a sentence
        String sentence = "Hello World";
        String join = Arrays.stream(sentence.split(" ")).map(word -> new StringBuilder(word).reverse().toString()).collect(Collectors.joining(" "));
        System.out.println("join  " + join);
//OR
        System.out.println(Arrays.stream(sentence.split(" "))
                .map(word -> word.chars().mapToObj(c -> String.valueOf((char) c)).reduce("",(x,y) -> y+x)).collect(Collectors.joining(" ")));

//Reverse using java 8
        int[] a1 = { 1, 2, 3, 4};
        IntStream.range(0, a1.length/2).forEach(x-> {
            int temp = a1[x];
            a1[x] = a1[a1.length-x-1];
            a1[a1.length-x-1] = temp;
        });
        System.out.println(Arrays.toString(a1));
//OR
        int[] a11 = {1, 2, 6, 4};
        IntStream.range(0,a11.length).mapToObj(x -> a11[a11.length-x-1]).toArray();
        System.out.println("reverse no----"+Arrays.toString(IntStream.range(0,a11.length).mapToObj(x -> a11[a11.length-x-1]).toArray()));

        String name1 = "hello";
        String name2 = "hello World";



        //isAnagram
        String st1 = "listen";
        String st2 = "silent";
        boolean flag1 = Arrays.stream(st1.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .equals(Arrays.stream(st2.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));

        boolean flag2 = st1.chars().mapToObj(c-> (char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .equals(st2.chars().mapToObj(c-> (char) c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));

        boolean isAnagram = Arrays.equals(
                st1.chars().sorted().toArray(),
                st2.chars().sorted().toArray()
        );

        //Get Unique Characters from a List of Words
        List<String> word = Arrays.asList("Java", "Spring");
        word.stream().flatMap(x-> x.chars().mapToObj(c-> (char)c)).distinct().collect(Collectors.toList());

    }*/

}
