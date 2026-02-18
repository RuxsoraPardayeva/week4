public class sencortest {
    public static void main(String[] args) {
        Sensor[] sensors = new Sensor[5];

        sensors[0] = new Sensor("Room1", 20.5);
        sensors[1] = new Sensor("Room2", -10.0);
        sensors[2] = new Sensor("Room3", 60.0); // becomes 0.0
        sensors[3] = new Sensor("Room4", 15.0);
        sensors[4] = new Sensor("Room5", 25.0);

        double sum = 0;
        for (Sensor s : sensors) {
            sum += s.getReading();
        }

        double avg = sum / sensors.length;
        System.out.println("Average temperature: " + avg);
    }
}