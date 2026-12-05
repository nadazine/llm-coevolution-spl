package jab.module;

 public class BotInfo {
    public int score;
    public int botLife;
    public int distance;
    public boolean scanned;
    public boolean teammate;
            public BotInfo(int distance, boolean teammate) {  
        this.distance=distance;
      this.teammate=teammate;

    }

}