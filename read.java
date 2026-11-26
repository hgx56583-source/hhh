// // 这是一个简单的java程序，用于输出hello world
// /* 这是一个简单的释释，用于说明程序的功能 */
// public class java {
//   public static void main(String[] args) {
//     System.out.println("hello world");
//     System.out.println("hello java");
//     System.out.println("hello java");
//     System.out.println("hello java");
//     int a = 10;
//     long c = 200000000000000000L;
//     boolean d = true;
//     double b = 30.5;
//     float e = 40.5f;
//     char f = 'a';
//     System.out.println(a+b);
//     System.out.println(c);
//     System.out.println(d);
//     System.out.println(e);
//     System.out.println(f);


//   }
// }

// import java.util.Scanner;

// public class input{
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     // int a = sc.nextInt();
//     // System.out.println(a);

//     // double b = sc.nextDouble();
//     // System.out.println(b);
//     String str=sc.next();
//     System.out.println(str);
//   }
// }



// public class sum{
//   public static void main(String[] args) {
//     int a=10;
//     int b=20;
//     System.out.println(a+b);  
//     System.out.println(a-b);  
//     System.out.println(a*b);  
//     System.out.println(a/b);  
//     System.out.println(a%b);  
//   }
// }

// import java.util.Scanner;

// public class num{
//   public static void main(String[] args) {
//     Scanner sc =new Scanner(System.in);
//     int number = sc.nextInt();
//     int ge = number%10;
//     System.out.println("个位数是："+ge);
//     int shi = number/10 %10;
//     System.out.println("十位数是："+shi);
//     int bai = number/100 %10;
//     System.out.println("百位数是："+bai);
//   }
// }


// public class time {
//   public static void main(String[] args) {
//     int time = 3661;
//     int hour =time/3600;
//     System.out.println(hour);
//     int minute = time%3600 /60;
//     System.out.println(minute);
//     int second = time%3600 %60;
//     System.out.println(second);
//     System.out.println("时间是："+hour+"时"+minute+"分"+second+"秒");
//   }
// }


//java 在相加的时候会把short/byte类型转换为int类型，再相加,如果是double类型就会把int类型转换为double类型向上取类型
// public class convert{
//   public static void main(String[]  args){
//     short a=100;
//     short b=200;
//     byte c=(byte)(a+b);    // 强制类型转换，将int类型转换为byte类型  会 导致精度下降能不转换就不转换
//     int d=(int)(a+b); 
//     System.out.println(c);
//     System.out.println(d);
//   }
// }



//ascll码表
// public class convert{
//   public static void main(String[] args) {
//     char a='B';
//     char b=(char)(a+32);
//     int c=(int)(a+32);
//     System.out.println(b);
//     System.out.println(c);
//   }
// }


// public class convert{
//   public static void main(String[] args) {
//     int a=10;
//     String str="hello java";
//     System.out.println(str+a);     //只要有字符串就是拼接
//   } 
// }


// public class sum{
//   public static void main(String[] args) {
//     int a=10;
//     int b=++a + a++;
//     System.out.println(b);
//   }
// }


// public class sum{
//   public static void main(String[] args) {
//     int a=10;
//     int b=20;
//     // a =b;
//     // a +=b;
//     // a -=b;
//     // a *=b;
//     // a /=b;
//     // a %=b;
//     System.out.println(a);
//     System.out.println(b);
//   }
// }


// public class sum{
//   public static void main(String[] args) {
//     int a=10;
//     int b=20;
//     // a >=b;
//     // a <=b;
//     // a ==b;
//     // a <b;
//     // a >=b;
//      System.out.println(a);
//     System.out.println(b);
//   }
// }


// import java.util.Scanner;

// public class sum{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     System.out.println("输入一个三位数");
//     int number=sc.nextInt();
//     int ge=number%10;
//     int shi =number /10 %10;
//     int bai =number /100;
//     int num=ge+shi+bai;
//     boolean num1=num %3 ==0;
//     System.out.println(num1);

//   }
// }

// import java.util.Scanner;

// public class Operation{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int num=sc.nextInt();
//     boolean b= num >5 & num <10;
//     System.out.println(b);
//   }
// }


// import java.util.Scanner;

// public class Operation{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int num=sc.nextInt();
//     boolean b= num >5 | num <10;
//     System.out.println(b);
//   }
// }


// import java.util.Scanner;

// public class Operation{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int num=sc.nextInt();
//     boolean b= num >5 || num <10;     //只要左边为true后面就不用执行了
//     System.out.println(b);
//   }
// }

// import java.util.Scanner;

// public class Operation{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int num=sc.nextInt();
//     boolean b= num >5 && num <10;     //只要左边为false后面就不用执行了
//     System.out.println(b);
//   }
// }


// import java.util.Scanner;

// public class Operation{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int num=sc.nextInt();
//     int ge = num%10;
//     int shi = num/10 %10 ;
//     int bai = num/100%10;
//     int qian = num/1000 %10;
//     boolean b=ge==qian  && shi ==bai;     //只要左边为false后面就不用执行了
//     System.out.println(b);
//   }
// }



// public class Operation{
//   public static void main(String[] args) {
//     int num=21;
//     int ge = num%10;
//     int shi = num/10 %10;
//     System.out.println(ge ==7 || shi ==7 || num%7==0);
//   }
// }


// public class Operation{
//   public static void main(String[] args) {
//     int num=21;
//     int num1=20;
//     boolean bl=num!=num1;
//     System.out.println(bl);
//   }
// }


// public class Operation{
//   public static void main(String[] args) {
//     int num=21;
//     int num1=20;
//     int bl=num >num1? num:num1;   ///三元运算符如果num大于num1就打印num如果不是就打印num1
//     System.out.println(bl);
//   }
// }


// public class sum{
// public static void main(String[] args) {
//   int num=19;
//   if (num<20){
//     System.out.println("20大于19");
//   }else{
//     System.out.println("你好");
//   }
// } 
// }

// import java.util.Scanner;

// public class sum {
//   public static void main(String[] args) {
//     Scanner sc= new Scanner(System.in);
//     int price=sc.nextInt();
//     double price1= price *0.9;   //饱了吗
//     double price2=0;
//     if (price>=30){              //美了吗
//       price2=price-10;
//     }else{
//       price2=price;
//     }
//     if (price1>price2){
//       System.out.println("饱了吗便宜");
//     }else{
//       System.out.println("美了吗便宜");
//     }
//   }
// }



// import java.util.Scanner;

// public class sum {
//   public static void main(String[] args) {
//     Scanner sc= new Scanner(System.in);
//     int num=sc.nextInt();
//     boolean num1=num %2==0;
//     if (num1){
//     System.out.println(num/2);
//     }else{
//       System.out.println(3*num+1);
//     }
//   }
// }

// import java.util.Scanner;

// public class num{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     double sum=sc.nextDouble();
//     int discount=0;
//     if (sum>0 ){
//       if(sum>10&& sum <50){
//         discount=5;
//       }else if(sum>50){
//         discount=10;
//       }
//     }else{
//       System.out.println("输出价格有误");
//     }
//     double money=sum-discount;
//     System.out.println("优惠后的价格"+money);
//   }
// }



// import java.util.Scanner;

// public class num{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     double a=sc.nextDouble();
//     double b=sc.nextDouble();
//     double c=sc.nextDouble();
//     if (a+b>c && a+c>b && b+c>a){
//       if(a==b||a==c){
//         System.out.println("等边三角形");
//       }else if(a==b || a==c || b==c){
//         System.out.println("等腰三角形");
//       }else if(a*a+b*b==c*c || a*a+c*c==b*b || b*b+c*c==a*a){
//         System.out.println("直角三角形");
//       }else{
//         System.out.println("普通三角形");
//       }
//     }else{
//       System.out.println("不是三角形");
//     }
//   }
// }



// import java.util.Scanner;

// public class num {
//   public static void main(String[] args) {
//     Scanner sum=new  Scanner(System.in);
//     int in=sum.nextInt();
//     switch (in) {
//       case 1:             //不可以写变量
//         System.out.println("星期1");
//         break;
//       case 2:
//         System.out.println("星期2");
//         break;
//       case 3:
//         System.out.println("星期3");
//         break;
//       case 4:
//         System.out.println("星期4");
//         break;
//       case 5:
//         System.out.println("星期5");
//         break;
//       case 6:
//         System.out.println("星期6");
//         break;
//       case 7:
//         System.out.println("星期7");
//         break;
//       default:
//         System.out.println("没有这个星期");
//         break;
//     }
//   }
// }



// import java.util.Scanner;

// public class match{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int motch=sc.nextInt();
//     switch (motch){
//       case 1:
//       case 2:
//       case 12:
//       System.out.println("冬天");
//       break;
//       case 3:
//       case 4:
//       case 5:
//         System.out.println("春天");
//         break;
//       case 6:
//       case 7:
//       case 8:
//         System.out.println("夏天");
//         break;
//       case 9:
//       case 10:
//       case 11:
//         System.out.println("秋天");
//         break;
//       default:
//         System.out.println("没有这个季节");
//         break;
//     }
//   }
// }




// import java.util.Scanner;

// public class num {
//   public static void main(String[] args) {
//     Scanner sum=new  Scanner(System.in);
//     int in=sum.nextInt();
//     switch (in) {
//       case 1 -> System.out.println("星期1");
//       case 2 -> System.out.println("星期2");      //如果case里面只有一个语句就不用写{}
//       case 3 -> System.out.println("星期3");
//       case 4 -> System.out.println("星期4");
//       case 5 -> System.out.println("星期5");
//       case 6 -> System.out.println("星期6");
//       case 7 -> System.out.println("星期7");
//       default-> System.out.println("没有这个星期");
//     }
//   }
// }



// import java.util.Scanner;

// public class match{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int motch=sc.nextInt();
//     switch (motch){
//       case 1,2,12:
//       System.out.println("冬天");
//       break;
//       case 3,4,5:
//         System.out.println("春天");
//         break;
//       case 6,7,8:
//         System.out.println("夏天");
//         break;
//       case 9,10,11:
//         System.out.println("秋天");
//         break;
//       default:
//         System.out.println("没有这个季节");
//         break;
//     }
//   }
// }



// import java.util.Scanner;

// public class match{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int motch=sc.nextInt();
//     String name=switch (motch){
//       case 1,2,12 -> {
//       yield "冬天";
//     }
//       case 3,4,5 -> {
//         yield "春天";
//       }
//       case 6,7,8 ->{
//         yield "夏天";
//       }
//       case 9,10,11 ->{
//         yield "秋天";
//       }
//       default ->{
//         yield "没有这个季节";
//       }
//     };
//     System.out.println(name);
//   }
// }


// import java.util.Scanner;

// public class match{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int motch=sc.nextInt();
//     String name=switch (motch){
//       case 1,2,12 -> "冬天";
//       case 3,4,5 -> "春天";
//       case 6,7,8 -> "夏天";
//       case 9,10,11 -> "秋天";
//       default -> "没有这个季节";
//     };
//     System.out.println(name);
//   }
// }


// public class f{
//   public static void main(String[] args) {
//     for (int i=1; i<=2;i++){
//       System.out.println("你好");
//     }
//   }
// }

// public class f{
//   public static void main(String[] args) {
//     int sum=0;
//     for (int i=1; i<=2;i++){
//       sum=i +sum;
//     }
//       System.out.println(sum);
//   }
// }

// import java.util.Scanner;

// public class f{
//   public static void main(String[] args) {
//     Scanner sc= new  Scanner(System.in);
//     int num1=sc.nextInt();
//     int num2=sc.nextInt();
//     int count=0;
//     for (int i=num1; i<=num2;i++){
//       if(i%3==0&i%5==0){
//         count++;
//       }
//     }
//     System.out.println(count);
//     }
//   }


// import java.util.Scanner;

// public class f{
//   public static void main(String[] args) {
//     int a=0;
//     int b=1;
//     int c=0;
//     for (int i=3;i<=10;i++){
//       c=a+b;
//       a=b;
//       b=c;
//     }
//     System.out.println(c);
//     }
// }



// import java.util.Scanner;

// public class f{
//   public static void main(String[] args) {
//     Scanner sc= new  Scanner(System.in);
//     int num1=sc.nextInt();
//     int num2=sc.nextInt();
//     int num=0;
//     for (int i=num1; i<=num2;i++){
//       if(i%2==0){
//         num=num-i;
//       }else{
//         num=num+i;
//       }
//     }
//     System.out.println(num);
//     }
//   }



// public class wh{
//   public static void main(String[]args){
//       int count=0;
//       while (count<10) {
//         System.out.println(count);
//         count++;
//       }
//       System.out.println(count);
//     }
// }



// public class money{
//   public static void main(String[] args) {
//     double money=10000;
//     double moeny_time=20000;
//     int yuer=0;
//     while (money<moeny_time) {
//       money=money+money*0.017;
//       yuer++;
//     }
//     System.out.println(yuer);
//   }
// }



// public class money{
//   public static void main(String[] args) {
//     double paper=0.1;
//     int count=0;
//     while (paper<8848860) {
//       paper=paper*2;
//       count++;
//     }
//     System.out.println(count);
//   }
// }

// import java.util.Scanner;

// public class num{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int number=sc.nextInt();
//     if (number<0){
//       number=-number;
//     }
//     int sum=0;
//     while (number>0) {
//       sum=sum+number%10;
//       number=number/10;
//     }
//     System.out.println(sum);
//   }
// }



// public class num{
//   public static void main(String[] args) {
//     int sum=5;
//     do{             //do语法先执行在判断，至少执行一次几乎不用
//       System.out.println("hello");
//       sum++;
//     }
//     while (sum>=10);
//   }
// }




// public class sum{
//   public static void main(String[] args) {
//     int num=1;
//     while (num<10) {
//       num++;
//       if (num==5){
//         continue;
//       }
//       System.out.println(num);
//     }
//   }
// }





// public class f{
//   public static void main(String[] args) {
//     for (int i=1; i<=100;i++){
//       if(i%7==0||i/10==7||i%10==7){
//         System.out.println("过");;
//       }else{
//         System.out.println(i);
//       }
//     }
//     }
//   }

// import java.util.Random;
// import java.util.Scanner;

// public class f{
// public static void main(String[] args) {
//     Random r=new Random();
//     int num=r.nextInt(1,10);    //包左不报右
//     int count=0;
//     while (true) {
//       Scanner sc=new Scanner(System.in);
//       int num1=sc.nextInt();
//       if (num==num1){
//         System.out.println("猜对了");
//         break;
//       }else{
//         System.out.println("猜错了");
//         System.out.println(num);
//       }
//       if(count==3){
//         System.out.println(num+5);
//         System.out.println(num-5);
//       }
//       if (count==10){
//         System.out.println("你运气太差了直接猜中");
//         break;
//       }
//       count++;
//     }
//       }
//     }





// public class f {
//   public static void main(String[] args) {
//     int count=0;
//     for (int i=1; i<=5 ;i++) {
//       for (int j=1; j<=5 ;j++) {
//         System.out.print("*");
//       }
//       System.out.println();
//   }
//   }
// }

// public class f {
//   public static void main(String[] args) {
//     int count=1;
//     for (int i=1; i<=5 ;i++) {
//       for (int j=1; j<=count ;j++) {
//         System.out.print("*");
//       }
//       System.out.println();
//       if (count==5){
//         break;
//       }
//       count++;
//   }
//   }
// }


// public class f {
//   public static void main(String[] args) {
//     for (int i=1; i<=5 ;i++) {
//       for (int j=1; j<=i ;j++) {
//         System.out.print("*");
//       }
//       System.out.println();
//   }
//   }
// }


// public class f {
//   public static void main(String[] args) {
//     for (int i=1; i<=5 ;i++) {
//       for (int j=i; j<=5 ;j++) {
//         System.out.print("*");
//       }
//       System.out.println();
//   }
//   }
// }



// public class f {
//   public static void main(String[] args) {
//     for (int i=1; i<=3 ;i++) {
//       for (int j=i;j<=2;j++){
//         System.out.print(" ");
//       }
//       for (int g=1;g<=6;g++){
//         System.out.print("*");
//       }
//       System.out.println();
//   }
//   }
// }


// public class f {
//   public static void main(String[] args) {
//     for (int i=1; i<=3 ;i++) {
//       for (int j=i;j<=2;j++){
//         System.out.print(" ");
//       }
//       for (int g=1;g<=2*i+1;g++){
//         System.out.print("*");
//       }
//       System.out.println();
//   }
//   }
// }


// public class f {
//   public static void main(String[] args) {
//     int n=4;
//     for (int i=1; i<=n ;i++) {
//       for (int a=1;a<=n-i;a++){
//         System.out.print(" ");
//       }
//       for (int j=1;j<=i*2-1;j++){
//         System.out.print("*");
//       }
//       System.out.println();
//   }
//   }
// }

// public class chengfa{
//   public static void main(String[] args) {
//     for (int i=1;i<=9;i++) {
//       for (int j=1;j<=i;j++){
//         System.out.print(i+"*"+j+"="+i*j+"\t");
//       }
//       System.out.println();
//     }
//   }
// }

// public class li {
//   public static void main(String[] args) {
//     int[] li={1,2,3,4};
//     int num=li[1];
//     System.out.println(li[0]);
//     System.out.println(num);
//   for (int li2 = 0; li2 < li.length; li2++) {
//     System.out.println(li2);
//   }
//   }
  
// }


// import java.util.Scanner;

// public class li {
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int[] arr=new int[5];
//     for (int i = 0; i < arr.length; i++) {
//     int num=sc.nextInt();
//     arr[i]=num;}
//     System.out.println("----------");
//     for (int j = 0; j < arr.length; j++) {
//       System.out.println(arr[j]);
// }
// }
// }



// import java.util.Scanner;

// public class li {
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int num=sc.nextInt();
//   int[] arr={1,1,2,3,4};
//       boolean flag=false;
//   for (int i = 0; i < arr.length; i++) {
//     if(num==arr[i]){
//       System.out.println(i);
//       flag=true;
//       break;
//   }
// }
//   if(!flag){
//     System.out.println("数据不存在");
//   }
//   }
//   }


// public class li {
//   public static void main(String[] args) {
//     int[] arr={1,2,3,4};
//     int max=arr[0];
//   for (int i = 1; i < arr.length; i++) {
//     if(max<arr[i]){
//       max=arr[i];
//     }
//   }
//   System.out.println(max);
//   }
// }




// import java.util.Random;

// public class read {
//   public static void main(String[] args) {
//     Random num=new Random();
//     int[] arr={1,2,3,4,5,6,7,8,9,10};
//   for (int i = 0; i < arr.length; i++) {
//     int randonindex=num.nextInt(arr.length);
//     int temp=arr[i];
//     arr[i]=arr[randonindex];
//     arr[randonindex]=temp;
//   }
//   for (int i = 0; i < arr.length; i++) {
//   System.out.print(arr[i]);
//   }
//   }
// }



// import java.util.Random;

// public  class read {
//   public static void main(String[] args) {
//     Random num=new Random();
//     int[] arr=new int[10];
//   for (int i = 0; i < arr.length; i++) {
//     int number=num.nextInt(10);
//     boolean isFulicate=false;
//   for (int j = 0; j < i; j++) {
//     if(arr[j]==number){
//       isFulicate=true; 
//       break;
//     }
//   }
//     if(isFulicate){
//         i--;
//     }else{
//         arr[i]=number;
//       }
// }
//   for (int i = 0; i < arr .length; i++) {
//     System.out.println(arr[i]);
// }
// }
// }




// public class read {
//   public static void main(String[] args) {
//     int start=0;
//     int end=1;
//     int[] arr={1,2,2,3,4,5,5};
//     while (end<arr.length) {
//       if(arr[start]==arr[end]){
//         end++;
//       }else{
//         start++;
//         arr[start]=arr[end];
//         end++;
//       }
//     }
//     for (int i = 0; i <= start; i++) {
//     System.out.println(arr[i]);
// }
// }
// }



// public class read {
//   public static void main(String[] args) {
//     int[] arr={1,3,2,4,5,6};
//     boolean n=true;
//     int num=arr[0];
//     int target=5;
//     int count=1;
//     while (count<arr.length) {
//       int number=num+arr[count];
//       if (number==target){
//         System.out.println("索引值"+0+"和"+count);
//         break;
//       }else{
//         count++;
//       }
//     }
// }
// }


// public class read {
//   public static void main(String[] args) {
//     int[] arr={1,3,2,4,5,6};
//     boolean n=true;
//     int target=5;
//   for (int j = 0; j < arr.length;j++) {
//     int num=arr[j];
//     for (int i = 1; i < arr.length; ) {
//     int number=num+arr[i];
//     if (number==target){
//         System.out.println("索引值"+num+"和"+i);
//         n=false;
//         break;
//       }else{
//         i++;
//       }
//   }
//   if(!n){
//     break;
//   }
// }
// }
// }




public class read {
  public static void main(String[] args) {
    int[] arr1={1,3,5,7,9};
    int[] arr2={2,4,6,8,10};
    int[] arr=new int[arr1.length+arr2.length];
    int count=0;
    while (count<=arr.length) {
      
    }
  }
}