package DATASTR;
public class strBuilt {
    public static void main(String[] args) {
      /*   StringBuilder sb = new StringBuilder("Ragnar");
        System.out.println(sb.charAt(0));

        sb.setCharAt(0,'S' );
        System.out.println(sb);

        sb.insert(0,'k');
        System.out.println(sb);

        sb.delete(0, 1);
        System.out.println(sb);

        sb.append("a");
        System.out.println(sb);
        */
        //saka laka bum bum
        //Revers the string
        StringBuilder sb = new StringBuilder("8 5 2 9 6 3");

         for(int i = 0; i<sb.length()/2 ; i++){
            int front = i ;
            int back = sb.length()-1-i;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);

            sb.setCharAt(front,  backChar);
            sb.setCharAt(back, frontChar);
        } 

        System.out.println(sb);


    } 
}
