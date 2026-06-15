public class EncasulationDemo {
    private int emp_id ;
    public void setEmpid(int e_id){
        emp_id = e_id;
    }
    public int getEmpid(){
        return emp_id;
    }
}
class company{
    static void main(String[] args) {
        EncasulationDemo e = new EncasulationDemo();
        e.setEmpid(10);
        System.out.println(e.getEmpid());
    }
}
