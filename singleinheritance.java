class Hemanth {
    void show() {
        System.out.println("Name: Hemanth");
    }
}

class Narayana extends Hemanth {
    void show() {
        System.out.println("Name: Narayana");
    }
}

class Uday extends Narayana {
    void show() {
        super.show();  
        System.out.println("Name: Uday");
    }
}

class SingleInheritance {
    public static void main(String[] args) {
        Narayana n = new Narayana();
        n.show();  