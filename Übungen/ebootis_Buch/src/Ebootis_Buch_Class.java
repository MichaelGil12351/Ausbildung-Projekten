
public class Ebootis_Buch_Class {
    private String name1;
    private String name2;
    private String name3;
    private String name4;
    private String name5;
    private String name6;
    private int Alt;
    
    
    public Ebootis_Buch_Class (String pname1, String pname2, String pname3, String pname4, String pname5, String pname6) {
        name1=pname1;
        name2=pname2;
        name3=pname3;
        name4=pname4;
        name5=pname5;
        name6=pname6;                       
    }

    public String getName1() {
        return name1;
    }

    public void setName1(String name1) {
        this.name1 = name1;
    }

    public String getName2() {
        return name2;
    }

    public void setName2(String name2) {
        this.name2 = name2;
    }

    public String getName3() {
        return name3;
    }

    public void setName3(String name3) {
        this.name3 = name3;
    }

    public String getName4() {
        return name4;
    }

    public void setName4(String name4) {
        this.name4 = name4;
    }

    public String getName5() {
        return name5;
    }

    public void setName5(String name5) {
        this.name5 = name5;
    }

    public String getName6() {
        return name6;
    }

    public void setName6(String name6) {
        this.name6 = name6;
    }

    public int getAlt() {
        return Alt;
    }

    public void setAlt(int Alt) {
        this.Alt = Alt;
    }
    
    @Override
    public String toString(){
        return ("ist der beste Azubi"+name1+"");
    }
    
    
}
