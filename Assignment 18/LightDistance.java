class LightDistance {
    public static void main(String args[]) {
        
        
        int days = 1000;
        long seconds;
        long distance;
        int lightSpeed = 186000;   

        
        seconds = days * 24L * 60 * 60;

        
        distance = lightSpeed * seconds;

        
        System.out.println("In " + days + " days light will travel about " 
                           + distance + " miles");
    }
}