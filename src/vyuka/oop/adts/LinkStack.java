package vyuka.oop.adts;

public class LinkStack implements MyStack {
    MyLink data;

    class MyLink {
        private String current;
        private MyLink next;

        public  MyLink(String current) {
            this.current = current;
        }
        public void  setNext(MyLink next) {
            this.next = next;
        }

        public String getCurrent() {
            return current;
        }

        public void setCurrent(String current) {
            this.current = current;
        }

        public MyLink getNext() {
            return next;
        }

    }
}
