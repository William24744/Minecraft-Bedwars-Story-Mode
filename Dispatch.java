public class Dispatch {
    public Dispatch(MainFrame mainframe) {

    }
        /*
        public void Tick() {
            Clock systemClock = Clock.systemUTC();
            Clock tickingClock = Clock.tick(systemClock, Duration.ofSeconds(1));
            while (true) {
                long currentTime = tickingClock.millis();
                System.out.println("Current Time: " + currentTime);
                try {
                    Thread.sleep(1000); // Sleep for 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        */

    public static boolean DispatchVehicle() {
        return true;
    }
}