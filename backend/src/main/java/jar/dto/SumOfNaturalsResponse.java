package jar.dto;

public class SumOfNaturalsResponse {
    private int n;
    private long sum;

    public SumOfNaturalsResponse(int n, long sum) {
        this.n = n;
        this.sum = sum;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public long getSum() {
        return sum;
    }

    public void setSum(long sum) {
        this.sum = sum;
    }
}