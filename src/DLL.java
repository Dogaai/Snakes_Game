

class HighScoreList {
    HighScoreNode head, tail;

    public void insert(String name, int score) {
        HighScoreNode newNode = new HighScoreNode(name, score);
        if (head == null) {
            head = tail = newNode;
        } else {
            HighScoreNode current = head;
            while (current != null && current.score > score) {
                current = current.next;
            }
            if (current == head) {
                newNode.next = head;
                head.prev = newNode;
                head = newNode;
            } else if (current == null) {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            } else {
                newNode.prev = current.prev;
                newNode.next = current;
                current.prev.next = newNode;
                current.prev = newNode;
            }
        }
    }

    public void print() {
        HighScoreNode current = head;
        while (current != null) {
            System.out.printf("%-15s %4d\n", current.name, current.score);
            current = current.next;
        }
    }
}
