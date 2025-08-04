package Ioperation;

import java.sql.SQLException;

public interface IOPerationMethod {
	
	void addBook() throws ClassNotFoundException, SQLException;
	void removeBook() throws ClassNotFoundException, SQLException;
	void display() throws ClassNotFoundException, SQLException;
	void search() throws ClassNotFoundException, SQLException;
	void Update() throws ClassNotFoundException, SQLException;
	void Update1() throws ClassNotFoundException, SQLException;

}
