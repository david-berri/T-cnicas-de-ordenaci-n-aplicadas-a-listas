public class NodoDoble {
        Person data;
        NodoDoble prev;
        NodoDoble next;

        public NodoDoble(Person data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }