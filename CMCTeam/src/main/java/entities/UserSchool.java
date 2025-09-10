package entities;

import java.time.LocalDate;

public class UserSchool extends University {

	private LocalDate timestamp; //stored in database as string
	private University university;
	
	public UserSchool(University university, LocalDate timestamp) {
        super(university.getSchool(), university.getState(), university.getLocation(),
                university.getControl(), university.getNumberOfStudents(), university.getPercentFemales(),
                university.getSATVerbal(), university.getSATMath(), university.getExpenses(),
                university.getPercentFinancialAid(), university.getNumberOfApplicants(),
                university.getPercentAdmitted(), university.getPercentEnrolled(),
                university.getAcademicsScale(), university.getSocialScale(),
                university.getQualityOfLifeScale());
        //this super statement was written by chatGPT; inheritance is hard
        
		this.university = university;
		this.timestamp = timestamp;
	}

	/**
	 * @return the timestamp
	 */
	public LocalDate getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp the timestamp to set
	 */
	public void setTimestamp(LocalDate timestamp) {
		this.timestamp = timestamp;
	}

}

