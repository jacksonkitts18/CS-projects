public class Person201Farthest {
    public static void main(String[] args) throws Exception {
        String file = "data/foodlarge.txt";
        double max = 0;
        Person201 a = null;
        Person201 b = null;
        
        Person201[] people = Person201Utilities.read(file);

        
        for (Person201 p : people) {
            for (Person201 p1: people) {
                double d = Person201Utilities.distance(p, p1);
                if (d > max) {
                    a = p;
                    b = p1;
                    max = d;
                }
            }
           
        }
        
        System.out.printf("farthest distance is %3.2f between %s and %s\n",max,a.name(),b.name());
    }
}