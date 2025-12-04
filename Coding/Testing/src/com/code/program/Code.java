package com.code.program;

import com.code.Employee;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Code {
    public static void main(String[] args) {
        int[] arr = {123,456,761,982};
        System.out.println("--"+Arrays.toString(Arrays.stream(arr).boxed().map(x -> x%10).sorted().toArray()));
        String str = "abcabzbc";
        char[] str1 = str.toCharArray();
        int n  = str.length();
        int length = 1;
        for(int i=0; i<n-1;i++){
            int current =str1[i];
            int count = 0;
            for(int j=i+1;j<n;j++){
                if(str1[j] != current){
                    count = count+1;
                }else{
                    break;
                }
            }
            if(count > length){
                length = count;
            }
        }
        //isAnagram
        String s1 = "listen";
        String s2 = "silena";
        int[] count = new int[26]; // For ASCII characters  int[] count = new int[256];
        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i) - 'a']++;                  // count[s1.charAt(i)]++;
            count[s2.charAt(i) - 'a']--;                  // count[s2.charAt(i)]--;
        }
        for (int c : count) {
            if (c != 0){
                System.out.println("not");
            }
        }
        System.out.println("Yes");
        //pallandrom
        String st = "madam";
        List<String> list = Arrays.asList("madam","madrn");
        boolean flag = IntStream.range(0, st.length()/2).noneMatch(x -> st.charAt(x) != st.charAt(st.length()-x-1));
        System.out.println(flag);
        //pallandrom from list
        list.stream().filter(x -> IntStream.range(0, x.length()/2).noneMatch(i -> x.charAt(i ) != x.charAt(x.length()-i-1))).collect(Collectors.toList());

        //**Count Vowels and Consonants**
        String inter = "interview";
        int vowels =0;
        int cons =0;
        for(char ch: inter.toCharArray()){
            if(ch >= 'a' && ch <= 'z'){
                if("aeiou".indexOf(ch) != -1){
                    vowels++;
                }else{
                    cons++;
                }
            }
        }
        System.out.println(vowels +"----"+ cons);
        //Check Pangram. Check if a sentence contains all letters of the alphabet.
        String pan = "The quick brown fox jumps over the lazy dog";
        boolean[] seen = new boolean[26];
        for(char ch: pan.toLowerCase().toCharArray()){
            if(ch >= 'a' && ch <= 'z'){
                seen[ch -'a'] = true;
            }
        }
        boolean isPan = true;
        for(boolean b:seen){
            if(!b){
                isPan = false;
                break;
            }
        }
        System.out.println(isPan);
        //OR
        pan.toLowerCase().chars().filter(ch -> ch >= 'a' && ch <= 'z').forEach(ch -> seen[ch - 'a'] = true);

        List<String> nams = Arrays.asList("Aman raj Singh","Suman Raj","Yaman chand");
        List<String> s11 = nams.stream().sorted(Comparator.comparing(x-> {
            String[] s = x.split(" ");
            return s[s.length-1].toLowerCase();
        })).toList();
        System.out.println(s11);
        System.out.println(nams.stream().sorted(Comparator.comparing(x -> x.split(" ")[x.split(" ").length-1].toLowerCase())).toList());

        String alfha = "aB$C%*D&";
        char[] aa = alfha.toCharArray();
        int start = 0;
        int end = aa.length-1;
        while(start < end){
            if(!Character.isLetter(aa[start])){ //aa[start] >='65' && aa[start] <=90  98 -> 123
                start++;
            }else if(!Character.isLetter(aa[end])){
                end--;
            }else{
                char temp = aa[start];
                aa[start] = aa[end];
                aa[end] = temp;
                start++;
                end--;
            }
        }
        System.out.println(aa);

        List<String> fruits = Arrays.asList("apple","banana","mango", "apple");
        Map<String, Integer> map = fruits.stream().distinct().collect(Collectors.toMap(x -> x, String::length));
        System.out.println(map);
        List<Employee> lists = Arrays.asList(new Employee("sdf","20000"), new Employee("sdf","30000"),
                new Employee("sdf","30000"), new Employee("sdf","50000"));

//top 3 salary with distinct salary.
        List<Employee> top3DistinctEmployees = lists.stream()
                .sorted(Comparator.comparing(
                        e -> Integer.parseInt(e.getSalary()), Comparator.reverseOrder()))
                .collect(Collectors.toMap(e -> e.getSalary(), e-> e, (x,y) -> x , LinkedHashMap:: new)).values().stream()
                .limit(3)
                .collect(Collectors.toList());
        top3DistinctEmployees.forEach(i -> {
            System.out.println(i.getSalary());
        });
//OR
        List<Employee> top = lists.stream().sorted(Collections.reverseOrder(Comparator.comparing(x -> Integer.parseInt(x.getSalary()))))
                .collect(Collectors.toMap(e ->e.getSalary(), e->e, (x,y) -> x, LinkedHashMap::new)).values().stream().limit(3).toList();
//OR
        List<Employee> top1 = lists.stream().collect(Collectors.toMap(x ->x.getSalary(),x->x, (i,j) -> i)).values().stream()
                .sorted(Collections.reverseOrder(Comparator.comparing(c -> Integer.parseInt(c.getSalary())))).toList();

        List<String> strings = Arrays.asList("Ravi","Chand","Aman");
        System.out.println(strings.stream().map(word -> word.chars().mapToObj(c -> String.valueOf((char) c)).reduce((a,b) -> b+a)).toList());


    }
}
