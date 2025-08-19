class Demo {
    int num;

    void setNum(int n) {
        num = n;
    }
    void printNum() {
        System.out.println("Number: " + num);
    }
    public static void main(String[] args) {
        Demo d = new Demo();
        d.setNum(200);
        d.printNum();
    }
}
