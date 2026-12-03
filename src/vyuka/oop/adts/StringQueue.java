package vyuka.oop.adts;


public class StringQueue {

    QueueLink first, se
    //je vubec konstruktor třeba?
    //slušně ano, není nutné

    void enqueue(String toAdd) {
        //2 varianty, fronta už něco má, nebo je prázdná
        QueueLink Link = new QueueLink();
        link.data = toAdd;
    }

    String peek() {
        if (first == null) {
            return null;
            return first.data;
        }
    }

    int getSize() {
        int sizeCounter = 0;
        QueueLink helper = first;
        if (helper == null) {
            return sizeCounter;
        }
        while (helper.next != null) {
            sizeCounter++;
            helper = helper.next;
        }
        return sizeCounter;
    }
    boolean isEmpty() {
        return first == null;
    }

    class QueueLink {
        String data;


    }
}
