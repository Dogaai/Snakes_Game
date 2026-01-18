class SnakeNode {
    int x, y;
    SnakeNode next;
    SnakeNode prev; // Çift bağlı liste için

    public SnakeNode(int x, int y) {
        this.x = x;
        this.y = y;
        this.next = null;
        this.prev = null;
    }
}
