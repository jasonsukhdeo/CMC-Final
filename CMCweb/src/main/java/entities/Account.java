package entities;

public abstract class Account {
	
	protected String username;
	protected String password;
	protected String firstName;
	protected String lastName;
	protected char activated; // Y or N
	
	
	public void setUsername(String username) {
		this.username = username;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getUsername() {
		return username;
	}
	public String getPassword() {
		return password;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public char getActivated() {
		return activated;
	}
	public abstract boolean isAdmin();
	public abstract void setActivated(char c);
	
	
	
}
