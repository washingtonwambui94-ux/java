public class Me{
    private String name, birthPlace, nationality, sex;
    private int age;

    public String getName(){return name;}
    public String getBirthPlace(){return birthPlace;}
    public String getNationality(){return nationality;}
    public String getSex(){return sex;}
    public int getAge(){return age;}

    public void setName(String name){this.name =name;}
    public void setBirthPlace(String birthPlace){this.birthPlace = birthPlace;}
    public void setNationality(String nationality){this.nationality = nationality;}
    public void setSex(String sex){this.sex = sex;}
    public void setAge(int age){this.age = age;}

    public static void main(String[]args){

        Me washi1 = new Me();
        washi1.setAge(20);
        washi1.setBirthPlace("nairobi");
        washi1.setName("Washington");
        washi1.setNationality("Kenyan");
        washi1.setSex("Male");

        
        System.out.println("Your name is: " + washi1.getName());
        System.out.println("Your nationality is: "+washi1.getNationality());
        System.out.println("Your sex is: "+washi1.getSex());
        System.out.println("Your birth place is: "+washi1.getBirthPlace());
        System.out.println("Your age is:"+washi1.getAge());
        System.out.println("Good, you have understood creating classes and methods. KUDOS!");

    }

}