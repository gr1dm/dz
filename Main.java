public class Main{
    public static void main (String[] args){
        Car[] cars = {
            new Car(1, "Toyota", "rav4", 2013, "Grey", 10000, "a314kp"),
            new Car(2, "BMW", "m5", 2020, "Red", 45000, "g324bn"),
            new Car(3, "Audi", "rs8", 2024, "Green", 40000, "h547kl"),
            new Car(4, "Toyota", "camry", 2012, "White", 12000, "f417jk")
        };
         Car[] res1 = getCarByBrend(cars, "BMW");
        for (Car car : res1) {
            System.out.println(car.getMarka()+ " " + car.getModel() + " " + car.getyear());
        }
         Car[] res2 = getCarByBrendandYearOperation(cars, "Totota", 15);
        System.out.println("\n");
        for (Car car : res2) {
            System.out.println(car.getMarka()+ " " + car.getModel() + " " + car.getyear() + " ( "+ (2025 - car.getyear()) + " лет)");
        }  
    }
        public static Car[] getCarByBrend(Car[] cars, String brend) {
        int cnt = 0;
        for (int i = 0; i < cars.length; i++){
            Car car = cars[i];
            if (car.getMarka().equals(brend)) cnt++;     
        }
        Car[] res = new Car[cnt];
        int z = 0;
        for (int i = 0; i < cars.length; i++) {
            Car car = cars[i];
            if ( car.getMarka().equals(brend)){
                res[z] = car;
                z = z + 1;
            }
        }
        return res;
    }
     public static Car[] getCarByBrendAndYearOperation(Car[] cars, String brend, int years) {
        int cnt = 0;
        int tekuciyGod = 2025;
        for (int i = 0; i < cars.length; i++){
            Car car = cars[i];
            if (car.getMarka().equals(breng) && (tekuciyGod - car.getyear()) > years) cnt++;     
        }
        Car[] res = new Car[cnt];
        int z = 0;
        for (int i = 0; i < cars.length; i++) {
            Car car = cars[i];
            if (car.getMarka().equals(breng) && (tekuciyGod - car.getyear()) > years){
                res[z] = car;
                z = z + 1;
            }
        }
        return res;
    
}
}