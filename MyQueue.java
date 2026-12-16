
public class MyQueue {

    private String[] people;
    private int count = 0;

    public MyQueue(int capacity) {

        people = new String[capacity];
    }

    public void add(String person) {
        people[count] = person;
        count++;
    }

    public String remove() {
        String first = people[0];

        for (int index = 0; index < count - 1; index++) {
            people[index] = people[index + 1];
        }

        count--;
        return first;
    }

    public String peek() {

        return people[0];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {

        return count;
    }
}




