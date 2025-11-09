import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        ArrayList<String> ar = new ArrayList<>();
        ar.add("Student 1");
        ar.add("Student 2");
        ar.add("Student 3");
        ar.add("Student 4");
        ar.add("Student 5");
        ar.add("Student 6");

      
        for (String student : ar) {
            System.out.println(student);
        }
    }
}
