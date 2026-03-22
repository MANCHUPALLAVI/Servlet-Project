package schoolmanagement.service;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import schoolmanagement.entity.Student;
public class StudentService 
{	
	//db logic
		private static Connection con;
		private static String url = "jdbc:postgresql:"+"//localhost:5432/school?user=postgres&password=123";
		static
		{
			try 
			{
				Class.forName("org.postgresql.Driver");
				con = DriverManager.getConnection(url);
				System.out.println("Connected");
			} catch (ClassNotFoundException | SQLException e) {
				e.printStackTrace();
			}
		}
		public int save(Student student)
		{
			int res = 0;
			String sql = "INSERT into student values(?,?,?)";
			try 
			{
				PreparedStatement pstm = con.prepareStatement(sql);
				pstm.setInt(1, student.getId());
				pstm.setString(2, student.getName());
				pstm.setInt(3, student.getAge());
				res = pstm.executeUpdate();
			} catch (SQLException e) {
					e.printStackTrace();
			}
			return res;
		}
		public List<Student> getAll()
		{
			List<Student> list = new ArrayList<Student>();
			String sql = "SELECT * from student";
			try {
				PreparedStatement pstm = con.prepareStatement(sql);
				ResultSet resultSet = pstm.executeQuery();
				while(resultSet.next())
				{
					System.out.println("Data Fetched");
					/*int id = resultSet.getInt(1);
					String name = resultSet.getString(2);
					int age = resultSet.getInt(3);
					Student st = new Student();
					st.setId(id);
					st.setAge(age);
					st.setName(name);*/
					
					list.add(new Student(resultSet.getInt(1), resultSet.getString(2), resultSet.getInt(3)));	
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return list;
		}
		public int update(Student st)
		{
			int res = 0;
			String sql = "UPDATE student set age = ?, name = ? where id = ?";
			try 
			{
				PreparedStatement pstm = con.prepareStatement(sql);
				pstm.setInt(1, st.getAge());
				pstm.setString(2, st.getName());
				pstm.setInt(3, st.getId());
				res = pstm.executeUpdate();
			} catch (SQLException e) {
					e.printStackTrace();
			}
			return res;
		}	
		public int delete(int id)
		{
			int res = 0;
			String sql = "DELETE from student where id = ?";
			try 
			{
				PreparedStatement pstm = con.prepareStatement(sql);
				pstm.setInt(1, id);
				res = pstm.executeUpdate();
			} catch (SQLException e) {
					e.printStackTrace();
			}
			return res;
		}	
}