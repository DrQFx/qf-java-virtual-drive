package qf.drqf.Driver;

public class Block {
    int byte1;
    int byte2;
    int byte3;
    int byte4;
    int index;

    public Block(int byte1, int byte2, int byte3, int byte4, int index) {
        this.byte1 = byte1;
        this.byte2 = byte2;
        this.byte3 = byte3;
        this.byte4 = byte4;
        this.index = index;
    }

    public int getByte1() {
        return this.byte1;
    }
    public int getByte2() {
        return this.byte2;
    }
    public int getByte3() {
        return this.byte3;
    }
    public int getByte4() {
        return this.byte4;
    }
    public int getIndex() { return this.index; }

    @Override
    public String toString() {
        return "[ " + this.byte1 + " ] [ " + this.byte2 + " ] [ " + this.byte3 + " ] [ " + this.byte4 + " ]" + " [ " + index + " ]";
    }
}