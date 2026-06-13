package Frames;
public class User
{
	private String name;
	private String email;
	private String password;
	private String DOB;
	private String gender;
	
	public User(String name, String email, String password, String DOB, String gender)
	{
		this.name = name;
		this.email = email;
		this.password = password;
		this.DOB = DOB;
		this.gender = gender;
	}
	
	public String getName(){return name;}
	public String getEmail(){return email;}
	public String getPassword(){return password;}
	public String getDOB(){return DOB;}
	public String getGender(){return gender;}	
}