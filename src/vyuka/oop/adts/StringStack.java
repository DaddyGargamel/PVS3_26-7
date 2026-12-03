package vyuka.oop.adts;

public class StringStack {
    String[] data;
    // Někdy známe jako 'top'
    int freeIndex;

    StringStack() {
        data = new String[5];
        freeIndex = 0;

    }
    private void expandArray() {
        String newPole = new String[(int) (data.length * 1.5)];

    }

    // Operace pro přidání do zásobníku
    void push(String toAdd) {
        data[freeIndex] = toAdd;
        freeIndex++;
    }
    String pop() {
        String toReturn = data[freeIndex - 1];
        freeIndex--;
        return toReturn;
    }

    String peek() {
        return data[freeIndex - 1];
    }

    public static void main(String[] args) {
        StringStack test = new StringStack();
        test.push("Test");
        test.push("world");
        System.out.println(test.pop());
        test.push("example");
        System.out.println(test.peek());
        System.out.println(test.pop());
    }

}
