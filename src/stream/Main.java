package stream;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        for(Integer val:list){
            if(val==2){
                list.remove(val);
            }
        }
        System.out.println(list);

        Iterator<Integer> iterator=list.iterator();
        while (iterator.hasNext()){
            if (iterator.next()==1){
                iterator.remove();
            }
        }
        System.out.println(list);

        // tao stream: array, collection
        int[] arr={1,2,3,4,5};
        IntStream streamInt=Arrays.stream(arr);

        Stream<Integer> stream2= list.stream();
        // thao tac trung gian:sorted,limit,distinct,filter,map, ...
        IntStream stream3= streamInt.filter(value -> value%2==0);

        // thao tac dau cuoi ( tra ve gtri/void): sum,foreach,reduce,count,findFirst,findAny,anyMatch,allMatch, min,max,average
        OptionalDouble avg= stream3.average();
        System.out.println("avg: "+avg);

        // vd : tao 1 list 100 so nguyen ngau nhien tu -200->200
        List<Integer> randomList=Stream.generate(()->new Random().nextInt(400)-200) // generate : ngau nhien
                .limit(100).toList();// limit: gioi han. toList: dong goi list lai
        // 1: Loc va in cac so nguyen duong ra man hinh
        randomList.stream().filter(val->val>0).forEach(integer -> System.out.print(integer+ " "));
        // 2: Loai bo cac so trung lap
        List<Integer> distinctList=randomList.stream().distinct().toList();// distinct: loai bo trung lap
        System.out.println("\nDistinctList: "+ distinctList);
        // 3: Sx cac so theo thu tu tu lon->be
        System.out.println("SX");
        randomList.stream().sorted(Comparator.reverseOrder()).forEach(integer -> System.out.print(integer+" "));
        // 4: Tinh min,max
        Integer min=randomList.stream().min(Comparator.comparingInt(o->o)).get();
        Integer max=randomList.stream().max(Comparator.comparingInt(o->o)).get();
        System.out.println("\nMin: "+min +" |Max: "+max);
        // 5: Tinh tong tat ca cac ptu
        Integer sum=randomList.stream().reduce(0,(temp,val)->temp+val);
        System.out.println("Tong: "+sum);
        // 6: Ktra gtri n nhap vao co ton tai trong danh sach khong
        boolean isExit=randomList.stream().anyMatch(num-> num==100);
        System.out.println("So 100 co ton tai trong list hay khong: "+isExit);
        // 7: Chuyen cac so am thanh so doi cua no
        List<Integer> mapInt=randomList.stream().map(num->num<0?(-num):num).toList();// dung map+ toan tu 3 ngoi
        System.out.println("Map Interger: "+mapInt);

    }
}
