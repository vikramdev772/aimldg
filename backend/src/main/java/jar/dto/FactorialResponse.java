package jar.dto;

public class FactorialResponse {
    private int number;
    private long factorial;

    public FactorialResponse(int number, long factorial) {
        this.number = number;
        this.factorial = factorial;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public long getFactorial() {
        return factorial;
    }

    public void setFactorial(long factorial) {
        this.factorial = factorial;
    }
}