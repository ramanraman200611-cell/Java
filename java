import java.util.*;
class librarian
{
    String bname,auname,bprice;
    int bookid,bf;
    librarian(String bname,String auname,String bprice,int bookid,int bf)
    {
        this.bname=bname;
        this.auname=auname;
        this.bprice=bprice;
        this.bookid=bookid;
        this.bf=bf;
    }
}
class student
{
    String name;
    int stdid,pw;
    student(String name,int stdid,int pw)
    {
        this.name=name;
        this.stdid=stdid;
        this.pw=pw;
    }
}
class Main {
    public static void main(String[] args)
    {
        System.out.println("  \n                 ****>>>  \u0BB5 \u0BA3 \u0BE7 \u0BCD \u0BE7 \u0BAE \u0BCD  <<<*****                                                     ");
        Scanner sc = new Scanner(System.in);
        ArrayList <librarian> R = new ArrayList<librarian>();
        ArrayList <student> S = new ArrayList<student>();
        int ar[] = new int[100];
        int ar1[] = new int[100];
        int bookid = 2000, stdid = 100, bflag;
        while (true)
        {
            System.out.println("\n\t\t1.ADMIN \n\t\t2.STUDENT\n\t\t3.EXIST");
            System.out.print("\nENTER YOUR CHOICE:");
            String bname, auname, bprice;
            int a = sc.nextInt();
            if (a == 1)
            {
                System.out.println("\t\t\t\n\n        ***>>>  ADMIN LOGIN  ***<<<           ");
                System.out.print("\nADMIN ID:");
                int a1 = sc.nextInt();
                System.out.print("PASSWORD:");
                int a2 = sc.nextInt();
                if (a1==2006 && a2==11) 
                {
                while (true)
                    {
                        System.out.println("    \n\n      ***>>>   WELCOME TO LIBRARIAN    ***<<<                                   ");
                        System.out.println("\n  1.ADD BOOK\n  2.VIEW BOOK\n  3.EXIST");
                        System.out.print("\n\nENTER YOUR CHOICE:");
                        int c = sc.nextInt();
                        if (c == 1) {
                            System.out.print("\n\nHOW MANY BOOKS:");

                            int f = sc.nextInt(), i;
                            sc.nextLine();
                            for (i = 1; i <= f; i++)
                            {
                                try
                                {
                                    System.out.println("\nBOOK ID:" + ++bookid);
                                    System.out.print("BOOK NAME:");
                                    bname = sc.next();
                                    System.out.print("AUTHOR NAME:");
                                    auname = sc.next();
                                    System.out.print("BOOK PRICE:");
                                    bprice = sc.next();
                                    int bf = 1;
                                    R.add(new librarian(bname, auname, bprice, bookid, bf));
                                } catch (Exception e)
                                {
                                    System.out.print("An error occurred ");
                                }
                            }
                        }
                        if (c == 2) {
                            for (librarian d : R)
                            {
                                System.out.print("BOOK ID:" + d.bookid + "\nBOOK NAME:" + d.bname + "\nAUTHOR NAME:" + d.auname + "\nBOOK PRICE:" + d.bprice);
                                if (d.bf == 1)
                                {
                                    System.out.println("\n Available");
                                } else
                                {
                                    System.out.println("\n Not Available");
                                }
                            }
                        }
                        // issue book
                        // System.out.print("ENTER YOUR CHOICE:");
                        // if (c == 3)
                        // {
                        //     for (librarian d : R)
                        //         if (d.bf == 0)
                        //         {
                        //             try
                        //             {
                        //                 System.out.print("\nBOOK ID:" + d.bookid + "\nBOOK NAME:"+d.bname+"\nAUTHOR NAME:"+ d.auname + "\nBOOK PRICE:" + d.bprice);
                        //                 //   System.out.print("BOOK NAME:"+d.bname);
                        //                 //   System.out.print("AUTHOR NAME:"+d.auname);
                        //                 //   System.out.print("BOOK PRICE:"+d.bprice);
                        //             } catch (Exception e) {
                        //                 System.out.print("An error occurred");
                        //             }
                        //         }
                        // }
                        if (c == 3)
                            break;

                    }
                } 
                else{
                    System.out.println("wrong your id or password");
                }
            }
          //}
//      }
            if (a == 2)
            {
              while(true)
                 {   
                     System.out.println(" \n\n       ***>>>  STUDENT LOGIN   <<<***                                     ");
                System.out.println("\n     1.SIGN UP\n     2.SIGN IN\n     3.EXIT");
                System.out.print("\nENTER YOUR CHOICE:");
                int e = sc.nextInt();
                //       sign up
                if (e == 1)
                {

                    System.out.print("\nENTER YOUR NAME:");
                    String name = sc.next();
                    System.out.print("PASSWORD:");
                    int pw = sc.nextInt();
                    System.out.print("YOUR ID:" + ++stdid);
                    ar[stdid - 101] = 0;
                    S.add(new student(name, pw, stdid));
                }
            
                //  login in
                if (e == 2)
                {
                    System.out.print("STUDENT ID:");
                    int stid = sc.nextInt();
                    System.out.print("PASSWORD:");
                    int pw = sc.nextInt();
                    //for (student o : S)
                    {
                        if(pw==pw&&stid==stdid)
                         {
                            while (true)
                            {
                                System.out.println("\t\t\n\n  1.VIEW BOOK" + "\n  2.LEND BOOK" + "\n  3.ISSUE BOOK" + "\n  4.RETURN BOOK" + "\n  5.EXIT ");
                                System.out.print("ENTER YOUR CHOICE:");
                                int h = sc.nextInt();
                                if (h == 1)           /// view book
                                {
                                    for (librarian d : R)
                                    {
                                System.out.print("BOOK ID:" + d.bookid + "\nBOOK NAME:" + d.bname + "\nAUTHOR NAME:" + d.auname + "\nBOOK PRICE:" + d.bprice);
                                if (d.bf == 1)
                                {
                                    System.out.println("\n Available");
                                } else
                                {
                                    System.out.println("\n Not Available");
                                }
                                    // for (librarian d:R)
                                    //     if (d.bf == 1)
                                    //     {
                                    //         System.out.print("BOOK ID:" + d.bookid + "BOOK NAME:" + d.auname + "BOOK PRICE:" + d.bprice);
                                    //     }
                                    }
                                }
                                                 // lend book
                                if (h == 2) {
                                        System.out.print("BOOK NAME:");
                                        String d2 = sc.next();
                                        for (librarian d : R)
                                        {
                                            if (d.bf == 0)
                                            {
                                                System.out.print("oops! this book was lended already");
                                            } else if (d2.equals(d.bname) && d.bf == 1 && ar[stid - 101] == 0) 
                                            {
                                                System.out.print("\n\nBOOK ID:" + d.bookid + "\nBOOK NAME:" + d.bname + "\nAUTHOR NAME:" + d.auname + "\nBOOK PRICE:" + d.bprice);
                                                System.out.print("\n book lended successfully");
                                                d.bf = 0;
                                                ar[stid - 101] = 1;
                                            }
                                        }
                                    }
                                        /// ISSUE book
                                  if (h == 3)
                                 {
                                 for (librarian d : R)
                                  if (d.bf == 0)
                                  {
                                    try
                                    {
                                        System.out.print("\nBOOK ID:" + d.bookid + "\nBOOK NAME:"+d.bname+"\nAUTHOR NAME:"+ d.auname + "\nBOOK PRICE:" + d.bprice);
                                        //   System.out.print("BOOK NAME:"+d.bname);
                                        //   System.out.print("AUTHOR NAME:"+d.auname);
                                        //   System.out.print("BOOK PRICE:"+d.bprice);
                                    } catch (Exception e3)
                                    {
                                        System.out.print("An error occurred");
                                    }
                                }
                        }
                                                 /// Return book
                                    if(h==4)
                                    {
                                        System.out.print("\n\nBOOK NAME:");
                                        String br=sc.next();
                                        for(librarian d:R)
                                        {
                                            if(br.equals(d.bname)&&d.bf==0 && ar[stid-101]==1)
                                            {
                                                try
                                                {
                                                    System.out.print("\n\nBOOK ID:"+d.bookid+"\nBOOK NAME:"+d.bname);
                                                    System.out.print("\n book returned successfully");
                                                    d.bf=1;ar[stid-101]=0;
                                                }
                                                catch (Exception e1)
                                                {
                                                    System.out.println("An error occurred.");
                                                }
                                            }
                                            // else{
                                            //     System.out.println("wrong name");
                                            // }
                                        }
                                    }
                                    if(h==5)
                                        break;
                            }
                        }
                        else{
                           System.out.println("wrong your id or password") ;
                        }
                    }
                    }
                    if(e==3)
                        break;
            }
        }
            if(a==3)
                break;
        }
    }
}

