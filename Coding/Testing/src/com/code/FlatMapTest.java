package com.code;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.*;

public class FlatMapTest {
    public static void main(String[] args) {

        //Given a list of lists of integers, flatten it and return only numbers greater than 10.
        List<List<Integer>> numbers = Arrays.asList(
                Arrays.asList(5, 12, 7),
                Arrays.asList(15, 3, 20)
        );
        System.out.println(numbers.stream().flatMap(List::stream).filter(x->x>10).toList());

        //Extract All Digits from a List of Numbers
        List<Integer> number = Arrays.asList(123, 45, 6);
        System.out.println(number.stream().flatMap(x-> String.valueOf(x).chars().mapToObj(c -> (char)c)).collect(Collectors.toList()));
        System.out.println(number.stream().flatMap(x-> Arrays.stream(String.valueOf(x).split(""))).toList());

        //cartisian product -> [1, 3]   [1, 4]   [2, 3]    [2, 4]    [3, 3]    [3, 4]
        List<Integer> list1 = Arrays.asList(1,2,3);
        List<Integer> list2 = Arrays.asList(3,4);
        List<int[]> l = list1.stream().flatMap(x -> list2.stream().map(y -> new int[]{x,y})).collect(Collectors.toList());

        l.forEach(i -> {
            System.out.println(Arrays.toString(i));
        });

        //Given a list of sentences, extract all unique words and sort them alphabetically.
        List<String> sentences = Arrays.asList("Java is fun", "Spring is powerful");
        System.out.println(sentences.stream().flatMap(x-> Arrays.stream(x.split(" "))).map(String::toLowerCase).distinct().sorted().collect(Collectors.toList()));

        //Given a list of sentences, extract all words.
        List<String> sentences1 = Arrays.asList("Java is cool", "Java Boot Java");
        List<String> words1 = sentences1.stream().flatMap(s -> Arrays.stream(s.split(" "))).toList();

        // Count Java word in all sentences.
        sentences1.stream().flatMap(x-> Arrays.stream(x.split(" "))).filter(x-> x.equals("Java")).count();

        //count word frequency
        List<String> lists = Arrays.asList("java stream","java flatmap","java map");
        System.out.println(lists.stream().flatMap(x-> Arrays.stream(x.split(" "))).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));

        //Flatten Optional
        List<Optional<String>> listss = Arrays.asList(Optional.of("java"), Optional.empty(),Optional.of("flatmap"));
        List<String> ss = listss.stream().flatMap(Optional::stream).collect(Collectors.toList());
        System.out.println(ss);

        //Cartesian Prduct
        List<Integer> ints = Arrays.asList(1,2);
        List<String> strin = Arrays.asList("A","B","C");

        List<String> s = ints.stream().flatMap(x-> strin.stream().map(y -> x+" - "+y)).collect(Collectors.toList());
        System.out.println(s);

        //duplicate
        int[] a = {1,2,3};
        int[] b = {3,4,6};
        System.out.println(Arrays.stream(a).filter(x -> Arrays.stream(b).anyMatch(y -> x==y)).boxed().toList());

        //Sum of all = 15
        List<String> nums = Arrays.asList("123","45");
        System.out.println(nums.stream().flatMap(x-> Arrays.stream(x.split("") )).mapToInt(Integer::parseInt).sum());

        //Sum of all = 15
        List<Integer> nums1 = Arrays.asList(123,45);
        System.out.println(nums1.stream().flatMapToInt(x-> String.valueOf(x).chars()).map(c -> c-'0').sum());
        System.out.println(nums1.stream().flatMap(x-> Arrays.stream(String.valueOf(x).split(""))).mapToInt(Integer::parseInt).sum());

        // distince from 2 list
        List<String> list11 = Arrays.asList("name1","name2");
        List<String> list22 = Arrays.asList("name1","name3");

        System.out.println(Stream.of(list11,list22).flatMap(List::stream).distinct().toList());
        System.out.println(Stream.concat(list11.stream(),list22.stream()).distinct().toList());

        //Get string start By J and get the frequency of chars of that string
        List<String> name = Arrays.asList("John", "Alice", "Job");
        Map<Character,Long> freq = name.stream().filter(x->x.startsWith("J"))
                .flatMap(x-> x.chars().mapToObj(c->(char)c)).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("......"+freq);
        //OR
        Map<String,Long> freq1 = name.stream().filter(x->x.startsWith("J"))
                .flatMap(x-> Arrays.stream(x.split(""))).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("......"+freq1);

        //Get java count
        List<String> name1 = Arrays.asList("java sum", "spring boot java", "java bean");
        long aa = name1.stream().flatMap(x-> Arrays.stream(x.split(" "))).filter(s1 -> s1.equals("java")).count();

    }
}
