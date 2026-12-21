class gettersetter{
    private String name;
    private int marks;
    //setter method for name
    public void setName(String name){
        this.name =name;
    }
    //getter method for name
    public String getname(){
        return name;
    }
    //setter method for marks
    public void setmarks(int marks){
        if(marks>0&&marks<=100){
            this.marks =marks;
        } else{
            System.out.println("invalid marks");
        }
    }
    //getter method for marks
    public int getmarks(){
        return marks;
    }
    public static void main(String[] args) {
        gettersetter s = new gettersetter();
        s.setName("ABC");
        s.setmarks(90);
        System.out.println("name: "+s.getname());
        System.out.println("marks: "+s.getmarks());
    }}

