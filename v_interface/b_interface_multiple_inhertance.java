package v_interface;

interface ITeacher{
    public void teach();
}

interface IStudent{
    public void study();
}

class College implements ITeacher, IStudent{
    @Override
    public void study() {
        System.out.println("Teacher is teaching....");
    }

    @Override
    public void teach() {
        System.out.println("Students are studying....");
    }

}

public class b_interface_multiple_inhertance {
    public static void main(String[] args) {
        College sanothimi = new College();
        sanothimi.teach();
        sanothimi.study();
    }
}
