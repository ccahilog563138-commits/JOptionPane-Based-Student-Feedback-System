package cahilog;
import javax.swing.JOptionPane;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class JOptionPane_base_student_feedback_system {
	public static void main (String[] args) {
		
		int totalfeedback =0;
		int totalrating=0;
		
		int excellent = 0, good = 0, average = 0, poor = 0, verypoor = 0;
		
		String alldata = "--- Student Feedback Records ---\n";
		
		int choice;
		
		do { 
			String name = JOptionPane.showInputDialog("Enter student Name:");
			String course = JOptionPane.showInputDialog("Enter Course: ");
			String feedback = JOptionPane.showInputDialog("Enter feedback: ");
			int rating= Integer.parseInt(JOptionPane.showInputDialog("Rating: "));
		
		String category = "";
		switch (rating) {
			case 5:
				category = "Excellent";
				excellent++;
				break;
			case 4:
				category = "Good";
				good++;
				break;
			case 3:
				category = "average";
				average++;
				break;
			case 2:
				category = "Poor";
				poor++;
				break;
			case 1:
				category = "verypoor";
				verypoor++;
				break;	
		}
		alldata += "Student Name: " + name + "\n";
		alldata += "Course: " + course + "\n";
		alldata += "Feedback: " + feedback + "\n";
		alldata += "Rating: " + rating + "\n";
		
		
		totalfeedback++;
		totalrating += rating;
		
		choice = JOptionPane.showConfirmDialog(
				null, 
				"Add another feedback?", 
				"continue" , 
				JOptionPane.YES_NO_OPTION);
	} while (choice == JOptionPane.YES_OPTION);
	
		double ave;
		if (totalfeedback > 0) {
		    ave = (double) totalrating / totalfeedback;
		} else {
		    ave = 0;
		}
		String message;
		if (ave >= 4.5) message = "Outstanding Feedback!\n";
		else if (ave >=3.5) message = "Good Feedback!";
		else if (ave >= 2.5) message = "Average Feedback";
		else message =  "Needs Improvement";
		
		String summary = "--- Student Feedback Records ---\n";
		summary += "\n--------------------------\n";
		summary += "Total Feedback: " + totalfeedback + "\n";
		summary += "Average Rating: " + ave + "\n\n";
		summary += "Rating Summary: \n";
		summary += "Excellent: " + excellent + "\n";
		summary += "Good: " + good + "\n";
		summary += "Average: " + average + "\n";
		summary += "Poor: " + poor + "\n";
		summary += "Very Poor: " + verypoor + "\n";
		summary += "--------------------------\n";
		summary += message;
		
		JOptionPane.showMessageDialog(null, alldata + summary);
		
		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter ( "feedback.txt", true));
			
			writer.write(alldata + summary);
			writer.close();
			
			JOptionPane.showMessageDialog(null, "Date is saved");
		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Error saving");
		}
      }
}
