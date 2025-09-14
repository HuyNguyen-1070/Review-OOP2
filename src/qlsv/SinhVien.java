package qlsv;

public class SinhVien {
	  private String MSV;
	    private String fullName;
	    private String dob; 
	    private String major;
	    private double gpa;
	    private String className;

	    public SinhVien(String MSV, String fullName, String dob, String major, double gpa, String className) {
	        this.MSV = MSV;
	        this.fullName = fullName;
	        this.dob = dob;
	        this.major = major;
	        this.gpa = gpa;
	        this.className = className;
	    }

	    // Getter - Setter
	    public String getMSV() { 
	    	return MSV; 
	    }
	    
	    public void setMSV(String MSV) {
	    	this.MSV = MSV;
	    }
	    
	    public String getFullName() { 
	    	return fullName;
	    }
	    
	    public void setFullName(String fullName) { 
	    	this.fullName = fullName; 
	    }
	    
	    public String getDob() { 
	    	return dob;
	    }
	    
	    public void setDob(String dob) { 
	    	this.dob = dob;
	    }
	    
	    public String getMajor() { 
	    	return major; 
	    }
	    
	    public void setMajor(String major) { 
	    	this.major = major; 
	    }
	    
	    public double getGpa() { 
	    	return gpa;
	    }
	    
	    public void setGpa(double gpa) { 
	    	this.gpa = gpa; 
	    }
	    
	    public String getClassName() { 
	    	return className;
	    }
	    
	    public void setClassName(String className) { 
	    	this.className = className;
	    }

	    @Override
	    public String toString() {
	        return String.format("%s - %s - %s - %s - %.2f - %s",
	        		MSV, fullName, dob, major, gpa, className);
	    }
}
