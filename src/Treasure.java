import java.util.Random;

public class Treasure {
    static Queue inputQueue = new Queue(31);
    static Random rand = new Random();

    public static void placeNewTreasures(){
        if(inputQueue.size()<30){
            createInputQueue();
        }

        boolean isPlaced = false;
        while(!isPlaced){
            int x = rand.nextInt(NumberSnakes.GRID_WIDTH);
            int y = rand.nextInt(NumberSnakes.GRID_HEIGHT);

            if(NumberSnakes.map[x][y] == ' '){
                char element = (char)inputQueue.dequeue();
                NumberSnakes.map[x][y] = element;

                if(element == 'S') {
                    SRobot s = new SRobot(x, y);
                    SRobotManager.addSRobot(s);  // EKLENDİ
                    SRobot.Snake.SCount++;
                }


                isPlaced = true;
            }
        }
    }
    static public void createInputQueue(){
        while(inputQueue.size()<30){
            int probability=rand.nextInt(100);

            if(probability<50){
                inputQueue.enqueue('1');
            }
            else if(probability<75){
                inputQueue.enqueue('2');
            }
            else if(probability<88){
                inputQueue.enqueue('3');
            }
            else if(probability<97){
                inputQueue.enqueue('@');
            }
            else{
                inputQueue.enqueue('S');
            }
        }
    }
    static public void printInputQueue(){
        for(int i=0;i<inputQueue.size();i++){
            if(i < 15){
                NumberSnakes.cn.getTextWindow().output((char)inputQueue.peek());
            }

            inputQueue.enqueue(inputQueue.dequeue());
        }
    }
}
