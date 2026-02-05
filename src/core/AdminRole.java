package core;

public final class AdminRole implements Role{
    private final String department;
    public AdminRole(String department){this.department=department;}
    public String getDepartment(){return department;}
    public String toString() { return "AdminRole{" + "department='" + department + '\'' + '}'; }

}
