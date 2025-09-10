package entities;

import java.time.LocalDate;

public class University {
	protected String school; 
	protected String state; 
	protected String location; 
	protected String control; 
	
	protected int numberOfStudents;
	protected double percentFemales; 
	protected double SATVerbal; 
	protected double SATMath; 
	
	protected double expenses; 
	protected double percentFinancialAid; 
	protected int numberOfApplicants; 
	protected double percentAdmitted; 
	
	protected double percentEnrolled; 
	protected int academicsScale; 
	protected int socialScale; 
	protected int qualityOfLifeScale;
	

	public University(String school, String state, String location, String control, int numberOfStudents,
			double percentFemales, double sATVerbal, double sATMath, double expenses, double percentFinancialAid,
			int numberOfApplicants, double percentAdmitted, double percentEnrolled, int academicsScale, int socialScale,
			int qualityOfLifeScale) {
		
		this.school = school;
		this.state = state;
		this.location = location;
		this.control = control;
		this.numberOfStudents = numberOfStudents;
		this.percentFemales = percentFemales;
		SATVerbal = sATVerbal;
		SATMath = sATMath;
		this.expenses = expenses;
		this.percentFinancialAid = percentFinancialAid;
		this.numberOfApplicants = numberOfApplicants;
		this.percentAdmitted = percentAdmitted;
		this.percentEnrolled = percentEnrolled;
		this.academicsScale = academicsScale;
		this.socialScale = socialScale;
		this.qualityOfLifeScale = qualityOfLifeScale;
	}

	public String getSchool() {
		return school;
	}

	public void setSchool(String school) {
		this.school = school;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getControl() {
		return control;
	}

	public void setControl(String control) {
		this.control = control;
	}

	public int getNumberOfStudents() {
		return numberOfStudents;
	}

	public void setNumberOfStudents(int numberOfStudents) {
		this.numberOfStudents = numberOfStudents;
	}

	public double getPercentFemales() {
		return percentFemales;
	}

	public void setPercentFemales(double percentFemales) {
		this.percentFemales = percentFemales;
	}

	public double getSATVerbal() {
		return SATVerbal;
	}

	public void setSATVerbal(double sATVerbal) {
		SATVerbal = sATVerbal;
	}

	public double getSATMath() {
		return SATMath;
	}

	public void setSATMath(double sATMath) {
		SATMath = sATMath;
	}

	public double getExpenses() {
		return expenses;
	}

	public void setExpenses(double expenses) {
		this.expenses = expenses;
	}

	public double getPercentFinancialAid() {
		return percentFinancialAid;
	}

	public void setPercentFinancialAid(double percentFinancialAid) {
		this.percentFinancialAid = percentFinancialAid;
	}

	public int getNumberOfApplicants() {
		return numberOfApplicants;
	}

	public void setNumberOfApplicants(int numberOfApplicants) {
		this.numberOfApplicants = numberOfApplicants;
	}

	public double getPercentAdmitted() {
		return percentAdmitted;
	}

	public void setPercentAdmitted(double percentAdmitted) {
		this.percentAdmitted = percentAdmitted;
	}

	public double getPercentEnrolled() {
		return percentEnrolled;
	}

	public void setPercentEnrolled(double percentEnrolled) {
		this.percentEnrolled = percentEnrolled;
	}

	public int getAcademicsScale() {
		return academicsScale;
	}

	public void setAcademicsScale(int academicsScale) {
		this.academicsScale = academicsScale;
	}

	public int getSocialScale() {
		return socialScale;
	}

	public void setSocialScale(int socialScale) {
		this.socialScale = socialScale;
	}

	public int getQualityOfLifeScale() {
		return qualityOfLifeScale;
	}

	public void setQualityOfLifeScale(int qualityOfLifeScale) {
		this.qualityOfLifeScale = qualityOfLifeScale;
	}

	//this is just a placeholder so that UserSchool works; don't ever use this
	public LocalDate getTimestamp() {
		return null;
	}
	
}
