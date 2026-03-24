class Studentdetails {
    int sid;
    String sname, Qual, dept;

    void studentDetails(int id, String name, String dept) {
        this.sid = id;
        this.sname = name;
        this.dept = dept;
    }

    void qualificationDetails(String qual) {
        this.Qual = qual;
    }

    void display() {
        System.out.println(sid + " " + sname + " " + dept + " " + Qual);
    }
}

class StudentInfo {
    public static void main(String[] args) {
        Studentdetails s = new Studentdetails();
        s.studentDetails(1, "xyz", "AIML");
        s.qualificationDetails("B.Tech");
        s.display();
    }
}