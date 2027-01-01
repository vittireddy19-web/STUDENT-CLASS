class student {
    String name;
    void study() {
        System.out.println(name + " is studying");
    }
    public static void main(String args[]) {

        student s1 = new student();
        s1.name = "Avi";

        student s2 = new student();
        s2.name = "Ian";

        student s3 = new student();
        s3.name = "Avian";

        s1.study();
        s2.study();
        s3.study();
    }
}