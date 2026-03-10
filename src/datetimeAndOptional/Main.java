package datetimeAndOptional;

import java.time.*;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        // trc java 8
        Date date= new Date(); // tra ve tgian cua he thong theo mili giay (1/1/1970)
        System.out.println("milisecond: "+date.getTime());
        System.out.println(date);

        // tao 1 ngay 2-2-2007: tinh mili gay tu 1/1/1970-2/2/2/007 vv-> rat phuc tap

        // DateTimeAPI
        LocalDate today=LocalDate.now();
        LocalTime time=LocalTime.now();
        LocalDateTime dateTime=LocalDateTime.now();
        ZonedDateTime zonedDateTime=ZonedDateTime.now();

        System.out.println(today);// ngay thang nam
        System.out.println(time);// h phu giay
        System.out.println(dateTime);// ngay thang nam h phut giay
        System.out.println(zonedDateTime);// ngay thang nam h phut giay mui h

        LocalDate bornIn=LocalDate.of(2006,3,3);
        Period age=Period.between(bornIn,today);
        System.out.println("Tuoi: "+age);

        LocalDate nextDate=bornIn.plusDays(100);
        System.out.println(nextDate);

        // optional
        //3 cach khoi tao
        Optional<Integer> op1=Optional.empty();
        Optional<Integer> op2=Optional.of(1);
        Optional<Integer> op3=Optional.ofNullable(2);

        // it dc sd
        if(op3.isPresent()){// co gtri ton tai(gtri khac null)
            // lay ra gtri
            System.out.println(op3.get());
        }

        // hay dc sd
        // lay truc tiep gtri ma ko can ktra dk neu no ton tai hoac 1 gtri chi dinh
        Integer val= op3.orElse(100);// tra ve gtri khac null neu  ko thi tra ve 100

        // lay truc tiep gtri hoac nem ngoai le
        Integer val2=op3.orElseThrow(()->new RuntimeException("Loi "));

        // vd
        List<Integer> randomList= Stream.generate(()->new Random().nextInt(400)-200) // generate : ngau nhien
                .limit(10).toList();
        // tim gtri lon nhat trong danh sach

        Integer max=randomList.stream().max(Integer::compareTo).orElse(Integer.MIN_VALUE);
        // neu randomlist ko co ptu nao thi tra ve 1 gti(trong orElse)

        // tim ra gtri dau tien chia het cho 3 trong danh sach
        Integer find= randomList.stream().filter(v->v%3==0)
                .findFirst()
                .orElseThrow(()-> new RuntimeException("Ko co so nao chia het cho 3"));


    }
}
