public class Newfile{
    public static void main(String[] args){
        file f=new file("Student.txt");
        if(f.createnewfile()){
            System.out.println("File already exists")
        }
    }
}