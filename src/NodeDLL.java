class HighScoreNode {
    String name;
    int score;
    HighScoreNode next, prev;

    HighScoreNode(String name, int score) {
        this.name = name;
        this.score = score;
    }
}