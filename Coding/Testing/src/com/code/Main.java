package com.code;

import java.util.*;
import java.util.concurrent.atomic.*;
import java.util.function.Function;
//import java.util.stream.Collectors;
//import java.util.stream.IntStream;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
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

        /*Table 1: Contains Customer ID, Customer Name & Customer Personal Details
        Table 2: Contains Customer ID, Order ID & Order Details.*/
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

    }

    public static boolean pallen(String str){

        return IntStream.range(0,str.length()/2).noneMatch(i-> str.charAt(i) != str.charAt(str.length()-i-1));
    }

    /*public void testFunctional(){
        Employee e11 = new Employee();
        Employee e22 = new Employee();

        MyInterface interace = (e1,e2) -> e1.getSalary().equals(e2.getSalary());
        boolean out = interace.test(e11,e22);

    }*/
}


/*        @PostMapping("/upload")
        public ResponseEntity<List<Map<String, String>>> uploadFile(@RequestParam("file") MultipartFile file) {
            String filename = file.getOriginalFilename();*/

    //Apache Commons CSV dependency
        /*private List<Map<String, String>> processCsv(MultipartFile file) throws IOException {
            List<Map<String, String>> filtered = new ArrayList<>();
            try (Reader reader = new InputStreamReader(file.getInputStream())) {
                CSVParser parser = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);
                for (CSVRecord record : parser) {
                    double amount = Double.parseDouble(record.get("amount"));
                    if (amount > 5000) {
                        Map<String, String> row = Map.of(
                                "date", record.get("date"),
                                "txtn type", record.get("txtn type"),
                                "amount", record.get("amount"),
                                "extra", record.get("extra") // assuming 4th column is named "extra"
                        );
                        filtered.add(row);
                    }
                }
            }
            return filtered;
        }
//Apache POI for Excel (XLSX and XLS) and poi-ooxml Supports .xlsx (newer Excel format)
        private List<Map<String, String>> processExcel(MultipartFile file) throws IOException {
            List<Map<String, String>> filtered = new ArrayList<>();
            try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {
                Sheet sheet = workbook.getSheetAt(0);
                for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                    Row row = sheet.getRow(i);
                    String date = row.getCell(0).toString();
                    String txtnType = row.getCell(1).toString();
                    double amount = Double.parseDouble(row.getCell(2).toString());
                    String extra = row.getCell(3).toString();

                    if (amount > 5000) {
                        Map<String, String> rowData = Map.of(
                                "date", date,
                                "txtn type", txtnType,
                                "amount", String.valueOf(amount),
                                "extra", extra
                        );
                        filtered.add(rowData);
                    }
                }
            }
            return filtered;
        }

        private List<Map<String, String>> processJson(MultipartFile file) throws IOException {
            ObjectMapper mapper = new ObjectMapper();
            List<Map<String, Object>> records = mapper.readValue(file.getInputStream(), new TypeReference<>() {});
            List<Map<String, String>> filtered = new ArrayList<>();

            for (Map<String, Object> record : records) {
                double amount = Double.parseDouble(record.get("amount").toString());
                if (amount > 5000) {
                    Map<String, String> row = Map.of(
                            "date", record.get("date").toString(),
                            "txtn type", record.get("txtn type").toString(),
                            "amount", record.get("amount").toString(),
                            "extra", record.get("extra").toString()
                    );
                    filtered.add(row);
                }
            }
            return filtered;
        }
*/
/*        @RunWith(SpringRunner.class)
        @SpringBootTest
        public class CalculatorServiceTest*/