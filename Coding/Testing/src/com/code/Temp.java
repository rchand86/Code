package com.code;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Temp {
    public static void main(String[] args) {

        int[] array = {7,8,4,3,8,7,2,0};
        int n = array.length;

        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(array[j] > array[j+1]){
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(array));

        int[] arr = new int[n];
        arr[0] = array[0];
        int j = 1;
        for(int i=1;i<n;i++){
            if(array[i] > array[i-1]){
                arr[j] = array[i];
                j++;
            }
        }

        System.out.println(Arrays.toString(arr));






    }

    /*{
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


    }*/

    /*{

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

        *//*IntStream.rangeClosed(1, 100)
                .mapToObj(i -> {
                    String s = "";
                    if (i % 3 == 0) s += "fizz";
                    if (i % 5 == 0) s += "buzz";
                    return s.isEmpty() ? String.valueOf(i) : s;
                })
                .forEach(System.out::println);*//*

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
    }*/


    /*{
        String input = "gainjavaknowledge";
        //char count
        Map<String,Long> a = Arrays.asList(input.split("")).stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        Map<String,Long> as = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(a);
        System.out.println(as);

        // Merge
        Map<Integer,String> map1 = new HashMap<>();
        map1.put(1,"Ravi");
        map1.put(2,"raj");
        map1.put(3,"sam");
        Map<Integer,String> map2 = new HashMap<>();
        map2.put(4,"taru");
        map2.put(2,"ban");
        map2.forEach((key,value) -> map1.merge(key,value,(v1,v2) -> v1));
        System.out.println(map2);
        System.out.println("merge mapped1: "+map1);

        //
        Map.Entry<Integer,String> art = map1.entrySet().stream().max(Map.Entry.comparingByKey()).get(); // max key with Entry obj
        map1.keySet().stream().max(Comparator.comparing(Integer::intValue)).get(); // max Key
        System.out.println("max Entry by Key: "+art);

        //nth/2nd highest salary
        Map.Entry<Integer,String> s = map1.entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByKey())).toList().get(1); // from up
        Map.Entry<Integer,String> s1 = map1.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList().get(map1.size()-2); // from down
        System.out.println("second largest: "+s);

        //SummintINt/averagingInt
        List<Employee> employees = Arrays.asList(
                new Employee("2025-07-14", "100"),
                new Employee("2025-07-14", "150"),
                new Employee("2025-07-15", "200"),
                new Employee("2025-07-15", "50"));
        Map<String,Integer> max = employees.stream().collect(Collectors.groupingBy(Employee::getDate,Collectors.summingInt(e-> Integer.parseInt(e.getSalary()))));
        Map<String,Double> max1 = employees.stream().collect(Collectors.groupingBy(Employee::getDate,Collectors.averagingInt(e-> Integer.parseInt(e.getSalary()))));
        System.out.println("--Sum of date values: "+max);
        System.out.println("--Average of date values: "+max1);

        //pallen
        System.out.println(pallen("abbah"));

        // give me max int and sum of all ints
        String[] share = {"a-10", "b-20", "c-30"};
        int[] ints = Arrays.stream(share).mapToInt(s11-> Integer.parseInt(s11.split("-")[1])).toArray();
        int max11 = Arrays.stream(ints).max().getAsInt();
        int sum = Arrays.stream(ints).sum();
        System.out.println("sum and max"+sum +"--"+max11);

//IntStream.range -> Start is inclusive, end is exclusive (1234)  && IntStream.rangeClosed -->> Start is inclusive, end is also inclusive (12345)
        //Prime no
        int number = 10;
        //if (number <= 1) return false;
        boolean aaa = IntStream.range(2, number)
                .noneMatch(n -> number % n == 0);
        System.out.println(".........."+aaa);

        List<Integer> alist = Arrays.asList(1,2,3,4,5,6,7,1,2,3,6,8,9);
        //int[] alist1 = {1,2,3,4,5,6,7,1,2,3,6,8,9};

        // Distinct
        List<Integer> distinct = alist.stream().distinct().collect(Collectors.toList());

        //Duplicate
        HashSet<Integer> unique = new HashSet<>();
        List<Integer> duplicate = alist.stream().filter(x -> !unique.add(x)).collect(Collectors.toList());

        //Unique 4 5 8 9
        List<Integer> unique1 = alist.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet()
                .stream().filter(entry -> entry.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());

        System.out.println("distinct: "+distinct);
        System.out.println("duplicate: "+duplicate);
        System.out.println("unique: "+unique1);

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie","Anil");
        List<String> aNames = names.stream().filter(x-> x.startsWith("A")).collect(Collectors.toList());

        List<Integer> numbers = Arrays.asList(32,45,65,31,30,39);
        List<Integer> tNumbers = numbers.stream().filter(x-> x.toString().startsWith("3")).collect(Collectors.toList());

        System.out.println("AtartWith A: "+aNames);
        System.out.println("AtartWith 3: "+tNumbers);

        String pallen = "pallen";
        boolean pall = IntStream.range(0,pallen.length()/2).noneMatch( x-> pallen.charAt(x) != pallen.charAt(pallen.length()-x-1));

        int num = 5;
        int fact = 1;
        for(int i=1;i<=num;i++){
            fact = fact *i;

        }
        System.out.println("factorial : "+fact);

        *//*Table 1: Contains Customer ID, Customer Name & Customer Personal Details
        Table 2: Contains Customer ID, Order ID & Order Details.*//*
        //Print customerid, customer name, order id who have placed orders
        //Print customerid, customer name who does not have any orders (using join)

        //1
        // select * from Cus c inner join Ord o on c.id = o.cusid
        //2
        //select * from Cus c left join Ord o on c.id = o.cid where o.oid/o.cid is null;

        List<Integer> l = Arrays.asList(10, 20, 30, 40, 50, 60, 70,80,90);
        AtomicInteger atome = new AtomicInteger();
        Collection<List<Integer>> values = l.stream().collect(Collectors.groupingBy(x -> atome.getAndIncrement()/3)).values();
        Map<Integer, List<Integer>> values1 = l.stream().collect(Collectors.groupingBy(x -> atome.getAndIncrement()/3));
        System.out.println("values in pairs of 3: "+ values); // [[10, 20, 30], [40, 50, 60], [70, 80, 90]]
        System.out.println("All Map of 3: "+ values1); // {3=[10, 20, 30], 4=[40, 50, 60], 5=[70, 80, 90]}

        // Emp Dept Questions:
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("Mayur", "IT", "100", 1000));
        employeeList.add(new Employee("Raj", "IT", "101", 2000));
        employeeList.add(new Employee("Anshul", "IT", "102", 3000));
        employeeList.add(new Employee("Hari", "EC", "102", 3000));
        employeeList.add(new Employee("Ram", "EC", "102", 3000));

        // Max salary in each Dept
        Map<String,Optional<Employee>> emp = employeeList.stream().collect(Collectors.groupingBy(Employee::getDept,
                Collectors.maxBy(Comparator.comparingInt(Employee::getSalary2))));

        // No of emp in each dept
        Map<String,Long> noOf = employeeList.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));
        System.out.println(noOf);
        //Find the department name which has the highest number of employees
        Map.Entry<String,Long> emmm = employeeList.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println("Dept with max no of emp: "+emmm);

        //nth highest no
        int n = 2;
        int a22 = l.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList()).get(n-1);
        System.out.println("second/nth largest no from int list: "+ a22);

        Map<String, Integer> employeeSalaries = new HashMap<>();
        employeeSalaries.put("Sarad",1000);
        employeeSalaries.put("Arad",30000);
        employeeSalaries.put("Marad",29999);

        Map.Entry<String,Integer> a33 =
                employeeSalaries.entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByValue())).collect(Collectors.toList()).get(n-1);
        System.out.println("nth no from Map : "+a33);

        List<Integer> alist1 = Arrays.asList(1,2,3,4,5,6,7,1,2,3,6,8,9);
        int firstRepeted = alist1.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(x->x.getValue() > 1).map(Map.Entry::getKey).findFirst().get();
        System.out.println("first repeted : "+firstRepeted);
        int firstNonRepet = alist1.stream().collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(x->x.getValue() == 1).map(x->x.getKey()).findFirst().get();
        System.out.println("firstNonRepet: "+firstNonRepet);

        List<Integer> numberss = Arrays.asList(10, 20, 30, 40, 50);
        int tt = numberss.stream().mapToInt(Integer::intValue).max().orElse(0);
        int aaaa = numberss.stream().max(Comparator.comparing(Integer::intValue)).orElse(0);
        System.out.println("max : "+tt);

        //SOrt by length and by assending
        List<String> name = Arrays.asList("Ravi","Chand","Java","INterview");
        //Sort by assending
        List<String> ll = name.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());
        System.out.println(ll);
        List<String> sorted = name.stream().sorted().collect(Collectors.toList());
        List<String> sorted1 = name.stream().sorted().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
        List<String> sortedRev = name.stream().sorted(Collections.reverseOrder(Comparator.comparing(String::length))).collect(Collectors.toList());
        List<String> sortedRev1 = name.stream().sorted(Comparator.comparing(String::length, Comparator.reverseOrder())).collect(Collectors.toList());
        System.out.println("::::sorted By length:"+sortedRev);
        System.out.println("::::sorted By length:"+sortedRev1);
        //sort by length
        name.sort((x,y) -> Integer.compare(x.length(),y.length()));
        name.sort(Comparator.comparingInt(String::length));
        // Sort in descending order by length
        name.sort(Comparator.comparingInt(String::length).reversed());


        System.out.println(":::::assen::::"+sorted);
        System.out.println("::::::by length:::"+name);

        List<Integer> nums = Arrays.asList(1,2,3,4,5,6);
        List<Integer> bb = nums.stream().filter(x-> (x % 2 == 0)).map(x->x*x).collect(Collectors.toList());
        System.out.println("::::::"+bb);

        List<String> words = Arrays.asList("Hello", "World", "Java");
        String result = String.join(" ", words);
        System.out.println(result); // Output: Hello World Java

        //max length string
        List<String> words1 = Arrays.asList("java", "stream", "lambda", "optional");
        String strr = words1.stream().max(Comparator.comparing(String::length)).get();
        System.out.println(":::::::::::max length string::"+strr);

        //Merge 2 unsorted array into one sorted one.
        Integer[] a1 = {2,3,1,4,9,8};
        Integer[] a2 = {9,6,7,3,8};
        List<Integer> sotes = Stream.concat(Arrays.stream(a1),Arrays.stream(a2)).sorted().collect(Collectors.toList());
        System.out.println(":::::::using Stream"+sotes);

        int[] a11 = {2,3,1,4,9,8};
        int[] a21 = {9,6,7,3,8};
        List<Integer> sotes1 = IntStream.concat(Arrays.stream(a11),Arrays.stream(a21)).sorted().boxed().collect(Collectors.toList());
        System.out.println("::::::"+sotes1);

        //3 min and max from list/array
        Arrays.stream(a1).sorted().limit(3); // min 3
        List<Integer> asfd = Arrays.stream(a11).boxed().sorted(Collections.reverseOrder()).limit(3).collect(Collectors.toList()); // max 3
        System.out.println("::::"+asfd);

        // get last element // skip n number and keet rest in new stream // here n = 5 (6-1= 5) So skip first 5 no and keep the rest i.e last 8 no
        System.out.println(":::::::::"+Arrays.stream(a1).skip(a1.length-1).findFirst().get());

        int a122 = 123;
        int a45 = Arrays.stream(String.valueOf(a122).split("")).mapToInt(Integer::parseInt).sum();
        System.out.println("::::::SUM of nu::::::"+a45);

        //Second largest
        Arrays.stream(a1).sorted(Collections.reverseOrder()).skip(1).findFirst();

        //Sum of first 10 narutal no
        IntStream.range(1,11).sum();

        //find string which start with number
        words1.stream().filter(x-> Character.isDigit(x.charAt(0))).collect(Collectors.toList());

        //Fibonacci to count
        int count = 10;
        //int[] fib = new int[]{0, 1};
        int[] fib = {0, 1};
        IntStream.range(0, count).forEach(i -> {
            System.out.print(fib[0] + " ");
            int next = fib[0] + fib[1];
            fib[0] = fib[1];
            fib[1] = next;
        });
//OR
        int[] fact1 = new int[count];
        fact1[0] = 0;
        fact1[1] = 1;
        IntStream.range(2,count).forEach(x-> fact1[x] = fact1[x-1] + fact1[x-2]);
        System.out.println("--fact----"+Arrays.toString(fact1));

        String[] srrr = {"Milind","Mehta","follow","java8","Microservice","Springboot"};
        String ss = Arrays.stream(srrr).max(Comparator.comparingInt(String::length)).get();
        System.out.println("max::::"+ss);
        String ss111 = Arrays.stream(srrr).reduce((s11,s222) -> s11.length()>s222.length() ? s11:s222).orElse(null);
        System.out.println(":::::::::"+ss111);

        List<Integer> numss1 = Arrays.asList(100, 2, 3, 4, 33, 6);
        int a2211  = numss1.stream().min(Integer::compareTo).get();
        numss1.stream().min(Comparator.comparing(Integer::intValue)).get();
        System.out.println(a2211);

        //select max(salary) from emp where salary < select max(salary) from emp where salary NOT IN (select max(salary) from emp)
        //select salary from emp order by salary desc limit 1 offset 2

        // get emp name with his manager
        //SELECT emp.name AS employee_name, manager.name AS manager_name FROM Employee AS emp
        //JOIN Employee AS manager ON emp.manager_id = manager.emp_id;

        int[] arr = {1,6,2,5,2,9,7,9};
        int second = Arrays.stream(arr).boxed().distinct().sorted(Collections.reverseOrder()).collect(Collectors.toList()).get(1);
        List<Integer> aa = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() > 1).map(Map.Entry  :: getKey).collect(Collectors.toList());

        System.out.println(":::::Second"+second);
        System.out.println(":::::::duplicate::"+aa);

    }*/



}
