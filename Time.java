public class Time {

    public static void main (String[] args) {
       int hour=13;
       int minute=23;
       int second=45;
       double daysecond=24.0*3600.0;
       double numbersecondsincemidnight=((hour*60.0*60.0)+(minute*60.0)+second);
       System.out.print("number of seconds remaining in the day: ");
       System.out.println((24*60*60)-((hour*60*60)+(minute*60)+second));
       System.out.print("number of seconds since midnight: ");
       System.out.println((hour*60*60)+(minute*60)+second);
       System.out.print("percentage of the day that has passed: ");
       System.out.println((numbersecondsincemidnight/daysecond)*100);
    
        
    }

}