package builder;

public class Student {
    private String name;
    private int age;
    private String email;
    private String address;
    private String contact;

    public String getName() {
        return name;
    }

    public static StudentBuilder getBuilder(){
        return new StudentBuilder();
    }

    public static class StudentBuilder {
        private String name;
        private int age;
        private String email;
        private String address;
        private String contact;

        public StudentBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public StudentBuilder setAge(int age) {
            this.age = age;
            return this;
        }

        public StudentBuilder setEmail(String email) {
            this.email = email;
            return this;
        }

        public StudentBuilder setAddress(String address) {
            this.address = address;
            return this;
        }

        public StudentBuilder setContact(String contact) {
            this.contact = contact;
            return this;
        }

        public Student Build(){
            Student student = new Student();
            return student.BuildStudent(this);
        }


        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getEmail() {
            return email;
        }

        public String getAddress() {
            return address;
        }

        public String getContact() {
            return contact;
        }
    }

    private Student BuildStudent(StudentBuilder studentBuilder){
        this.setAddress(studentBuilder.getAddress());
        this.setAge(studentBuilder.getAge());
        this.setContact(studentBuilder.getContact());
        this.setName(studentBuilder.getName());
        this.setEmail(studentBuilder.getEmail());
        return this;
    }

    public void setName(String name) {
        if (name.length()<3){
            throw new IllegalArgumentException("length of name should be more than 2 characters");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if( age<=0 || age >=150){
            throw new IllegalArgumentException("invalid age");
        }
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        if (contact.length()!=10){
            throw new IllegalArgumentException("invalid contact");
        }
        this.contact = contact;
    }
}
