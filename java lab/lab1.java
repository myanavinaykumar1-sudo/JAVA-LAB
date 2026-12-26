class book{
    String name;
    String author;
    int price;
    //default constructor
    book(){ 
        name="AMARAVATI KATHALU";
        author="Vinay Kumar";
        price=500;
    }
    // parameterized constructor
    book(String a,String b,int c){
        name=a;
        author=b;
        price=c;
    }
    // overloading constructor
    book(String a, String b){
        name=a;
        author=b;
        price=500;
    }
    // display method
    void display(){
        System.out.println("book name:="+name);
        System.out.println("book author:="+author);
        System.out.println("book price:="+price);
    }
    // driver class
    class bookTest {
        public static void main(String[] args) {
    // Object using Default Constructor
        book b1 = new book();

        // Object using Parameterized Constructor
        book b2 = new book("The Great Gatsby", "Neil Gaiman", 300);

        // Object using Overloaded Constructor
        book b3 = new book("A Wrinkle in Time", "Madeleine L'Engle", 299);

        System.out.println("Book 1 Details:");
        b1.display();

        System.out.println("Book 2 Details:");
        b2  .display();

        System.out.println("Book 3 Details:");
        b3.display();
        }
    }
}