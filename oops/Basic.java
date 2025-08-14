public class Basic{
    public static void main(String arg[]){
        Pen p = new Pen();
        
        System.out.print("this is encaplution example "+p.printPent("place",2));

    }
}

class Pen{
    String color;
    int pen;

    public String setValue(){
        return color pen;
    }

    void printPent(String color, int pen){
        this.color = color;
        this.pen = pen;
    }
}