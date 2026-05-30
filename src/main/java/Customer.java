public class Customer {
    private int customerId;
    private String customerName;
    private int age;
    private long contactNo;

    public Customer(){};

    public Customer(int customerId, String customerName, int age, long contactNo){
        this.customerId = customerId;
        this.customerName = customerName;
        this.age = age;
        this.contactNo = contactNo;
    }

    public int getCustomerId(){return customerId;}
    public void setCustomerId(int customerId){this.customerId = customerId;}

    public String getCustomerName(){return customerName;}
    public void setCustomerName(String customerName){this.customerName = customerName;}

    public int getAge(){return age;}
    public void setAge(int age){this.age = age;}

    public long getContactNo(){return contactNo;}
    public void setContactNo(long contactNo){this.contactNo = contactNo;}




}
