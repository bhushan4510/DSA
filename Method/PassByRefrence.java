class Test{
    int x;
}

 class Demo{
    public static void change(Test t){
        t.x = 10;
    }

    public static void main(String[] args){
        Test obj = new Test();
        obj.x = 6;

        change(obj);
        System.out.println(obj.x);   // Output: 10
    }
}