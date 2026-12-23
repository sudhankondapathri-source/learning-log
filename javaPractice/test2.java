public class test2{
    public static void main(String[] args){
        int x = 0;
        int k = 3;

        switch(k){
            case 2:
                x += 2;
            case 3 :
                x+= 3;
            case 4:
                x += 4;
                break;
        }
        System.out.println("X = " + x);

    }
}